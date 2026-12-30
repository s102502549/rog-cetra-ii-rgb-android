"""Generate static GitHub Pages HTML and the cross-language site map. Python 3.9+."""
import json
import re
from hashlib import sha256
from html import escape as h
from pathlib import Path
from translations import PAGES

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "docs"
APK = ROOT / "distribution/Cetra-Light.apk"
ASSETS = ROOT / "app/src/main/assets"
OWNER = "s102502549"
NAME = "rog-cetra-ii-rgb-android"
REPO = f"https://github.com/{OWNER}/{NAME}"
BASE = f"https://{OWNER}.github.io/{NAME}/"
VERSION = "1.1.0"
REL = f"{REPO}/releases"
APK_URL = f"{REL}/download/v{VERSION}/{APK.name}"
LIGHTING_SOURCES = (
    f"{REL}/tag/v{VERSION}",
    f"{REPO}/blob/v{VERSION}/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38",
    f"{REPO}/blob/v{VERSION}/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35",
)
HASH = sha256(APK.read_bytes()).hexdigest()
assert HASH == (APK.parent / "SHA256SUMS").read_text().split()[0]
LANGS = sorted(file.stem for file in (ASSETS / "locales").glob("*.json"))
CERT = "6de2c5f490357cb2343ec82ffc70fe2eb90b7a83e156b99576b5c8d6c0524b11"
BUDS = re.search(r'<svg class="buds".+?</svg>', (ASSETS / "index.html").read_text(), re.S)[0]
LOGO = '<svg viewBox="0 0 32 28" aria-hidden="true"><path fill="#ff304d" d="M12 2h9L9 26H0zM24 2h7L19 26h-7z"/></svg>'
GLOBE = '<svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.65" aria-hidden="true"><circle cx="12" cy="12" r="10"/><ellipse cx="12" cy="12" rx="4.5" ry="10"/><path d="M2 12h20"/></svg>'
ARROW = '<svg width="21" height="21" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M12 3v12m-5-5 5 5 5-5M4 16v4h16v-4"/></svg>'
OFF = '<svg width="21" height="21" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" aria-hidden="true"><path d="M12 2v10M6.5 5.5a9 9 0 1 0 11 0"/></svg>'


