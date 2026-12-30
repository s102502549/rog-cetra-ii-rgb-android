/*
 * Run with Node.js and Playwright. The fake bridge exists only in this test
 * context and cannot access an Android device. No files in tests/ ship in the APK.
 */
const {chromium} = require('playwright');
const path = require('node:path');
const assert = require('node:assert/strict');

(async () => {
  const browser = await chromium.launch({executablePath: process.env.CHROMIUM || undefined});
  try {
    const dir = path.resolve(__dirname, '../app/src/main/assets');
    const page = await browser.newPage({
      viewport:{width:412,height:836}, isMobile:true, hasTouch:true, locale:'zh-TW',
      reducedMotion:'reduce'
    });
    const errors = [];
    page.setDefaultTimeout(4000);
    page.on('pageerror', e => errors.push(e.message));
    await page.route('**/*', route => {
      const file = path.basename(new URL(route.request().url()).pathname);
      if (!['index.html','style.css','controller.js','ChakraPetch-BoldItalic.ttf'].includes(file)) {
        return route.fulfill({status:404, body:''});
      }
      return route.fulfill({path:path.join(dir, file)});
    });
    const fs = require('node:fs');
    const files = fs.readdirSync(path.join(dir,'locales')).filter(f => f.endsWith('.json'));
    const dictionary = Object.fromEntries(files.map(file => [file.split('.')[0],require(path.join(dir,'locales',file))]));
    const expected = Object.keys(dictionary.en).sort();
    const configured = fs.readFileSync(path.resolve(dir,'../res/xml/locales_config.xml'),'utf8');
    assert.equal(files.length,10);
    await page.addInitScript(dict => {
      const language = location.hash.slice(1) || 'zh-Hant';
      const messages = { ...dict[language], language, version:'1.1.0' };
      window.requests = [];
      window.Cetra = {
        strings: () => JSON.stringify(messages),
        refresh() { window.requests.push('refresh'); },
        apply(...params) { window.requests.push(params); },
        requestUsb() { window.requests.push('request'); },
        copyDetails() { window.requests.push('copy'); }
      };
    }, dictionary);
    await page.goto('https://appassets.androidplatform.net/index.html');
    await page.evaluate(() => document.fonts.ready);
    const tap = selector => page.locator(selector).tap();
    const read = selector => page.locator(selector).textContent();
    const requests = () => page.evaluate(() => window.requests);
    const usb = (state, busy = false) => page.evaluate(
        ([state, busy]) => window.onUsb(state, 'test report', busy), [state, busy]);

    // Verify the sheet, header and button stay within the viewport on a phone.
    for (const [width,height] of [[320,640],[360,730],[384,790],[412,836],[480,970],[862,393],[765,335]]) {
      await page.setViewportSize({width,height});
      const bounds = await page.evaluate(() => {
        const rect = s => document.querySelector(s).getBoundingClientRect();
        return {width:document.documentElement.scrollWidth, height:document.documentElement.scrollHeight,
          headerGap: rect('#status').left-rect('h1').right, actionY:rect('#apply').bottom,
          modeGap:rect('.colors').top - rect('#modes').bottom};
      });
      console.log(width,height,bounds);
      assert.ok(bounds.width <= width && bounds.headerGap >= 0 && bounds.modeGap >= 0);
      if (height > 710) assert.ok(bounds.actionY <= height);
    }
    await page.setViewportSize({width:412,height:836});
    assert.equal(await read('#statusText'), '未連接');
    await tap('#apply');
    assert.equal(await read('#title'), '裝置連線');
    await tap('#info summary');
    await tap('#copyReport');
    assert.deepEqual(await requests(), ['refresh','copy']);
    assert.equal(await page.evaluate(() => window.dismissSheet()), true);
    assert.equal(await page.evaluate(() => window.dismissSheet()), false);

    // Previewing, editing and reloading must not send commands.
    await tap('#editColor');
    await page.fill('#code','GGGGGG');
    assert.ok(await page.isDisabled('#accept'));
    await page.fill('#code','#33DD88');
    await tap('#accept');
    assert.equal(await read('#hex'),'#33DD88');
    await tap('#editColor');
    await page.fill('#code','ffaaaa');
    await tap('#dismiss');
    assert.equal(await read('#hex'),'#33DD88');
    await tap('[data-mode="2"]');
    await page.locator('#level').fill('48');
    assert.equal(await read('#percentage'),'48%');
    assert.deepEqual(await requests(),['refresh','copy']);
    await page.reload();
    assert.equal(await read('#percentage'),'48%');
    assert.equal(await read('#hex'),'#33DD88');
    assert.equal(await page.locator('[data-mode="2"]').getAttribute('aria-pressed'),'true');
    await usb('permission');
    await tap('#apply');
    assert.deepEqual(await requests(),['request']);
    await usb('requesting');
    assert.ok(await page.isDisabled('#apply'));
    await usb('permission');
    await page.evaluate(() => window.onUsbEvent('denied'));
    assert.match(await read('#toast'),/未取得/);
    await usb('ready');
    assert.deepEqual(await requests(),['request']);
    await tap('#apply');
    assert.deepEqual((await requests()).at(-1),[2,0x33dd88,48]);
    await usb('ready',true);
    assert.ok(await page.isDisabled('#apply'));
    await usb('ready');
    await page.evaluate(() => window.onUsbEvent('transfer 31'));
    assert.match(await read('#toast'),/失敗/);
    await tap('[data-mode="4"]');
    assert.ok(await page.isDisabled('#level') && await page.isDisabled('#hue'));
    await tap('#apply');
    assert.deepEqual((await requests()).at(-1),[4,0x33dd88,48]);
    await tap('#switch');
    assert.equal(await read('#applyText'),'關閉耳機燈光');
    await tap('#apply');
    assert.equal((await requests()).at(-1)[0],0);
    await tap('#switch');
    await tap('[data-mode="1"]');
    await page.locator('#hue').fill('120');
    assert.equal(await read('#hex'),'#00FF00');
    await tap('#swatches button:nth-child(5)');
    await tap('#apply');
    assert.deepEqual((await requests()).at(-1),[1,0x318cff,48]);
    await tap('[data-mode="3"]');
    const before = await requests();
    await tap('#apply');
    await tap('#cancel');
    assert.deepEqual(await requests(),before);
    await tap('#apply');
    await usb('absent');
    await tap('#confirm');
    assert.deepEqual(await requests(),before);
    await usb('ready');
    await tap('#apply');
    await tap('#confirm');
    assert.deepEqual((await requests()).at(-1),[3,0x318cff,48]);
    await usb('other');
    await tap('#apply');
    assert.equal(await read('#connection'),'型號不符');
    assert.equal((await requests()).at(-1),'refresh');
    for (const [language,localized] of Object.entries(dictionary)) {
      assert.ok(configured.includes('"' + language + '"'));
      assert.deepEqual(Object.keys(localized).sort(),expected);
      assert.equal(localized.palette.split(',').length,7);
      assert.ok(Object.values(localized).every(v => v.trim().length));
      await page.goto('https://appassets.androidplatform.net/index.html?'+language+'#'+language);
      await page.evaluate(() => { localStorage.clear(); });
      await page.reload();
      await page.evaluate(() => document.fonts.ready);
      assert.equal(await page.evaluate(() => document.documentElement.lang), language);
      assert.equal(await page.evaluate(() => window.uiReady),true);
      await usb('ready');
      assert.equal(await read('#applyText'),localized.apply);
      for (const [width,height] of [[320,640],[390,844],[700,360],[844,390]]) {
        await page.setViewportSize({width,height});
        const overflow = await page.evaluate(() => {
          const html = document.documentElement;
          const labels = [...document.querySelectorAll('#modes button,#status,#apply,.bar')];
          let issues = labels.filter(b => b.scrollWidth > b.clientWidth + 1 || b.scrollHeight > b.clientHeight + 1)
            .map(b => [b.textContent.trim(),b.scrollWidth,b.clientWidth,b.scrollHeight,b.clientHeight]);
          if (html.scrollWidth > innerWidth) issues.push(['page',html.scrollWidth,innerWidth]);
          return issues;
        });
        assert.deepEqual(overflow,[],language+' '+width+' '+JSON.stringify(overflow));
      }
      await tap('#switch');
      assert.equal(await read('#applyText'),localized.turnOff);
      console.log('Locale OK',language);
    }
    assert.deepEqual(errors,[]);
    console.log('UI checks passed');
  } finally {
    await browser.close();
  }
})().catch(e => { console.error(e); process.exitCode = 1; });
