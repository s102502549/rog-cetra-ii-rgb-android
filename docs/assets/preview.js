// This illustration is local. The Android app handles all USB communication.
const panel = document.querySelector('.showcase');
const buttons = panel.querySelectorAll('button');
const preview = panel.querySelector('output');
panel.querySelector('.picker').hidden = false;
for (const button of buttons) {
  button.addEventListener('click', () => {
    for (const other of buttons) other.setAttribute('aria-pressed', String(button === other));
    const color = button.dataset.color;
    panel.style.setProperty('--light', color || '#323340');
    panel.style.setProperty('--power', color ? '1' : '0');
    preview.textContent = color || button.getAttribute('aria-label');
  });
}