def write_page(tag, t):
    folder = OUT / t['path']
    folder.mkdir(parents=True, exist_ok=True)
    url = BASE + t['path']
    root = "../" if t['path'] else "./"
    assets = root + "assets/"
    ui = json.loads((ASSETS / f'locales/{tag}.json').read_text())
    hero = "cetra-light-zh.png" if tag == "zh-Hant" else "cetra-light.png"
    img = f"app-{tag}.jpg"
    head_tags = []
    if url == BASE:
        head_tags.append('<meta name="google-site-verification" content="pKQnBwLhaUVVJu_eyrszNS07mp-u0GR3Kc4h-UHEMcQ" />')
    lang_menu = []
    for lang, other in PAGES.items():
        head_tags.append(f'<link rel="alternate" hreflang="{lang}" href="{BASE}{other["path"]}">')
        active = ' aria-current="page"' if lang == tag else ''
        lang_menu.append(f'<a href="{root}{other["path"]}" hreflang="{lang}" lang="{lang}"{active}>{other["language"]}</a>')
    questions = [{"@type": "Question", "@id": url + "#lights-off",
                  "name": t["lighting_question"],
                  "acceptedAnswer": {"@type": "Answer", "text": t["lighting_answer"],
                                     "citation": LIGHTING_SOURCES}}]
    questions.extend({"@type": "Question", "name": q,
                      "acceptedAnswer": {"@type": "Answer", "text": a}} for q, a in t["faq"])
    schema = {
        "@context": "https://schema.org",
        "@graph": [
            {"@type": "SoftwareApplication", "@id": BASE + "#software",
             "name": "Cetra Light", "url": BASE, "sameAs": REPO,
             "description": t["intro"], "applicationCategory": "UtilitiesApplication",
             "operatingSystem": "Android 5.0+", "softwareRequirements": t["device"],
             "availableOnDevice": "Android USB Host", "softwareVersion": VERSION,
             "fileSize": f"{APK.stat().st_size} bytes", "inLanguage": LANGS,
             "isAccessibleForFree": True,
             "downloadUrl": APK_URL, "installUrl": f"{REL}/tag/v{VERSION}",
             "image": BASE + "assets/" + hero, "screenshot": BASE + "assets/" + img,
             "offers": {"@type": "Offer", "price": "0", "priceCurrency": "USD", "url": REL + "/latest"},
             "featureList": [ui[item] for item in ("turnOff","static","breathe","cycle","strobe","brightness")]},
            {"@type": "WebPage", "@id": url + "#page", "url": url,
             "name": t["title"], "inLanguage": tag, "description": t["intro"],
             "mainEntity": {"@id": BASE + "#software"}, "hasPart": {"@id": url + "#faq"}},
            {"@type": "FAQPage", "@id": url + "#faq", "inLanguage": tag,
             "name": t["faq_title"], "about": {"@id": BASE + "#software"},
             "mainEntity": questions}
        ]
    }
    buttons = []
    for index, color in [(0,"#FF304D"), (1,"#FF8C32"), (3,"#28E7A2"), (4,"#318CFF"), (5,"#A469FF")]:
        buttons.append(f'<button type="button" aria-label="{h(ui["palette"].split(",")[index])}" aria-pressed="{str(index==0).lower()}" data-color="{color}"><i style="--swatch:{color}"></i></button>')
    buttons.append(f'<button type="button" aria-label="{h(ui["off"])}" aria-pressed="false" data-color="">{OFF}</button>')
    steps = "".join(f'<li><span class="num" aria-hidden="true">{i:02}</span><div><h3>{h(title)}</h3><p>{h(desc)}</p></div></li>' for i,(title,desc) in enumerate(t["steps"],1))
    label,heading,*labels = t["checks"]
    checks = "".join(f'<div><dt>{h(key)}</dt><dd>{h(t[name])}</dd></div>' for key,name in zip(labels,("model","device","tested")))
    sources = ' · '.join(f'<a href="{href}">{h(label)}</a>'
                         for label,href in zip(t["references"], LIGHTING_SOURCES))
    faq = (f'<details id="lights-off" open><summary>{h(t["lighting_question"])}</summary>'
           f'<p>{h(t["lighting_answer"])}</p><small>v{VERSION} · {sources}</small></details>\n')
    faq += "".join(f'<details><summary>{h(q)}</summary><p>{h(a)}</p></details>\n' for q,a in t["faq"])
    title, desc = h(t['title']), h(t['intro'])
    (folder / 'index.html').write_text(f'''<!doctype html>
<html lang="{tag}">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>{title}</title>
<meta name="description" content="{desc}">
<meta name="robots" content="index,follow,max-image-preview:large,max-snippet:-1">
<meta name="theme-color" content="#090a0f">
<link rel="canonical" href="{url}">
{chr(10).join(head_tags)}
<link rel="alternate" hreflang="x-default" href="{BASE}">
<link rel="alternate" type="application/json" href="{root}app.json" title="Cetra Light JSON">
<link rel="alternate" type="text/markdown" href="{root}llms-full.txt" title="Cetra Light Markdown">
<link rel="sitemap" type="application/xml" href="{root}sitemap.xml">
<meta property="og:type" content="website">
<meta property="og:site_name" content="Cetra Light">
<meta property="og:locale" content="{t["og"]}">
<meta property="og:title" content="{title}">
<meta property="og:description" content="{desc}">
<meta property="og:url" content="{url}">
<meta property="og:image" content="{BASE}assets/{hero}">
<meta property="og:image:alt" content="{title}">
<meta property="og:image:width" content="1200">
<meta property="og:image:height" content="630">
<meta name="twitter:card" content="summary_large_image">
<meta name="twitter:title" content="{title}">
<meta name="twitter:description" content="{desc}">
<meta name="twitter:image" content="{BASE}assets/{hero}">
<link rel="icon" href="{assets}mark.svg" type="image/svg+xml">
<link rel="stylesheet" href="{assets}site.css">
<script type="application/ld+json">{json.dumps(schema,ensure_ascii=False,indent=2)}</script>
<script defer src="{assets}preview.js"></script>
</head>
<body>
<header>
<a class="brand" href="./">{LOGO}CETRA LIGHT</a>
<nav>
<a href="#faq">{t["help"]}</a><a href="{REPO}">GitHub ↗</a>
<details><summary>{GLOBE}{t["language"]}</summary>
<div>{"".join(lang_menu)}</div></details>
</nav>
</header>
<main>
<section class="hero">
<div>
<h1><small class="kicker">ROG CETRA II RGB &nbsp; / &nbsp; ANDROID</small>{h(t["headline"][0])} <span>{h(t["headline"][1])}</span></h1>
<p class="intro">{desc}</p>
<div class="links"><a class="download" href="{APK_URL}">{ARROW}{h(t["install"])}</a>
<a href="#guide">{h(t["how"])} ↓</a></div>
<div class="meta"><a href="{REL}/tag/v{VERSION}">v{VERSION}</a> · {round(APK.stat().st_size/1024)} KiB · Android 5.0+ · USB-C</div>
</div>
<div class="showcase">
{BUDS}
<figure class="picker" hidden>
<div role="group" aria-label="{h(ui['color'])}">{"".join(buttons)}</div>
<figcaption>{h(ui['preview'])} &nbsp; / &nbsp; <output>#FF304D</output></figcaption>
</figure>
</div>
</section>
<section class="section guide" id="guide">
<div>
<p class="section-label">01 &nbsp; / &nbsp; {t["how"]}</p>
<h2>{h(t['guide'])}</h2><ol>{steps}</ol>
<p class="try">{h(t['colors'])}</p>
</div>
<figure>
<img width="585" height="1239" loading="lazy" src="{assets}{img}" alt="{h(t['caption'])}">
<figcaption class="caption">{h(t['caption'])}</figcaption>
</figure>
</section>
<section class="section facts" id="compatibility">
<div><p class="section-label">02 &nbsp; / &nbsp; {h(label)}</p>
<h2>{h(heading)}</h2>
<a href="{REPO}/issues/new?template=compatibility.yml">{h(t['report'])} ↗</a></div>
<dl>{checks}</dl>
</section>
<section id="faq" class="section faq">
<div><p class="section-label">03 &nbsp; / &nbsp; FAQ</p>
<h2>{h(t['faq_title'])}</h2>
<a href="{APK_URL}">{h(t["install"])} ↓</a> &nbsp; · &nbsp; <a href="{REL}/download/v{VERSION}/SHA256SUMS">SHA-256 ↗</a></div>
<div>{faq}</div>
</section>
</main>
<footer>
<p>{h(t['note'])}</p>
<div><a href="{REPO}">GitHub</a><a href="{REPO}/blob/main/PRIVACY.md">{h(t['privacy'])}</a><a href="{root}llms.txt">llms.txt</a><a href="{root}app.json">JSON</a><a href="{root}sitemap.xml">Sitemap</a></div>
</footer>
</body>
</html>
''', encoding="utf-8")


