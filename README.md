# College Management

A Java Swing desktop application for courses, student and faculty records, attendance, marks, and messaging. The app uses MySQL.

![Login screen](screenshots/loginscreen.png)

## Run the app

1. Open the project in a Java IDE. Use Java 8 or later and include both JARs from the `jar files` directory on the classpath. Set the working directory to the project root so the app can find `assets`.
2. Start MySQL. For a **new installation**, create a database named `collegedata` and import `collegedata.sql`.
3. For an **existing installation**, close the app and back up the database. Select `collegedata` and run only `update-college-profile.sql` to clear the original sample college details. The update checks each field against the original sample value and leaves other data alone.
4. Check the database settings in `src/collegeapplication/common/DataBaseConnection.java`. The sample configuration expects MySQL on localhost at port 3306.
5. For messaging, start `collegeapplication.chat.Server`. To open the app, run `collegeapplication.login.LoginPageFrame`.

For a fresh local demo, sign in on the Admin tab with `admin` for both fields. Change the password before entering real data. Use **Admin Profile** to set the college name, address, logo, and links.

## Display

The login screen and dashboards start in full screen. Press **F11** to toggle full screen or **Esc** to restore window controls. The app keeps that choice when switching between login and a dashboard. Large forms scroll on smaller displays.

## Changes in this release

Created by Nikhil Rami

This release adds full-screen controls, adjustable layouts, a new library background, and a neutral college profile. The file credits refer to these local changes. The original application is [College Management System in Java by Ajaysinh Rathod](https://github.com/Ajaysinh1290/College-Management-System-In-Java), distributed under the [Apache License 2.0](LICENSE).

- Email [raminikhil1234@gmail.com](mailto:raminikhil1234@gmail.com)
- Instagram [`@__nikhil24__`](https://www.instagram.com/__nikhil24__/)
- GitHub [Nikhilr245](https://github.com/Nikhilr245)