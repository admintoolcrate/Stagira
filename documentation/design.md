# Design in the app

How `docs/family-look.md` is carried out in Stagira. The family look is the rule; this page says
where each part of it lives in the code, and lists the places where Stagira knowingly departs from it.
Stagira is the family's reference implementation, so the other four apps copy from here.

## Colour

- `ui/ToneTokens.kt` holds the neutral tokens: `white()` for day, `black()` for night (page,
  card, raised, high, ink, muted, line, hairline), exactly as in the family table.
- `ui/Theme.kt` holds Stagira's accent pair in `Tone.Stagira`: by day the wine cloth `#2C1418`
  with gold `#DDB46C` on it and the tint `#F3E5CC`; at night the softened gold `#B9945B` with the
  cloth on it and the cloth as the tint. There is one tone; `Tone.of()` maps any name an older
  version saved to it.
- `colorsFor()` maps the tokens onto Material roles: primary, secondary and tertiary are all the
  accent (a milestone is the accent too, not a third colour), the containers are the tint, and
  `error` is ink, so errors are said in words, never in red.
- The cloth itself (`Cloth`, `OnDusk`, `DuskGold` in `Theme.kt`) appears only on the cover, the
  cover band and the year card.
- The window behind the first frame uses `res/values/colors.xml` (`page`, `ink`, `page_night`).
- Changing theme fades the colours over 450 ms (`animated()` in `Theme.kt`).

## Type

- Fonts in `res/font`: Inter (variable; weights picked from its axis) and EB Garamond (regular,
  medium, italic).
- Material roles in `LedgerTypography` (`Theme.kt`): display in Garamond with tabular figures;
  headline Inter Light/Normal; title SemiBold; body Normal; label Medium.
- `LedgerType` holds the Garamond sizes used directly: `hero` (a goal's count, 96 sp), `count`
  (a list row, 40 sp), `name`, `passage`, `title` (screen titles, 30/34 sp) and `figure`.
- `capped()` limits big display type to 1.25x the system font size; body text scales fully.

## Lines, shapes and space

- `AccentRule` and `SectionHeading` in `ui/Components.kt` draw the accent lines: a short strong
  rule above a section's name, the line under a screen title, the line beside a passage.
- `Space` in `Theme.kt`: 4, 8, 12, 16, 24 and 32 dp. Content is capped at 640 dp wide
  (`readableWidth()`) on tablets and in landscape.
- `LedgerCard` (`Components.kt`): 24 dp corners, card colour, no shadow.
- The floating + button is the accent, flat: cloth with gold by day, gold with cloth at night.

## The cover

`ui/Cover.kt` (the same file in every family app, apart from its package and `CoverSpec`): the
cloth with its diagonal weave (`Modifier.cloth`), `CoverBand` for the top of the goal list, and
`CoverGate` for the full cover on opening. `StagiraCover` is Stagira's spec: the tally mark in
gold, the name, the label.

## Widgets

`widget/LedgerWidget.kt`: `palette()` (page colour at the chosen opacity, ink, muted, hairline
track, the accent) and `widgetRoot()` (24 dp corners, 18 dp for one-row widgets). The first line
is the app's name, "Stagira", in plain words. Counts and the Aristotle passage are EB Garamond,
drawn to bitmaps (see below).

## Known departures

Kept on purpose, or waiting for a decision. Each is listed in [reviews.md](reviews.md) when found.

- **Garamond in widgets.** The family look says widgets are Inter only, because Glance can't
  load fonts. Stagira draws its counts and passages in Garamond as tinted bitmaps instead, so the
  widget matches the app. Text size follows the widget, not the system font size.
- **Emoji goal icons.** Goals carry an emoji icon, drawn in monochrome Noto Emoji so it stays
  black and white. The family look's "no emoji" is about decoration; these are the person's own
  marks for their goals. Open question: keep, or replace with drawn marks.
- **The year card** is a rounded card on the cloth, where the family look keeps the cloth to
  edge-to-edge bands. It is a picture meant to be shared, so it carries the cover's colours
  on its own.
- **Settings cards.** Settings groups its rows in cards under each section name; the family look
  describes rows divided by hairlines. Both use the same tokens.
