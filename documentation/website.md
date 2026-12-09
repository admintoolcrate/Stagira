# The website

https://stagira.toolcrate.cc, built by GitHub Pages with Jekyll from `docs/` on `main` (the
"pages build and deployment" workflow runs on every push). The domain is set in `docs/CNAME`.
The site follows `docs/family-look.md` ("Websites"), and is one of five built from the same
layout, stylesheet and script.

## Pages

| Page | File | What is on it |
|---|---|---|
| Home | `docs/index.html` | The opening (a line in italic Garamond, the tagline as the heading, a few sentences, one button, a line of facts), the app's screens in a phone framed in the cloth, then How it works, a passage on a cloth band, What it does, Privacy, Questions, The family |
| Privacy policy | `docs/play-store/privacy-policy.md`, served at `/privacy/` | What the app keeps, what leaves the phone, and how to delete your data (old addresses redirect) |
| Support us | `docs/support.html`, `/support/` | The Ko-fi page, embedded |
| Not found | `docs/404.html` | A plain way back home |

The phone on the home page shows the store screenshots from `docs/play-store/screenshots/`; each
slide has alt text and a caption that must match its picture.

## Shared files (identical in all five sites)

- `docs/_layouts/default.html`: head, the header on a slim bar of the cloth (the mark, the nav:
  What it does, Privacy, Questions, Support us; the light/dark button), the main content, and the
  footer on the cloth with the family list and credits.
- `docs/assets/site.css`: all styling. Colours come from CSS variables set from `cloth` and
  `foil` in `_config.yml`; nothing else in the CSS is app-specific.
- `docs/assets/site.js`: the light/dark toggle (stored under `theme_key`), and the phone's
  carousel (swipe, dots, arrows, arrow keys).

A change to any of these goes to all five repositories together.

## Configuration (`docs/_config.yml`)

`title`, `tagline`, `url`, `description`, `repo`, `footer_blurb`, `og_alt`, `credits`, `kofi`,
the app's `cloth` and `foil`, `theme_key`, and `family` (name, url, mark and one line for each of
the five apps, used by the footer and The family). `exclude` keeps working files out of the
site: `play-store/RELEASE.md`, `data-safety.md`, `store-listing.md`, `production-access.md`,
`family-look.md` and `intents.md`.

Assets: `docs/assets/mark.svg` (the favicon and header mark), `assets/family/*.svg` (each app's
mark), `assets/og.jpg` (the link preview), `assets/fonts/` (Inter and EB Garamond, with their
licences).

## Keeping it true to the app

When something a person would notice changes in the app, the same change updates the home page,
`README.md`, the store listing (`docs/play-store/store-listing.md`, then pasted into Play
Console) and, if it touches data, the privacy policy. After redrawing the store screenshots, check
each slide's alt text and caption still fit.

## To do

- A "Get it on Google Play" button once the app is in production.
- `CLAUDE.md` mentions a delete-your-data page; today that is the "Deleting your data" section of
  the privacy policy. Play asks for a deletion link only for apps with accounts, so the section is
  enough unless that changes.
