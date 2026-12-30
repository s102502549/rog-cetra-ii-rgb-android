// Reproduce the product illustrations from the APK assets with a simulated USB state.
const {chromium} = require('playwright');
const fs = require('node:fs');
const path = require('node:path');
const src = path.resolve(__dirname, '../app/src/main/assets');
const out = path.resolve(__dirname, '../docs/assets');
const markup = fs.readFileSync(path.join(src,'index.html'), 'utf8');
const buds = markup.match(/<svg class="buds".*?<\/svg>/s)[0];

(async () => {
  const browser = await chromium.launch({executablePath:process.env.CHROMIUM || undefined});
  try {
    fs.mkdirSync(out,{recursive:true});
    const p = await browser.newPage({viewport:{width:390,height:826},deviceScaleFactor:1.5,
      isMobile:true,hasTouch:true,reducedMotion:'reduce'});
    const dictionary = Object.fromEntries(fs.readdirSync(path.join(src,'locales'))
      .map(file => [file.split('.')[0], require(path.join(src,'locales',file))]));
    await p.route('**/*', route => {
      const asset = path.basename(new URL(route.request().url()).pathname);
      return route.fulfill({path:path.join(src,asset)});
    });
    await p.addInitScript(dict => {
      const language = location.hash.slice(1);
      window.Cetra = {strings:() => JSON.stringify({...dict[language],language,version:'1.1.0'})};
      localStorage.clear();
    },dictionary);
    for (const lang of Object.keys(dictionary)) {
      await p.goto('https://appassets.androidplatform.net/index.html?'+lang+'#'+lang);
      await p.evaluate(async () => {
        await document.fonts.ready;
        window.onUsb('ready','',false);
        document.querySelector('[data-mode="2"]').click();
        document.querySelector('#swatches button:nth-child(5)').click();
        const level = document.getElementById('level');
        level.value = '72';
        level.dispatchEvent(new Event('input'));
      });
      await p.screenshot({path:path.join(out,'app-'+lang+'.jpg'),quality:94});
    }
    const card = await browser.newPage({viewport:{width:1200,height:630}});
    const font = fs.readFileSync(path.join(src,'ChakraPetch-BoldItalic.ttf')).toString('base64');
    for (const tw of [false,true]) {
      await card.setContent(`<!doctype html><html lang="${tw?'zh-Hant':'en'}"><style>
      @font-face{font-family:Chakra;src:url(data:font/ttf;base64,${font});font-style:italic;font-weight:700}
      *{margin:0;box-sizing:border-box}
      body{background:radial-gradient(ellipse 470px 350px at 75% 50%,#54202c 0%,#22131d 52%,transparent 100%),#090a0e;color:white;font-family:Arial,sans-serif;overflow:hidden}
      body:before{content:"";position:absolute;inset:0;background:radial-gradient(#ffbac64a .9px,transparent 1.1px) 0 0 / 16px 16px;mask-image:radial-gradient(ellipse 530px 360px at 75% 50%,#000,transparent)}
      .brand{font:italic 700 35px Chakra;display:flex;align-items:center;gap:13px;position:absolute;top:61px;left:67px}
      .brand svg{width:43px}
      .buds{position:absolute;top:122px;left:525px;width:696px;height:416px;color:#ff2945;filter:drop-shadow(0 20px 21px #000b)}
      h1{position:absolute;top:181px;left:65px;font:bold 107px/.98 Arial;letter-spacing:-7px}
      h1 span{display:block;color:#ff425a}
      :lang(zh) h1{font:bold 87px/1.25 "Noto Sans CJK TC";letter-spacing:-5px;top:169px}
      p{position:absolute;left:69px;top:441px;color:#d8d7df;font-size:27px;font-weight:500;line-height:1.45}
      aside{position:absolute;bottom:57px;left:70px;right:70px;display:flex;align-items:center;gap:19px;font:16px monospace;color:#b9bac8;letter-spacing:2px}
      aside b{background:#35333f;height:1px;flex:1}
      i{width:132px;height:6px;border-radius:4px;background:linear-gradient(90deg,#ff344b,#ffd54d,#2efbad,#31a2ff,#b568ff)}
      </style><div class="brand"><svg viewBox="0 0 32 28"><path fill="#ff304d" d="M12 2h9L9 26H0zM24 2h7L19 26h-7z"/></svg>CETRA LIGHT</div>
      ${buds}
      <h1>${tw?'關掉燈光<span>繼續聽歌</span>':'Lights out.<span>Sound on.</span>'}</h1>
      <p>${tw?'ROG Cetra II 有線版，直接用 Android 控制 RGB':'ROG Cetra II RGB control for Android'}</p>
      <aside>USB-C &nbsp; / &nbsp; OFFLINE &nbsp; / &nbsp; NO ROOT<b></b><i></i></aside></html>`);
      await card.evaluate(() => document.fonts.ready);
      await card.screenshot({path:path.join(out,tw?'cetra-light-zh.png':'cetra-light.png')});
    }
  } finally {await browser.close();}
})().catch(e => {console.error(e);process.exitCode=1;});