def write_guides():
    guide = ["# ROG Cetra II on Android · Setup in 10 languages", "",
             " · ".join(f'[{p["language"]}](#{lang.lower()})' for lang,p in PAGES.items()), "",
             f"[Cetra-Light.apk]({APK_URL}) · [SHA-256]({REL}/download/v{VERSION}/SHA256SUMS) · [GitHub Releases]({REL}/latest)", ""]
    for lang, t in PAGES.items():
        guide.extend([f'<a id="{lang.lower()}"></a>', "", f'## {t["guide"]}', "",
                      t["intro"], "", f'**[{t["install"]}]({APK_URL})**', ""])
        guide.extend(f'{i}. **{title}** {body}' for i,(title,body) in enumerate(t['steps'], 1))
        guide.extend(["", t["colors"], "", f'### {t["checks"][0]}', "",
                      t['model'], "", t['device'], "", t['tested'], "",
                      f'### {t["faq_title"]}', ""])
        sources = " · ".join(f'[{label}]({href})' for label,href in zip(t["references"], LIGHTING_SOURCES))
        guide.extend([f'**{t["lighting_question"]}**', "", t["lighting_answer"], "",
                      f'v{VERSION} · {sources}', ""])
        for question,answer in t['faq']:
            guide.extend([f'**{question}**', "", answer, ""])
        guide.extend([f'[{t["report"]}]({REPO}/issues/new?template=compatibility.yml) · [{t["privacy"]}]({REPO}/blob/main/PRIVACY.md)', "", t["note"], ""])
    (ROOT/"GUIDE.md").write_text("\n".join(guide), encoding='utf-8')


