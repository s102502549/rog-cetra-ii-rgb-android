'use strict';

const $ = id => document.getElementById(id);
const modes = Array.from(document.querySelectorAll('[data-mode]'));
const t = JSON.parse(window.Cetra.strings());
document.documentElement.lang = t.language;
document.querySelectorAll('[data-text]').forEach(el => { el.textContent = t[el.dataset.text]; });
document.querySelectorAll('[data-label]').forEach(el => el.setAttribute('aria-label', t[el.dataset.label]));
$('version').textContent = t.version;
const names = t.palette.split(',');
const palette = ['FF304D','FF8C32','FFDB44','28E7A2','318CFF','A469FF','FFFFFF']
  .map((color, index) => [color, names[index]]);
const preferences = 'cetra-light-1';
const model = { mode: 1, rgb: 0xff304d, level: 100, on: true };
let state = 'absent', sending = false, lastFocus, timer, animation;
const reducedMotion = window.matchMedia('(prefers-reduced-motion: reduce)');
const valid = (n, max) => Number.isInteger(n) && n >= 0 && n <= max;
const asHex = n => n.toString(16).padStart(6, '0').toUpperCase();
const toChannels = n => [(n >> 16) & 255, (n >> 8) & 255, n & 255];

try {
  const saved = JSON.parse(localStorage.getItem(preferences));
  if (saved && [1, 2, 3, 4].includes(saved.mode) && valid(saved.rgb, 0xffffff)
      && valid(saved.level, 100) && typeof saved.on === 'boolean') {
    Object.assign(model, {mode:saved.mode, rgb:saved.rgb, level:saved.level, on:saved.on});
  }
} catch (_) { /* Preview also works if WebView storage is unavailable. */ }

function hueOf(rgb) {
  const [r,g,b] = toChannels(rgb);
  const high = Math.max(r,g,b), delta = high - Math.min(r,g,b);
  if (!delta) return 0;
  const sector = high === r ? (g-b)/delta : high === g ? 2+(b-r)/delta : 4+(r-g)/delta;
  return Math.round((sector * 60 + 360) % 360);
}

function fromHue(degrees) {
  const h = (degrees % 360) / 60;
  const x = Math.round(255 * (1-Math.abs(h%2 - 1)));
  const [r,g,b] = [[255,x,0],[x,255,0],[0,255,x],[0,x,255],[x,0,255],[255,0,x]][Math.floor(h)];
  return (r<<16) + (g<<8) + b;
}

function message(text) {
  clearTimeout(timer);
  $('toast').textContent = text;
  $('toast').hidden = false;
  timer = setTimeout(() => { $('toast').hidden = true; }, 3100);
}

for (const [value, label] of palette) {
  const button = document.createElement('button');
  button.setAttribute('aria-label', label);
  button.dataset.value = value;
  button.style.setProperty('--color', '#' + value);
  button.onclick = () => {
    model.rgb = parseInt(value, 16);
    render();
  };
  $('swatches').appendChild(button);
}

function preview() {
  cancelAnimationFrame(animation);
  const art = document.querySelector('.stage');
  const cycle = model.mode === 4;
  const power = !model.on ? 0 : cycle ? 1 : model.level / 100 * (Math.max(...toChannels(model.rgb)) / 255);
  const moving = power > 0 && model.mode !== 1 && !reducedMotion.matches && !document.hidden;
  art.style.setProperty('--led', cycle ? '#a469ff' : 'var(--chosen)');
  art.style.setProperty('--power', power);
  if (!moving) return;

  const start = performance.now();
  let last = -Infinity;
  function tick(t) {
    if (t-last >= 50) {
      last = t;
      const seconds = (t - start) / 1000;
      if (cycle) {
        art.style.setProperty('--led', '#' + asHex(fromHue((seconds * 30) % 360)));
      } else {
        // Keep previews local to the earpieces and slower than one blink per second.
        const intensity = model.mode === 2 ? .56 + .44*Math.cos(seconds*Math.PI/2)
                                         : (seconds%1.6 < .85 ? 1 : .06);
        art.style.setProperty('--power', power*intensity);
      }
    }
    animation = requestAnimationFrame(tick);
  }
  tick(performance.now());
}

function render(keepHue = false) {
  const {mode, rgb, level, on} = model;
  const cycle = mode === 4;
  const hex = asHex(rgb);
  document.documentElement.style.setProperty('--chosen', '#' + hex);
  document.documentElement.style.setProperty('--level', level + '%');
  $('panel').classList.toggle('off', !on);
  $('panel').classList.toggle('cycle', cycle && on);
  $('powerText').textContent = on ? t.on : t.off;
  $('switch').setAttribute('aria-checked', String(on));
  for (const b of modes) {
    b.setAttribute('aria-pressed', String(on && Number(b.dataset.mode) === mode));
    b.disabled = !on;
  }
  $('hex').textContent = '#' + hex;
  $('editColor').hidden = cycle && on;
  $('auto').hidden = !cycle || !on;
  if (!keepHue) $('hue').value = hueOf(rgb);
  $('hue').setAttribute('aria-valuetext', '#' + hex);
  $('level').value = level;
  $('percentage').textContent = !on ? '0%' : cycle ? t.automatic : level + '%';
  for (const b of $('swatches').children) {
    b.setAttribute('aria-pressed', String(!cycle && hex === b.dataset.value));
  }
  for (const control of [$('editColor'), $('hue'), $('level'), ...$('swatches').children]) {
    control.disabled = !on || cycle;
  }
  try { localStorage.setItem(preferences, JSON.stringify(model)); } catch (_) {}
  preview();
  updateAction();
}

