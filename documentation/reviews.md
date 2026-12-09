# Reviews

Design and quality reviews of the app and website, newest first. Each says what was checked,
what was found, and what changed; open questions stay open here until decided.

## 9 December 2026: 3.20 against the family look

Checked: the app's code, the review screens, a new full-length drawing of Settings and the
store screenshots, against every section of `docs/family-look.md` (colour, the cover, accent
lines, type, shape and space, plain-not-a-template, Settings, widgets, voice).

Fixed:

- **A third colour.** Material's `tertiary` was a bronze (`#A8834E`) by day, used for milestone
  figures, "tomorrow" in Coming up and the empty page's headline. It is now the accent itself:
  wine by day, gold at night.
- **The floating + button** was the soft tint with a shadow and an outline. It is now the
  accent, flat: the cloth with gold on it by day, gold with the cloth at night.
- **Spaced capitals.** The year card's "STAGIRA · 2026 SO FAR" is now "Stagira, 2026 so far";
  the widgets' header "● STAGIRA" is now "Stagira"; the Aristotle widget's "ARISTOTLE" is now
  "Aristotle".
- **A headline that turned halfway.** The empty goal list's "Day one starts / when you name it."
  turned gold and italic on its second line; it is now one sentence in one colour.
- **Giant quotation marks** in the Aristotle widget (34 sp, in the accent) are gone; the passage
  already sits in plain inverted commas. The unused `LedgerType.mark` style is removed.
- **Gradients.** The year card drew its cloth through a gradient brush (of one colour) and the
  widget-transparency preview stood on a gradient wallpaper; both are flat now.
- **No line under screen titles.** Settings, Appearance, Overview, the weekly review and a goal's
  page now have the accent line under the title (`TitleRule`, 0.75 dp, the accent at 60 %).
- **Settings order.** It was Look & feel, Personalise, Privacy & security, Reminders, Your data,
  Support Stagira, Help & about. It is now the family's: Appearance, Your ledger (Personalise),
  Reminders, Privacy, Your data, About (Stagira, Help & feedback, Free with no ads, The family).
- **The family** was missing from About: it now lists Lyceum, Telos, Kairos and Galene, each with
  its mark and one line, opening its website.
- **Setting rows** now use `titleMedium` for the title and `bodyMedium` muted for the detail.
- **Privacy in the family's words.** The note under Privacy now opens "No ads, no accounts, no
  analytics. Everything stays on your phone…", as `docs/family-look.md` ("Voice") asks.
- **Small colours:** the window's ink in `colors.xml` (`#121214`) is now the family's
  `#111111`; the safe-mode screen's grey trace box uses the card colour.

Open questions:

- **Emoji goal icons.** Monochrome Noto Emoji, chosen by the person for each goal. The family
  look's "no emoji" reads as being about decoration. Keep, or draw a small set of marks instead?
- **Garamond in widgets** via bitmaps, where the family look says Inter only. Kept for now: it
  keeps the widgets looking like the app. Should `docs/family-look.md` allow it, or should the
  widgets go to Inter?
- **The year card** is a rounded card on the cloth; the family look keeps the cloth to
  edge-to-edge bands. It is a picture made to share. Keep, and note the exception in
  `docs/family-look.md`?
- **Settings in cards** rather than rows divided by hairlines.

Checked and fine: the colour tokens; errors in ink, never red; true-black dark mode with the
softened gold; the cover and the cover band; Theme `Light · Dark` following the phone until
chosen; Cover on opening; the transparency slider (0–100 % in steps of 10, with a preview); the
section headings (a short rule over plain words); the accent line beside passages; Inter and
Garamond roles; 24 dp cards; no exclamation marks in the app's text; reminders off by default.
