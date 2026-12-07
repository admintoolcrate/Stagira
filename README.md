# Stagira

A minimal Android app (**Stagira** on your home screen) that does one thing: name a habit you're keeping —
*no more alcohol*, *no smoking*, *daily run* — and it counts the days.

> "…one swallow does not make spring, nor does one fine day…"
> — Aristotle, *Nicomachean Ethics* I.7, 1098a (tr. H. Rackham)

Website: https://stagira.toolcrate.cc (source in `docs/`).

## Features

- **Goals** — any number, counted from today or a past date, with an optional note on why each
  one matters. The count ticks over at midnight.
- **Vices and Virtues** — each goal either tackles a Vice (stop or cut down, like drinking less)
  or practises a Virtue (something good each day, like one good deed). Good days count on
  their own; you only log a slip if one happens. The new-goal form asks that first, then
  the name and start; why, target, weekdays and a private title sit under "More options".
- **Icons** — a black-and-white emoji beside each goal, drawn with the open-source Noto Emoji
  font (see *Third-party material*).
- **Private titles** — show a cover name ("No more corn") while the real name and note stay
  encrypted behind a PIN. Long-press the app's name on the Goals screen to reveal them; they hide
  again when you leave the app.
- **Home-screen widgets** — Goal (free): one goal you choose, its count large; wide, a "Resisted +1"
  button for Vices; tall, the goal's week. Overview (free): this week, days kept and what's coming
  up. Goals: several goals with progress. Aristotle: a passage from the Ethics, a new one each day.
  All: counts set in EB Garamond, from one cell up, Solid, Glass, Clear, Dusk or Dawn (the
  website's evening and morning gradients), each widget with its own background if you like
  (long-press it → settings), "Milestone today" in gold on the day. Private goals show their cover names;
  optionally hidden while locked.
- **Tablets and landscape** — screens keep a readable width in the middle.
- **Accessibility** — TalkBack labels throughout (including the private-titles action), large text
  capped for the big numbers only.
- **Crash reports without tracking** — saved on the phone, offered as a bug report next time.
- **From Google Play** — in-app updates download in the background; Play's review card is shown
  once, after a milestone of a week or more.
- **Targets** — an optional aim per goal (30, 90, 180 or 365 days); the ring fills towards it.
- **Archive** — hide finished or paused goals without losing them; restore any time.
- **Quick actions** — long-press a goal on the list to log a slip or archive it, with Undo. Hold +
  (or long-press the app icon) for Quick log: any goal's slip or urge, a new goal, the weekly review.
- **Sort** — as added, longest current run, next milestone, or name.
- **Suggestions** when adding a goal (No alcohol, Exercise, Read …) fill in the icon and type.
- **Personalise** — Aristotle passages, milestone celebrations and vibration can each be turned off.
- **Free, all of it** — every feature for everyone. No ads, no in-app purchases, no Google ad or
  billing libraries in the app.
- **Bug reports and feature requests** — from Settings → Help & feedback, sent through GitHub
  (pre-filled issue) or email (admin.toolcrate@gmail.com). Optional device details are shown
  before sending; goal data is never included.
- **Guide** — a short optional introduction on first launch, and an About page explaining the
  name, in Settings.
- **Try again** when you slip: the count restarts, the run is kept, and you get a short passage
  from Aristotle for the day (see *Quotations*).
- **Backdated entries** — change when a goal (or the current run) started by tapping its "since"
  date, and record a slip on any past day (or remove one), from the goal page or by
  tapping the day in its calendar. Runs, stats and the count all follow.
- **Calendar** — a month view for each goal (filled discs for kept days, rings for slips, a dot
  where you resisted an urge) and a **year view** of twelve small months; tap a month to open it.
- **Scheduled Virtues** — a Virtue can be due on chosen weekdays (e.g. Mon · Wed · Fri). Other
  days are rest days: no slip can fall on them, and stats count only the days that were due.
- **Weekly review** — the last seven days against the seven before (clean days, slips, urges
  resisted, milestones, a line per goal), with an optional weekly notification that never names
  a goal.
- **Your year** — on Overview: days kept, longest run, milestones and a line per goal for the
  year so far (or any earlier year), shareable as an image. Private goals are never named on it,
  and names can be left off altogether.
- **Urges resisted** — for Vices, one tap logs a moment you felt the urge and didn't, with Undo.
  Virtues have nothing to log on a good day: good days count on their own. Counted per day only; shown in stats and on the progress card, and never
  counted against you.
- **Progress** — measured by the gaps between slips: a verdict (Improving, Steady, Harder
  lately, or Unbroken), your typical run now against before (median of the last 3 runs vs the 3
  before), slips in the last 90 days against the 90 before, back-to-back slips (within 3 days),
  new personal bests, and days kept by month. Too little history says so rather than guessing.
- **Stats** — current, longest and average run; share of days kept; fresh starts; slips in the
  last 30 days; a chart of every run's length with a trend line and the median run (tap a bar
  for its dates).
- **Two tabs** — Goals is the ledger itself; Overview has the summary (days kept, share of days,
  kept this month), this week, milestones coming up and a combined calendar.
