# Stagira: documentation

How the app and its website are built, part by part, for whoever works on them next. It is kept
up to date with the code: when a change alters something described here, the same commit updates
the page.

| Page | What it covers |
|---|---|
| [app.md](app.md) | The Android app's architecture: packages, the ledger and how it is stored, sync, security, reminders, widgets, links from the sibling apps, feedback, quotations |
| [screens.md](screens.md) | Every screen, what is on it and where its code lives, including the Settings page section by section |
| [design.md](design.md) | How the family look (`docs/family-look.md`) is carried out in this app: colours, type, accent lines, the cover, widgets, and the known departures |
| [website.md](website.md) | stagira.toolcrate.cc: pages, the shared layout, configuration, publishing, and what must stay in step with the app |
| [building.md](building.md) | Building, tests, screenshots, the quotation check, and releasing to Google Play |
| [reviews.md](reviews.md) | A log of design and quality reviews: what was checked, what was found, what changed |

Other documents, kept where they are:

- `status.md`: where the app and the Play launch stand, and what comes next.
- `CLAUDE.md`: the working conventions.
- `docs/family-look.md`: the design language shared by the five ToolCrate apps.
- `README.md`: the feature list and the privacy model, for people reading the repository.
- `docs/intents.md`: what the sibling apps can ask Stagira.
- `docs/play-store/`: the store listing, data safety answers, privacy policy, release checklist
  and production-access answers.

## Keeping it current

- A change to a screen, a setting, a stored field, a widget or a website page updates the
  matching page here in the same commit.
- A new file or package goes into `app.md`'s map.
- A design review adds an entry to `reviews.md`, newest first.
- Write it the way the rest of the project is written: plain sentences, no marketing, and no
  model names or identifiers.