def build():
    assert set(PAGES) == set(LANGS)
    write_guides()
    for lang, page in PAGES.items():
        write_page(lang, page)
    urls = {k:BASE+v['path'] for k,v in PAGES.items()}
    sitemap = ['<?xml version="1.0" encoding="UTF-8"?>',
               '<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9" xmlns:xhtml="http://www.w3.org/1999/xhtml">']
    for url in urls.values():
        sitemap.append(f'<url><loc>{url}</loc>')
        for tag, page in dict(urls, **{'x-default':BASE}).items():
            sitemap.append(f'<xhtml:link rel="alternate" hreflang="{tag}" href="{page}"/>')
        sitemap.append('</url>')
    sitemap.append('</urlset>')
    (OUT / 'sitemap.xml').write_text('\n'.join(sitemap)+'\n')
    data = dict(name="Cetra Light", version=VERSION, version_code=2, package_id="tw.cetralight",
                description=PAGES["en"]["intro"], project=REPO, languages=LANGS, pages=urls,
                release=REL+'/tag/v'+VERSION, release_apk=APK_URL, latest_apk=REL+"/latest/download/Cetra-Light.apk",
                sha256=HASH, bytes=APK.stat().st_size, signer_certificate_sha256=CERT,
                android=dict(min_api=21, minimum_version="5.0", target_api=36, requires_usb_host=True,
                             internet_permission=False, microphone_permission=False, root_required=False),
                hardware=dict(name="ASUS ROG Cetra II", connection="wired USB-C", usb_id="0B05:195A",
                              hid_interface=3, alternate_setting=0, lighting_zones=1,
                              excludes=["Cetra II Core 3.5 mm","ROG Cetra (first generation)","Cetra True Wireless"]),
                effects=["Static", "Breathing", "Cycle", "Strobe", "Off"],
                limitations=["Cycle uses automatic brightness and color","No audio or ANC controls",
                             "No LED readback","USB access may need to be granted after reconnecting"],
                how_to_turn_off=[step[1] for step in PAGES["en"]["steps"]],
                lights_off_sources=LIGHTING_SOURCES,
                hardware_reports=[dict(phone="Samsung Galaxy S26 Ultra",version="1.0",status="Owner reported lighting control works")],
                software_tests=dict(version=VERSION, robolectric_api=[23,25,26,30,32,33,36],physical_device_test=False),
                support=REPO+"/issues/new?template=compatibility.yml", independent_of_asus=True)
    (OUT / 'app.json').write_text(json.dumps(data, ensure_ascii=False, indent=2)+'\n')
    (OUT / 'llms.txt').write_text((ROOT / 'llms.txt').read_text())


if __name__ == "__main__":
    build()
