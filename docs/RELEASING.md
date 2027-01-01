# Releasing

Everything runs in GitHub Actions, so a release needs nothing but a browser.

## One-time setup

Repository → Settings → Secrets and variables → Actions → **New repository secret**: `SIGNING_PASSWORD`, at least
20 random characters. Keep it in a password manager – without it no update can be signed.

The first release creates the signing keys and commits them encrypted with that password as `signing/keys.p12.enc`;
the keys never leave the workflow unencrypted.

## Every release

Raise `versionName` in `app/build.gradle.kts` (for example in the pull request) – when it reaches `main`, the
**Release** workflow publishes it. It can also be started by hand (Actions → Release → Run workflow; without a
version it takes the next patch version) or with a tag like `v1.4.0`. The workflow

1. runs the tests and builds the APK with version code `major·10000 + minor·100 + patch`, signed with the key
   `release`,
2. publishes a GitHub release with `hs-deck-tracker.apk` and notes generated from the merged pull requests,
3. rebuilds the F-Droid repository on the `fdroid` branch, signed with the key `fdroid`; app stores link to the GitHub
   release notes as changelog.

## Channels

| Channel | Address | Updates |
|---|---|---|
| GitHub | `https://github.com/stroexd/hs-deck-tracker-android/releases/latest/download/hs-deck-tracker.apk` | manual |
| F-Droid repository | `https://raw.githubusercontent.com/stroexd/hs-deck-tracker-android/fdroid/repo` (fingerprint on the `fdroid` branch) | F-Droid, Droid-ify, Neo Store |
| Obtainium | reads the GitHub releases | Obtainium |
| Google Play | not published yet | Play Store |

Name, descriptions and icon in the F-Droid repository come from `fastlane/metadata/android/`. CI builds the
repository with a throwaway key on every push, so a broken setup shows up before a release.

## Google Play

The `play` flavor has no accessibility service (tracking by screen sharing only) and no self-update. Every release
builds its signed App Bundle and sends it to internal testing. Actions → **Google Play** → Run workflow does the rest:
upload the current version, promote it to closed testing or production, update the store listing from
`fastlane/metadata/android/`. From a terminal: `gh workflow run play.yml -f action="update store listing"`.

One-time setup, only possible in the browser:

1. Play Console → **Create app**. Run the workflow once and upload the bundle from its artifact `play-bundle` by hand to
   internal testing; Google's API only works for apps that already have one.
2. Google Cloud Console: enable the *Google Play Android Developer API*, create a service account and a JSON key. Invite
   the account's address in the Play Console (Users and permissions) with release and store listing rights for this app.
3. Add the JSON as repository secret `PLAY_SERVICE_ACCOUNT_JSON`.
4. Fill in the declarations (App content): privacy policy (`PRIVACY.md`), data safety, content rating, target audience,
   foreground services (`mediaProjection`: reads the game screen; `specialUse`: overlay on top of the game).

New personal developer accounts also need a closed test with 12 testers for 14 days before production.

The bundle is signed with the `release` key as upload key. Unless that key is also chosen as app signing key before the
first upload, Google signs with its own: switching between the Play and GitHub versions then needs a reinstall.

## Keys

- `release` signs the APK. Android only installs updates signed with the same key: if the key or the password is
  lost, users have to uninstall before they can install a new version.
- `fdroid` signs the repository index; app stores check it against the fingerprint users added.