- **Automatic backup** (free) — a copy in a file you choose (on the phone or in your Drive),
  rewritten after each change; restore it on a new phone with Import. Without sync or a backup,
  Overview suggests one once a month after the first week.
- **Slip notes** — jot down what happened when you log a slip, or later from History. Notes on
  private goals are sealed with the real title.
- **Milestones** close together at first (1, 2, 3, 5, 7, 10, 14, 21, 30, 45, 60, 75, 90, 100 days),
  spreading out through the first year (120, 150, 180, 200, 250, 300), then a year, 400 and 500 days,
  18 months, two years, 750 and 1,000 days, and every year and every 500 days after. Years fall on
  the real anniversary. Reaching one shows a short celebration with an Aristotle passage; each
  milestone of a run gets a different one, from 71 passages verified word for word.
- **Log a slip** in two taps: Today, Yesterday, or another day from a calendar, with Undo.
- **App lock** with fingerprint, face or screen lock, locking immediately or after 1 or 5 minutes.
- **Daily reminder** (optional) at a time you choose, with a Quick log button. It mentions a
  milestone falling that day, by name only when the goal isn't private and the app isn't locked.
- **Goal reminders** (optional) — a daily time for one goal, set on its page. Skipped on rest
  days and once a slip is logged; shows the cover name for a private goal, and no name with the
  app lock on.
- Undo after deleting a goal; edit a goal's name, note or start date.
- **Palettes** — nine, each with its own ink colours, in light and dark: Paper, Snow (the
  default), Stone, Sage, Ocean, Rose, Lavender, Dusk, and Black (true black, dark always, for OLED
  screens). Pick one in Settings → Palette.
- Light, dark, or follow the system. Optional Google sync. Export / import as JSON.

## Privacy

- Works fully offline. Sync is **off** until you connect an account.
- No analytics, no ads and no server of ours. Network traffic is to Google Drive when sync is
  on, and Google Play's own update and review services in the Play version.
- Sync uses Drive's hidden **app data folder** with the `drive.appdata` scope: the app can't see
  any of your other Drive files, and the folder doesn't show up in Drive. (This is the same kind of
  storage Play Games uses for saved games; Play Games itself is reserved for games.)
