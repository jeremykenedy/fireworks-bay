# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `fireworks-bay` |
| Repository | `jeremykenedy/fireworks-bay` |
| Package | `com.jeremykenedy.fireworksbay` |
| Dream | `com.jeremykenedy.fireworksbay/.BayDreamService` |
| Settings | `com.jeremykenedy.fireworksbay/.SettingsActivity` |
| APK | `fireworks-bay.apk` |
| Checksum | `fireworks-bay.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.fireworksbay.settings/schema` |
| Values | `content://com.jeremykenedy.fireworksbay.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/fireworks-bay/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `55a3f7cddf0027118cace714d47bc4f9f8de50db67680a4771ed1d23a317d426`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.fireworksbay.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.fireworksbay.settings/settings --bind key:s:scene --bind value:s:duet
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.fireworksbay/.PreviewActivity`. API 23 is the minimum. The release APK has 29082662 bytes. Its SHA-256 digest is `3a17f8c9be83d0e26c32ca15809ac9b79f9d5877ea945d17cdc45a9ea4b6ec58`.
