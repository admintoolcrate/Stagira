# The app

Stagira is a single-activity Android app in Kotlin and Jetpack Compose (Material 3), with
Glance for its widgets. Package on Play: `cc.toolcrate.stagira`; Kotlin namespace
`com.stagirite.ledger` (kept from before the rename). `minSdk` 26, `targetSdk` and `compileSdk` 36.
There is no server: everything lives on the phone, with optional sync to the person's own
Google Drive.

All paths below are under `app/src/main/java/com/stagirite/ledger/`.

## Map

| Package / file | What it holds |
|---|---|
| `LedgerApplication.kt` | Application object: creates the store, settings, sync, beta checker and Play services once, and installs the crash log |
| `MainActivity.kt` | The one activity: theme, app lock, window flags (hide in recents), opening a goal from a widget, shortcut or sibling app, and the cover on opening |
| `data/` | The model and everything computed from it, with no Android UI: `Goal`, `GoalStore`, `Settings`, `LedgerCodec`, stats, progress, weekly and yearly reviews, milestones, quotations, goal icons and templates |
| `ui/` | Every screen and shared component (see [screens.md](screens.md)), the theme (`Theme.kt`, `ToneTokens.kt`) and the cover (`Cover.kt`) |
| `widget/` | The four home-screen widgets and the Goal widget's setup screen |
| `sync/` | Google Drive sync: `SyncManager`, `DriveClient`, `Envelope` (encryption), `KeyVault` |
| `security/` | `AppLock`, `PrivateTitles` (PIN-sealed goal names), `PinBackoff` |
| `reminders/` | `Reminder`: the daily, weekly and per-goal notifications, and `BootReceiver` to set them again |
| `backup/` | `AutoBackup`: a copy of the ledger in a file the person chose |
| `intake/` | What the sibling apps can ask (`docs/intents.md`): record an urge (Kairos), pick or open a goal (Lyceum) |
| `feedback/` | `CrashLog`, bug reports and feature requests (`Report`, `Feedback`) |
| `support/` | `PlayServices`: Play's in-app review card and in-app updates |
| `beta/` | `BetaUpdates`: copies installed from GitHub Releases check for a newer beta |

## The ledger

A `Goal` (`data/Goal.kt`) is a title, a start date (`since`) and a sorted list of slip dates;
everything else is derived. A day counts as kept unless a slip is logged on it. Other fields:
`kind` (Vice: something to stop or cut down; Virtue: something to do), `reason`, `icon` (an emoji
drawn with monochrome Noto Emoji), `target` in days, `schedule` (the weekdays a Virtue is due;
other days are rest days), `archived`, `notes` on slips, `urges` resisted per day, `sealed` (the
encrypted real title and notes of a private goal), and `createdAt`, `updatedAt` and `deleted` for
sync.

- **Runs:** the current run starts at the latest slip, or at `since`. Finished runs (`Streak`)
  are the spans between slips. `daysKept` counts whole days, so the starting day is 0.
- **Milestones** (`Milestones` in `Goal.kt`): close together at first (1, 2, 3, 5, 7 … 100 days),
  spreading out through the first year, then years on their real anniversaries and every 500
  days. Each milestone of a run gets a different passage.
- **Stats, progress, reviews:** `Stats.kt` (runs, share of days kept, day states for calendars,
  upcoming milestones, sorting), `Progress.kt` (the verdict from the gaps between slips: median of
  recent runs against earlier ones, slips in the last 90 days, a trend line), `Weekly.kt` (the
  last seven days against the seven before) and `YearReview.kt` (a calendar year across goals).
  All are pure functions of the goals and a date, and unit-tested in `app/src/test/.../data/`.

### Storage

- The goals: `GoalStore`, as JSON (`LedgerCodec`) in the private SharedPreferences file
  `ledger`. Deleted goals stay as tombstones so deletions sync; `goals` hides them. A save that
  can't be read is kept aside and the last good copy restored.
- Settings: `Settings`, in SharedPreferences `settings` (theme, cover on opening, widget
  transparency, sort order, lock, reminders, personalise switches, per-goal reminder times).
- Sync state: SharedPreferences `sync`; the sync key: `vault`, encrypted by an Android Keystore key.
- Android auto-backup is off, so nothing leaves the phone unless sync or a backup file is set up.
- The JSON format is the same for storage, sync, Export and the automatic backup file.

## Sync