- **End-to-end encryption** (optional, recommended): with a passphrase, the ledger is encrypted on
  the phone with AES-256-GCM, using a key derived by PBKDF2-SHA256 (210,000 rounds). Google only ever
  stores ciphertext. The derived key is kept on each device under a hardware-backed Android
  Keystore key; the passphrase itself is never stored. Lose the passphrase and the synced copy can't
  be recovered (your phone's copy is unaffected).
- **Disconnect** revokes the app's access to your Google account and can delete the synced copy.
- **Private titles**: real names and notes are encrypted (AES-256-GCM, PBKDF2 key from your
  PIN) on the phone and in sync; only the cover name is stored in the clear. A 4–8 digit PIN
  keeps them from anyone using or glancing at your phone; against someone with your synced file
  and time to guess, rely on sync encryption too. Forgetting the PIN can't be undone.
- **App lock** keeps the ledger behind your fingerprint, face or screen lock; while it's on, the
  app is also blanked in recent apps.
- **Hide in recent apps** blanks the app in the app switcher and blocks screenshots.
- The daily reminder's notification is generic ("A moment for your ledger."), so nothing about
  your goals appears on the lock screen.
- Android auto-backup is turned off, so nothing is copied off the device unless you turn sync on.

### What protects what (and what doesn't)

| Threat | Protection |
|---|---|
| Someone picks up your unlocked phone | App lock (fingerprint / face / screen lock); private titles behind a PIN; recents preview hidden |
| Someone sees the lock screen or widget | The reminder names a goal only for a milestone, and never a private goal or with the app lock on; widgets show cover names, or only "Locked" with the app lock on |
| Google, or anyone who reads your Drive data | Sync passphrase: AES-256-GCM, PBKDF2-SHA256 (210,000 rounds); only ciphertext is uploaded |
| A synced file is replaced with an unencrypted one | Sync stops and asks before ever uploading unencrypted |
| Guessing the private-titles PIN in the app | 5 free tries, then waits that double from 30 s up to an hour; new PINs need 6+ digits |
| A damaged save | The unreadable copy is kept aside and the last good copy is restored, never silently overwritten |
| A damaged or hostile synced/imported file | Work factors outside 10,000–5,000,000 are refused; imports over 5 MB are refused |

Limits worth knowing:

- **Debug builds are debuggable.** Anyone with your unlocked phone, a USB cable and developer
  tools can read a debug build's stored data. Use a signed release build for real use.
- **A PIN is short.** Someone who has your synced file (or a copy of the app's storage) and time
  can try every PIN offline; the in-app throttle doesn't apply there. With a sync passphrase on,
  the synced file is protected by the passphrase as well.
- **On the phone, the ledger is stored unencrypted** in app-private storage, protected by Android's
  app sandbox and the phone's own encryption, like most apps' data.

### How sync works

All your devices need this version or later: the ledger format changed to store slip dates
(older data is converted automatically).

Every goal carries a last-changed time. On sync the app downloads the copy in Drive, keeps the newer
version of each goal, and uploads the result. Deletions are synced as tombstones so they don't come
back. Sync runs when you open or leave the app, a couple of seconds after any change, and on
**Settings → Sync now**.

## Quotations

All quotations are from Aristotle's *Nicomachean Ethics*, translated by H. Rackham (Loeb Classical
Library, 1926), using the [Perseus Digital Library text](https://github.com/PerseusDL/canonical-greekLit)
(CC BY-SA 4.0). Each is cited by book and chapter plus the standard Bekker page, and is quoted
word for word; "…" marks where a sentence is entered or left part way. They live in
`data/Quotes.kt`, and

```sh
python3 tools/verify_quotes.py
```

checks every one against the source text, chapter and page included. CI runs it on every push.
Several passages come from Book VII, on *akrasia*, which Rackham translates "Unrestraint":
acting against your own better judgement. Aristotle's view is that this, unlike settled vice,
can be cured.

## Third-party material

Text is set in [Inter](https://github.com/google/fonts/tree/main/ofl/inter) (© 2016 The Inter
Project Authors) and icons use [Noto Emoji](https://github.com/google/fonts/tree/main/ofl/notoemoji) (© 2013, 2022
Google) under the SIL Open Font License 1.1, which allows bundling the font in an app; its licence
ships inside the app and is shown in Settings → About. Quotations are from the Perseus Digital
Library's Rackham text (CC BY-SA 4.0). Details in [`third_party/`](third_party/).

## Setting up Google sign-in (one time)

Google only lets an app use Drive once it's registered. This is free and takes about ten minutes:

1. Go to [Google Cloud Console](https://console.cloud.google.com/) and create a project.
2. **APIs & Services → Library**: enable the **Google Drive API**.
3. **APIs & Services → OAuth consent screen** (Google Auth Platform):
   - App name "Stagira", user type **External**.
   - Under **Data access**, add the scope `.../auth/drive.appdata`.
   - Under **Audience**, leave it in **Testing** and add your Google account as a test user.
4. **Credentials → Create credentials → OAuth client ID → Android**:
   - Package name: `cc.toolcrate.stagira`
   - SHA-1: `CF:C6:60:65:8C:C7:E4:35:59:14:89:72:32:38:0D:D0:44:C0:9D:04`
     (the fixed debug key in `app/debug.keystore`, used by every debug build including the CI APK)

No keys or IDs go into the code: Google recognises the app by its package name and signature.

**If "Connect Google account" fails** with "Google doesn't recognise this app yet", one of the
steps above is missing — most often the Android OAuth client (step 4), or your account not being
added as a test user (step 3). Changes in Google Cloud can take a few minutes to apply.

For a Play Store release, sign with your own release key, add its SHA-1 as a second Android
client, and publish the consent screen.

## The family

Stagira is one of four quiet, private Android apps from [ToolCrate](https://toolcrate.cc/other-crates.html),
with the same look and the same promise: free, no ads, no accounts. The others:

- [Lyceum](https://lyceum.toolcrate.cc), a daily reflection journal
- [Telos](https://telos.toolcrate.cc), a task manager and goal tracker
- [Kairos](https://kairos.toolcrate.cc), calm tools for urges and panic

## Publishing

Everything for Google Play (step-by-step guide, store listing, privacy policy, Data safety
answers, icon and feature graphic) is in [`docs/play-store/`](docs/play-store/RELEASE.md).

## Getting the app

**Download a build:** every push runs the *Build APK* GitHub Action. Open the latest run under
the repo's **Actions** tab, download the `stagira-debug` artifact, unzip it and install
`app-debug.apk` (allow installs from unknown sources when asked).

**Build it yourself:** open the project in Android Studio, or run

```sh
./gradlew assembleDebug        # APK in app/build/outputs/apk/debug/
./gradlew testDebugUnitTest    # unit tests: counting, slips, stats, merging, encryption
```

## Project layout

```
app/src/main/java/com/stagirite/ledger/
  data/Goal.kt            start date + slip dates; runs, merge, milestones
  data/Stats.kt           per-goal stats, calendar day states, overview figures
  data/Progress.kt        improvement measures from the gaps between slips
  data/Quotes.kt          the Aristotle passages (checked by tools/verify_quotes.py)
  data/LedgerCodec.kt     the JSON format (storage, sync, export)
  data/GoalStore.kt       the ledger on this device
  data/Settings.kt        theme and privacy preferences
  sync/Envelope.kt        optional passphrase encryption of the synced file
  sync/KeyVault.kt        keeps the sync key under the Android Keystore
  sync/DriveClient.kt     tiny Google Drive app-data-folder client
  sync/SyncManager.kt     sign-in, sync and encryption state
  security/AppLock.kt     fingerprint / screen-lock gate
  reminders/Reminder.kt   optional daily notification
  widget/                 home-screen widgets (Jetpack Glance): Goal, Overview, Goals, Aristotle
  ui/                     Compose screens: goals, goal page, overview, settings, calendar, chart
```

Kotlin, Jetpack Compose, Material 3. Android 8.0 (API 26) and up.