$('switch').onclick = () => { model.on = !model.on; render(); };
for (const button of modes) {
  button.onclick = () => { model.mode = Number(button.dataset.mode); render(); };
}
$('level').oninput = e => { model.level = Number(e.target.value); render(); };
$('hue').oninput = e => { model.rgb = fromHue(Number(e.target.value)); render(true); };
document.addEventListener('visibilitychange', preview);
reducedMotion.addEventListener?.('change', preview);

function openSheet(id, title) {
  lastFocus = document.activeElement;
  $('title').textContent = title;
  for (const pane of document.querySelectorAll('.pane')) pane.hidden = pane.id !== id;
  $('overlay').hidden = false;
  $('toast').hidden = true;
  document.querySelector('main').inert = true;
  document.body.style.overflow = 'hidden';
  document.querySelector('.sheet').scrollTop = 0;
  $('dismiss').focus({preventScroll:true});
}

window.dismissSheet = function() {
  if ($('overlay').hidden) return false;
  document.querySelector('main').inert = false;
  $('overlay').hidden = true;
  document.body.style.overflow = '';
  lastFocus?.focus({preventScroll:true});
  return true;
};
$('dismiss').onclick = $('cancel').onclick = window.dismissSheet;
$('overlay').onclick = e => { if (e.target === $('overlay')) window.dismissSheet(); };
document.addEventListener('keydown', e => { if (e.key === 'Escape') window.dismissSheet(); });

// Use a draft, so closing the editor discards edits without changing the active preview.
const channels = ['R','G','B'].map((key, i) => {
  const label = document.createElement('label');
  label.innerHTML = '<span>' + key + '</span><span class="track"><div class="rail"></div>' +
    '<input type="range" min="0" max="255" aria-label="' + ['R','G','B'][i] +
    '"></span><output></output>';
  label.style.setProperty('--channel', ['#ff304d','#35e59c','#309aff'][i]);
  const slider = label.querySelector('input');
  slider.oninput = () => draft(channels.reduce((n, slider) => (n<<8) | Number(slider.value), 0));
  $('rgb').appendChild(label);
  return slider;
});
let draftRgb;
function draft(rgb, keepCode = false) {
  draftRgb = rgb;
  if (!keepCode) $('code').value = asHex(rgb);
  $('patch').style.background = '#' + asHex(rgb);
  $('accept').disabled = false;
  $('code').parentElement.classList.remove('invalid');
  toChannels(rgb).forEach((n, i) => {
    channels[i].value = n;
    channels[i].parentElement.nextElementSibling.textContent = n;
  });
}
$('editColor').onclick = () => {
  draft(model.rgb);
  openSheet('editor', t.editor);
};
$('code').onfocus = () => $('code').select();
$('code').oninput = () => {
  const text = $('code').value.trim().replace(/^#/, '');
  if (/^[a-f0-9]{6}$/i.test(text)) {
    $('code').value = text;
    draft(parseInt(text,16), true);
  } else {
    $('accept').disabled = true;
    $('code').parentElement.classList.add('invalid');
  }
};
$('code').onkeydown = e => { if (e.key === 'Enter') $('accept').click(); };
$('accept').onclick = () => {
  model.rgb = draftRgb;
  window.dismissSheet();
  render();
};

const states = ['absent', 'other', 'noHid', 'multiple', 'unsupported', 'unavailable',
                'permission', 'requesting', 'ready'];

function updateAction() {
  let label = t.connect, icon = 'usb';
  if (sending) {
    label = t.sending;
  } else if (state === 'ready') {
    label = model.on ? t.apply : t.turnOff;
    icon = model.on ? 'check' : 'power';
  } else if (state === 'permission') label = t.grant;
  else if (state === 'requesting') label = t.requesting;
  $('applyText').textContent = label;
  $('applyIcon').setAttribute('href', '#' + icon);
  $('apply').disabled = sending || state === 'requesting';
}

window.onUsb = function(next, report, busy) {
  state = states.includes(next) ? next : 'unavailable';
  sending = busy;
  document.body.dataset.state = state;
  const display = t[state], advice = t['help_' + state];
  $('statusText').textContent = $('connection').textContent = display;
  $('status').setAttribute('aria-label', t.connection + ', ' + display);
  $('guidance').textContent = advice;
  $('report').textContent = report;
  $('rescan').textContent = state === 'ready' ? t.back : state === 'permission' ? t.grant :
    state === 'requesting' ? t.requesting : t.rescan;
  $('rescan').disabled = state === 'requesting';
  $('copyReport').hidden = !window.Cetra;
  updateAction();
};

window.onUsbEvent = function(code) {
  if (code === 'granted' && !$('device').hidden) window.dismissSheet();
  message(t[code] || t.failed);
};

function connect() {
  $('info').open = false;
  openSheet('device', t.connection);
  window.Cetra?.refresh();
}
$('status').onclick = connect;
$('rescan').onclick = () => {
  if (state === 'ready') window.dismissSheet();
  else if (state === 'permission') window.Cetra?.requestUsb();
  else {
    window.Cetra?.refresh();
    message(t.scanning);
  }
};
$('copyReport').onclick = () => window.Cetra?.copyDetails();

function send() {
  if (state !== 'ready' || sending) return;
  window.Cetra?.apply(model.on ? model.mode : 0, model.rgb, model.level);
}
$('apply').onclick = () => {
  if (state === 'permission') window.Cetra?.requestUsb();
  else if (state !== 'ready') connect();
  else if (model.on && model.mode === 3) openSheet('warning', t.confirm);
  else send();
};
$('confirm').onclick = () => { window.dismissSheet(); send(); };

window.onUsb('absent', 'Cetra Light ' + t.version + '\nUSB  —', false);
render();
window.uiReady = true;