`SyncManager` keeps the ledger in step with one file, `ledger.json`, in the Drive **app data
folder** (scope `drive.appdata`: the app sees nothing else in Drive, and the folder is hidden).
A sync downloads the remote copy, merges goal by goal (`mergeGoals`: the newest `updatedAt` wins,
a deletion wins a tie) and uploads the result if it differs. It runs on opening and leaving the
app, a couple of seconds after a change, and on Sync now.

With a passphrase, the file is an `Envelope`: AES-256-GCM under a PBKDF2-SHA256 key (210,000
rounds). The derived key is kept on the device by `KeyVault`; the passphrase is never stored. A
remote file that has turned unencrypted stops sync until the person decides. Sign-in uses Google
Play services' authorization API; the Play upload key's SHA-1 is registered on the OAuth client.

## Security and privacy

- **App lock** (`AppLock`): fingerprint, face or screen lock; locks on launch and after the chosen
  delay in the background (Immediately, 1 minute, 5 minutes). Trips to the app's own pickers and
  to Google sign-in don't count. While it is on, the app is blanked in recent apps.
- **Private titles** (`PrivateTitles`): a goal shows a cover name while its real name, note and
  slip notes are sealed with AES-256-GCM under a PIN-derived key. Long-press the app's name on the
  goal list to open them; they close when the app is left. Wrong PINs wait longer each time
  (`PinBackoff`).
- **Hide in recent apps** sets `FLAG_SECURE`.
- Widgets show cover names for private goals, and only "Locked" when the person asks for that.
- Notifications never name a private goal, and name none at all with the app lock on.

## Reminders

`Reminder` schedules inexact daily repeating alarms (so no exact-alarm permission is needed): the
daily reminder (with a Quick log action), the weekly review notification, and a reminder per goal
(skipped on rest days and once a slip is logged). `BootReceiver` sets them again after a reboot, an app update or a
change of time zone.

## Widgets

Four Glance widgets, all drawn from `widget/LedgerWidget.kt`'s `palette()` (the theme's page
colour at the opacity left by Appearance → Widget transparency, ink text, the accent for the one
button and a milestone) and `widgetRoot()` (24 dp corners):

| Widget | Receiver | What it shows |
|---|---|---|
| Goal | `GoalWidgetReceiver` | One goal chosen in `WidgetSetup`: the count large, the next milestone; wide, a Resisted +1 button for a Vice; tall, the goal's week |
| Goals | `LedgerWidgetReceiver` | Several goals with progress lines |
| Overview | `OverviewWidgetReceiver` | This week, days kept and what's coming up |
| Aristotle | `QuoteWidgetReceiver` | A passage from the Ethics, a new one each day, sized to fit |

Glance can't load the app's fonts, so counts and passages set in EB Garamond are drawn to a
bitmap and tinted (`SerifText`, `fitPassage`).

## Links from the sibling apps

`intake/` answers three intents (`docs/intents.md`): `RECORD_URGE` from Kairos (the person picks
the goal and confirms), `PICK_GOAL` and `VIEW_GOAL` from Lyceum. All respect the app lock; extras
are checked and nothing is returned without the person's tap.

## Feedback and crashes

- `CrashLog` writes a crash's error and stack trace (no goal data) to a file; the next launch
  offers to send it as a bug report. A crash while opening shows `CrashScreen` with the trace and
  a Try again, instead of crashing again (safe mode, since 3.17).
- Help & feedback opens a pre-filled GitHub issue or an email; optional device details are shown
  before sending.
- Release builds keep line numbers (`-dontobfuscate`), so traces are readable.

## Quotations

71 passages from Aristotle's *Nicomachean Ethics* in Rackham's translation, in `data/Quotes.kt`,
each cited by book, chapter and Bekker page. They appear when you try again after a slip, at
milestones, on an empty page, in the guide and in the Aristotle widget. `tools/verify_quotes.py`
checks every one word for word against the Perseus text, and that it reads as a whole sentence
(a capital first, a full stop last, no leading connective such as "Still" or "For", "…" only in
the middle); CI runs it. The rules are in
`docs/family-look.md` under Quotations.

## Play and GitHub builds

The same code builds for Google Play and for GitHub Releases (beta). Play copies use Play's
review card (once, after a milestone of a week or more) and in-app updates; GitHub copies skip
those and check GitHub's public releases API for a newer beta instead. There are no ad, billing
or analytics libraries.
