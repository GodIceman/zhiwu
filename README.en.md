<div align="center">
  <img src="public/zhiwu-icon.png" width="96" height="96" alt="Zhiwu icon" />
  <h1>Zhiwu · 知物</h1>
  <p><strong>See the time in your belongings—and the value in your spending.</strong></p>
  <p>A local-first value tracker for personal belongings and subscriptions.</p>
  <p>
    <a href="README.md">简体中文</a> ·
    <a href="README.en.md">English</a>
  </p>
  <p>
    <a href="https://godiceman.github.io/zhiwu/">Open Zhiwu 1.1.34</a> ·
    <a href="https://github.com/GodIceman/zhiwu/releases/latest/download/zhiwu-android.apk">Download for Android (APK)</a> ·
    <a href="https://github.com/GodIceman/zhiwu/releases">Releases</a> ·
    <a href="CHANGELOG.md">Changelog</a>
  </p>
</div>

> No account and no backend. Your belongings, costs, and notes stay on your device and remain exportable.

## Use or install Zhiwu

Open [Zhiwu in your browser](https://godiceman.github.io/zhiwu/) and start with an empty collection or try the sample records.

- **iPhone and iPad** — In Safari, choose **Share → Add to Home Screen**. Turn on **Open as Web App** if the option appears, then tap **Add**.
- **Android** — Download and open the [Android APK](https://github.com/GodIceman/zhiwu/releases/latest/download/zhiwu-android.apk). If prompted, allow app installs from the current source. To add the web app to your home screen, open it in Chrome and choose **⋮ → Add to Home screen**.
- **Desktop** — Use Zhiwu in your browser or install it from the address bar or menu in a browser that supports web app installation.

Use the web app (PWA) in your browser or add it to your home screen. GitHub Releases contains the Android APK, version notes, and source archives.

## Why Zhiwu

Zhiwu gives belongings and subscriptions a shared timeline. See how long you've owned an item, what it has cost per day, and when each subscription renews.

<div align="center">
  <img src="docs/images/overview-items.png" width="31%" alt="Belongings overview" />
  <img src="docs/images/overview-services.png" width="31%" alt="Subscriptions overview" />
  <img src="docs/images/dark-mode.png" width="31%" alt="Zhiwu dark mode" />
</div>

## Highlights

- **Belonging value** — Calculate daily holding cost from price and ownership time.
- **Subscription tracking** — Manage monthly, annual, one-time, and free services together.
- **Time-based insight** — See ownership duration and upcoming renewals at a glance.
- **Item categories** — Organize belongings into electronics, home, wearables, sports, and daily essentials. Common items have their own icons, and you can add custom item types.
- **Local first** — Personal records stay in IndexedDB instead of being uploaded.
- **Portable data** — Back up and restore JSON or export CSV at any time.

<div align="center">
  <img src="docs/images/add-item.png" width="31%" alt="Add a belonging" />
  <img src="docs/images/add-service.png" width="31%" alt="Add a subscription" />
  <img src="docs/images/service-detail.png" width="31%" alt="Subscription details" />
</div>

## Data and privacy

Zhiwu has no account system or remote application backend. Records are stored in the browser or Android WebView database. Export a JSON backup before uninstalling the app, clearing site data, or moving to another device.

Sample records count toward totals and can be cleared in Settings. Monthly and yearly estimates are for reference. Open the app to check upcoming renewal dates.

Read the full [data and privacy note](docs/PRIVACY.md).

## Run locally

Node.js 22 or later is recommended.

```bash
npm ci
npm run dev
```

Run all quality checks:

```bash
npm run check
```

Build the Web/PWA app:

```bash
npm run build
```

Sync the Android project:

```bash
npm run android:sync
```

The native iOS project is available on the [iOS validation branch](https://github.com/GodIceman/zhiwu/tree/verify/ios-1.1.34) for simulator testing.

## Built with

- React, TypeScript, and Vite
- IndexedDB with `idb`
- Vitest, Testing Library, and Playwright
- Vite PWA
- Capacitor Android
- GitHub Actions and GitHub Pages

The product decisions, quality loop, and human–AI workflow are documented in [Building Zhiwu](docs/BUILDING_WITH_AI.md). Most code was implemented by Codex against explicit product specifications and acceptance feedback; product definition, UI, interaction design, acceptance, and test strategy were led by the project initiator.

## Contributing

Issues, ideas, and improvements are welcome. Please read the [contribution guide](CONTRIBUTING.md) and [security policy](SECURITY.md) first.

## License

Zhiwu is open-sourced under the [MIT License](LICENSE).
