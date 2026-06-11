# FoodAdmin — Restaurant Admin Panel (Assignment 2)

A **frontend-only Android Admin Panel** (Java + XML) for a Food Delivery / Restaurant
application, built to satisfy **Assignment 2 – Admin Side**.

It uses **dummy/static data only** — there is **no backend, API, or database**.

---

## 1. Screens (8 total — requirement was minimum 7)

| # | Screen | File |
|---|--------|------|
| 1 | Admin Login | `LoginActivity` / `activity_login.xml` |
| 2 | Dashboard (cards + counters) | `DashboardFragment` / `fragment_dashboard.xml` |
| 3 | Manage Menu (Add / Edit / Delete) | `MenuFragment` / `fragment_menu.xml` |
| 4 | Manage Users / Customers | `UsersFragment` / `fragment_users.xml` |
| 5 | Orders Management | `OrdersFragment` / `fragment_orders.xml` |
| 6 | Reports / Analytics | `ReportsFragment` / `fragment_reports.xml` |
| 7 | Notifications | `NotificationsFragment` / `fragment_notifications.xml` |
| 8 | Settings / Profile | `SettingsFragment` / `fragment_settings.xml` |

## 2. Features mapped to the requirements

- **Dashboard design** — `CardView` metric tiles, counters, `ImageView` icons, a
  horizontal `ProgressBar` sales target, and a custom bar chart.
- **Navigation** — `Navigation Drawer` (`DrawerLayout` + `NavigationView`) **and**
  a `BottomNavigationView` **and** `TabLayout` tabs on the Orders screen.
- **CRUD UI (design only)** — Add / Edit / Delete menu items via `AlertDialog`,
  with `Toast`, and `Snackbar` (with UNDO) feedback. All in-memory dummy data.
- **UI/UX** — consistent orange restaurant theme, spacing via `dimens.xml`, scrollable
  responsive layouts.
- **Data handling** — `DummyData.java` provides static lists only.

See **`WIDGET_LIST.md`** for the 50+ widget catalogue with 3–5 properties each.

---

## 3. How to get the APK (no Android Studio needed)

You have **two options**. Option A needs nothing installed locally.

### Option A — Build in the cloud with GitHub Actions (recommended)

1. Create a free account at <https://github.com>.
2. Create a new **empty repository** (e.g. `food-admin`).
3. Upload this whole `Android app` folder to the repo. Easiest ways:
   - **Web upload:** on the repo page → *Add file* → *Upload files* → drag the
     contents of this folder → *Commit*. (Make sure `.github/workflows/build.yml`
     is included — enable "show hidden files" when dragging.)
   - **Or via git:**
     ```bash
     cd "Android app"
     git init
     git add .
     git commit -m "FoodAdmin admin panel"
     git branch -M main
     git remote add origin https://github.com/<your-username>/food-admin.git
     git push -u origin main
     ```
4. On GitHub open the **Actions** tab. A workflow called **Build APK** runs
   automatically. Wait ~3–5 minutes for the green check.
5. Open the finished run → scroll to **Artifacts** → download
   **`FoodAdmin-debug-apk`**. Inside is **`app-debug.apk`**.
6. Copy the APK to your Android phone, tap it, allow "Install unknown apps", install.

> The workflow file is already included at `.github/workflows/build.yml`, so you do
> not need to configure anything.

### Option B — Build locally from the command line (no IDE)

Requires **JDK 17** and the **Android command-line SDK tools** installed.

```bash
cd "Android app"
gradle wrapper            # first time only, to create ./gradlew
./gradlew assembleDebug
```

The APK is generated at:

```
app/build/outputs/apk/debug/app-debug.apk
```

---

## 4. Login

It is a frontend demo, so **any email and any password (4+ characters)** logs you in.

---

## 5. Submission checklist (from the assignment)

- [x] Source code (Java + XML) — this project
- [x] Widget/component list with 3–5 properties — `WIDGET_LIST.md`
- [ ] Screenshots of all screens — **take these yourself** after installing the APK
- [ ] Demo video (2–3 min) — **record this yourself** while using the app

(The last two require running the app on your device.)
