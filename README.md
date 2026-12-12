# SplashActivity2

## Description
Android application with Splash, Login, Registration, Forgot Password, Reset Password, Dashboard and Profile screens. This version extends the app with a Courses module that uses adapters, a data source, menus, tabs and a navigation drawer.

## Implemented Features
- **Adapter:** Custom RecyclerView adapter (CourseListAdapter) to display the list of courses.
- **Data Source:** Internal data source (CourseRepository) that stores the course list in memory.
- **Options Menu:** Toolbar menu with Add Course, Reset List and Logout.
- **Context Menu:** Long press on a course to Edit its title or Delete it.
- **Popup Menu:** Three-dot button on each course to Toggle Favorite, view Details or Share.
- **Tab Navigation:** Two tabs, All Courses and Favorites, using TabLayout and ViewPager2.
- **Navigation Drawer:** Side drawer to open All Courses, Favorites, Dashboard, My Profile and Logout.

## Navigation Flow
Splash -> Login -> Dashboard -> Courses (Learning tile) -> Profile
Login -> Register
Login -> Forgot Password -> Reset Password -> Login
Courses -> Navigation Drawer -> Dashboard / Profile / Logout

## Tech Used
Android Studio, Java, XML, RecyclerView, ViewPager2, TabLayout, NavigationView, Material Components
