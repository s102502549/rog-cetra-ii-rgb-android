// Check the generated site without making any network requests.
const {chromium} = require('playwright');
const path = require('node:path');
const fs = require('node:fs');
const assert = require('node:assert/strict');
const {createHash} = require('node:crypto');
const dir = path.resolve(__dirname, '../docs');
const data = require(path.join(dir, 'app.json'));
const apex = data.pages.en;
const sitemap = fs.readFileSync(path.join(dir, 'sitemap.xml'), 'utf8');
const apk = fs.readFileSync(path.resolve(dir,'../distribution/Cetra-Light.apk'));
assert.equal(createHash('sha256').update(apk).digest('hex'),data.sha256);
assert.equal(data.bytes,apk.length);
assert.equal(Object.keys(data.pages).length,10);
assert.equal((sitemap.match(/<url>/g)||[]).length,10);
assert.equal((sitemap.match(/<xhtml:link/g)||[]).length,110);
assert.equal(fs.readFileSync(path.join(dir,'llms.txt'),'utf8'),fs.readFileSync(path.resolve(dir,'../llms.txt'),'utf8'));

(async () => {
  const browser = await chromium.launch({executablePath:process.env.CHROMIUM || undefined});
  try {
    const errors = [];
    const titles = new Set();
    const page = await browser.newPage();
    page.on('pageerror', e => errors.push(e.message));
    await page.route('**/*', route => {
      const url = route.request().url();
      if (!url.startsWith(apex)) { errors.push(url); return route.abort(); }
      const file = path.join(dir,url.slice(apex.length),url.endsWith('/')?'index.html':'');
      if (!fs.existsSync(file)) { errors.push(url); return route.abort(); }
      return route.fulfill({path:file});
    });
    for (const [lang,url] of Object.entries(data.pages)) {
      assert.ok(sitemap.includes('<loc>'+url+'</loc>'));
      await page.goto(url);
      await page.evaluate(() => document.fonts.ready);
      const title = await page.title();
      titles.add(title);
      assert.match(title,/ROG Cetra II/);
      assert.equal(await page.locator('h1').count(),1);
      assert.equal(await page.locator('html').getAttribute('lang'),lang);
      assert.equal(await page.locator('[rel=canonical]').getAttribute('href'),url);
      assert.equal(await page.locator('link[hreflang]').count(),11);
      assert.equal(await page.locator('.download').getAttribute('href'),data.release_apk);
      const schema = JSON.parse(await page.locator('script[type="application/ld+json"]').textContent());
      const [app,web,faq] = schema['@graph'];
      assert.equal(app.downloadUrl,data.release_apk);
      assert.equal(app.softwareVersion,data.version);
      assert.equal(web.name,title);
      assert.equal(web.url,url);
      const answer = page.locator('details#lights-off[open]');
      const text = await answer.locator('p').textContent();
      assert.ok(text.includes('Cetra Light') && text.includes('USB-C') && text.includes('ROG Cetra II'));
      assert.equal(faq.mainEntity[0]['@id'], url + '#lights-off');
      assert.deepEqual(faq.mainEntity[0].acceptedAnswer.citation, data.lights_off_sources);
      assert.deepEqual(await answer.locator('a').evaluateAll(links => links.map(a => a.href)),
        data.lights_off_sources);
      assert.deepEqual(faq.mainEntity.map(q=>[q.name,q.acceptedAnswer.text]),await page.evaluate(
        ()=>[...document.querySelectorAll('.faq details')].map(d=>[d.querySelector('summary').textContent,d.querySelector('p').textContent])));
      const local = await page.evaluate(base => Array.from(document.querySelectorAll('[href],img[src],script[src]'))
        .map(el => el.href || el.src).filter(url => typeof url === 'string' && url.startsWith(base)),apex);
      for (const link of local) {
        const pathname = link.slice(apex.length).split('#')[0];
        assert.ok(fs.existsSync(path.join(dir,pathname)),link);
      }
      for (const [width,height] of [[320,690],[390,844],[768,1024],[1280,850]]) {
        await page.setViewportSize({width,height});
        const metrics = await page.evaluate(() => {
          const rect = s=>document.querySelector(s).getBoundingClientRect();
          return [document.documentElement.scrollWidth,rect('nav').left-rect('.brand').right,
            rect('.download').bottom,rect('h1').height];
        });
        assert.ok(metrics[0] <= width && metrics[1] >= 0,lang+' '+width+' '+metrics.join(' '));
        if(width===390) console.log(lang,'mobile CTA at', Math.round(metrics[2]),'px');
      }
      await page.locator('button[data-color="#318CFF"]').click();
      assert.equal(await page.locator('output').textContent(),'#318CFF');
      await page.locator('button[data-color=""]').click();
      assert.equal(await page.locator('.lightSource').first().evaluate(el=>getComputedStyle(el).opacity),'0');
      assert.deepEqual(errors,[]);
    }
    assert.equal(titles.size,10);
    console.log('All site checks passed');
  } finally { await browser.close(); }
})().catch(e => {console.error(e);process.exitCode=1;});
