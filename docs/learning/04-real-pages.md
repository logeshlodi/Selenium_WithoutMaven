# Chapter 4: real pages (roadmap steps 14 to 19)

## About this chapter

- **Read time:** 25 minutes
- **Level:** Intermediate
- **You need first:** [Chapter 3](03-interactions.md)
- **By the end you can:** read a web table, fill a date, upload and download files, take screenshots,
  reuse a login with cookies, and open pages with a bad certificate or a login pop-up

## The big picture

```mermaid
flowchart LR
  T[Table on the page<br/>step 14] -->|rows and cells| J[Your Java program]
  D[Date field<br/>step 15] -->|sendKeys or clicks| J
  J -->|"sendKeys(path)"| U[Upload a file<br/>step 16]
  J -->|Chrome preferences| DL[output/downloads<br/>step 16]
  J -->|getScreenshotAs| SS[screenshots/<br/>step 17]
  J -->|getCookies, addCookie| C[output/Cookies.data<br/>step 18]
  J -->|options and HasAuthentication| CERT[Bad certificate, login pop-up<br/>step 19]
```

## Idea: web tables (step 14)

### What it is

A **web table** is an HTML `<table>`: a header row (`th` cells), then body rows (`tr`), each made of
cells (`td`). You find the table, then its rows, then the cells in each row.

### Why we need it

Orders, bookings, reports and admin pages are full of tables. Tests often ask "find the row for this
person, then click edit in that row" or "add up this column".

### Cricket comparison

The batting card on the TV screen. Each row is one batter; each column is runs, balls, fours or
strike rate. To read Rohan Iyer's runs you find that row, then the `R` column, exactly like the worked
example's `battingCell("Rohan Iyer", "R")`.

### In this repository

[`tables/WebTableExample.java`](../../src/io/github/logeshlodi/selenium/classic/tables/WebTableExample.java)
counts the headers, rows and cells, clicks "edit" in one person's row, and turns the "Due" column into numbers:

```java
List<WebElement> allRows = table.findElements(By.cssSelector("tbody tr"));
String due = row.findElements(By.tagName("td")).get(3).getText().replace("$", "");
```

Run it offline: `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.tables.WebTableExample`.
[`tables/PaginatedTableExample.java`](../../src/io/github/logeshlodi/selenium/classic/tables/PaginatedTableExample.java)
reads every page of a table that shows ten rows at a time.

### Common mistake

Reading a cell by a fixed position, such as `tr[3]/td[2]`. When a row is added or sorted, position 3 is
someone else. Find the row by its text (the name), and the column by its heading.

## Idea: dates and calendars (step 15)

### What it is

A date can be typed into a date field with `sendKeys`, or picked by clicking a pop-up calendar: open
it, move to the right month, click the day.

### Why we need it

Flight, hotel and leave forms all ask for dates. The field often looks different in each browser and
each language, so the test has to be careful about what it types.

### Cricket comparison

Booking a ticket for the final. You can type "25 September" in the box, or open the fixtures calendar
and click the day. Both book the same seat; the calendar just takes more clicks.

### In this repository

[`calendars/DatePickerSendKeysExample.java`](../../src/io/github/logeshlodi/selenium/classic/calendars/DatePickerSendKeysExample.java)
asks the browser which order it shows day, month and year in, types the date, then reads the value back:

```java
dateBox.sendKeys(date);
dateBox.sendKeys(Keys.TAB);
String value = dateBox.getDomProperty("value");
Check.checkEquals("2013-09-25T14:45", value, "the typed date and time");
```

[`calendars/DatePickerClickExample.java`](../../src/io/github/logeshlodi/selenium/classic/calendars/DatePickerClickExample.java)
clicks through a pop-up calendar instead.

### Common mistake

Checking the text you see on screen. It changes with the browser's language. The field's `value`
property is always in one fixed form (`2013-09-25T14:45`), so check that.

## Idea: uploading and downloading files (step 16)

### What it is

To **upload**, type the file's full path into the `<input type="file">` with `sendKeys`. To
**download**, tell Chrome where to save files, click the link, then wait until the file is there.

### Why we need it

Many apps take a photo, a CSV or a PDF, and many produce a report to download. A test has to check
both directions without a person clicking through the file dialog.

### Cricket comparison

Uploading is handing your team sheet to the match referee: you give the paper, you do not walk into
the office. Downloading is waiting for the scorecard to come off the printer: you wait until the page
is really there, not a fixed number of seconds.

### In this repository

[`advanced/FileUploadRobotExample.java`](../../src/io/github/logeshlodi/selenium/classic/advanced/FileUploadRobotExample.java)
shows way 1, `fileUpload.sendKeys(file)`, and way 2 with the Robot class (chapter 5).
[`advanced/FileDownloadExample.java`](../../src/io/github/logeshlodi/selenium/classic/advanced/FileDownloadExample.java)
sets Chrome's preferences and waits for each file:

```java
prefs.put("download.default_directory", downloadFolder.getPath());
prefs.put("download.prompt_for_download", false);
wait.until(webDriver -> file.isFile() && file.length() > 0);
```

Run it offline: `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.FileDownloadExample`,
then look in `output/downloads/`.

### Common mistake

Giving `sendKeys` a relative path like `testdata/file.txt`. The browser does not know your program's
folder. Always pass the full (absolute) path.

## Idea: screenshots (step 17)

### What it is

`getScreenshotAs(OutputType.FILE)` saves a picture of the browser window, or of one element.
`FileHandler.copy` (part of Selenium) copies it to a file with a name you choose.

### Why we need it

When a check fails on a CI server, nobody saw the screen. A screenshot shows what the page looked
like at that moment, which is often the quickest way to see why.

### Cricket comparison

The third umpire's freeze frame. One picture at the exact moment settles the argument that words
cannot.

### In this repository

[`screenshots/TimestampedScreenshotExample.java`](../../src/io/github/logeshlodi/selenium/classic/screenshots/TimestampedScreenshotExample.java)
saves the window with the date and time in the name, so a new run does not overwrite an old picture:

```java
File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
FileHandler.copy(screenshotFile, savedFile);
```

Run it offline: `JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.screenshots.TimestampedScreenshotExample`,
then open `screenshots/`. The [`screenshots`](../../src/io/github/logeshlodi/selenium/classic/screenshots)
package also has element, cropped, full-page (AShot) and alert screenshots.

### Common mistake

Taking a screenshot of an element that is not visible yet, such as a picture that is still loading.
It has no size, so the screenshot fails. Wait until it is visible first.

## Idea: cookies and storage (step 18)

### What it is

A **cookie** is a small note a website keeps in the browser, such as "this person is logged in".
Selenium can read every cookie, save them to a file, and add them to a new browser later.

### Why we need it

Logging in through the form before every check is slow. Saving the login cookies once and adding them
to each new browser skips the form.

### Cricket comparison

The accreditation pass at the ground. You show your ID once at the gate, get a pass, and after that
the pass lets you straight in. But a pass for one ground does not open the gate at another.

### In this repository

[`cookies/SaveCookiesExample.java`](../../src/io/github/logeshlodi/selenium/classic/cookies/SaveCookiesExample.java)
logs in to the practice shop and saves every cookie to `output/Cookies.data`.
[`cookies/UseStoredCookiesExample.java`](../../src/io/github/logeshlodi/selenium/classic/cookies/UseStoredCookiesExample.java)
opens the site, adds the saved cookies, and goes straight to the products page:

```java
driver.get(SaveCookiesExample.shop(""));
driver.manage().deleteAllCookies();
driver.manage().addCookie(cookie);
```

Run them offline, in order, with `JAVA_OPTS=-Dpages=local` in front of `./scripts/run.sh` and each class name.
[`advanced/WebStorageExample.java`](../../src/io/github/logeshlodi/selenium/classic/advanced/WebStorageExample.java)
shows local and session storage, the browser's other places to keep notes.

### Common mistake

Adding a cookie before opening any page of its site. The browser refuses a cookie for a site it is
not on (`InvalidCookieDomainException`). Open a page of the site first, then add the cookie.

## Idea: certificates and login pop-ups (step 19)

### What it is

A site with a broken or expired security **certificate** shows a warning page instead of the site.
`setAcceptInsecureCerts(true)` tells the browser to carry on. An **HTTP Basic login** is the
browser's own user name and password box; `HasAuthentication` fills it for you.

### Why we need it

Test servers inside a company often have home-made certificates, and some old test sites use the
browser's login box. Neither can be clicked through with normal locators.

### Cricket comparison

The certificate is the stadium's security check. On a practice day at your own nets, the coach can
wave you through. You would never do that for a real match with a crowd.

### In this repository

[`advanced/UntrustedCertificateChromeExample.java`](../../src/io/github/logeshlodi/selenium/classic/advanced/UntrustedCertificateChromeExample.java):

```java
chromeOptions.setAcceptInsecureCerts(true);
WebDriver driver = new ChromeDriver(chromeOptions);
driver.get("https://expired.badssl.com/");
```

[`advanced/HttpBasicAuthenticationExample.java`](../../src/io/github/logeshlodi/selenium/classic/advanced/HttpBasicAuthenticationExample.java)
shows three ways; way 1 is `((HasAuthentication) driver).register(UsernameAndPassword.of("admin", "admin"))`
with the practice site's public login. Both need the internet:
`./scripts/run.sh io.github.logeshlodi.selenium.classic.advanced.HttpBasicAuthenticationExample 1`.

### Common mistake

Turning on `setAcceptInsecureCerts(true)` everywhere "to be safe". It hides a real problem: a live
site with a broken certificate is a bug your users will see. Use it only for test servers.

## Try it yourself

1. In `WebTableExample`, change `wantedName` from `"Bach"` to `"Conway"`. Build, run with
   `-Dpages=local`, and check the right row's "edit" was clicked.
2. Run `FileDownloadExample` twice. Why does the second run not pass because of the first run's files?
   (Read the first lines of `main`.)
3. Run `TimestampedScreenshotExample`, open the picture in `screenshots/`, and find the time in its name.

## Quiz

1. Why find a table row by its text and not by its position?
   <details><summary>Answer</summary>Rows move when data is added or sorted. The text (a name) stays with the row; the position does not.</details>
2. How do you upload a file without touching the file dialog?
   <details><summary>Answer</summary><code>sendKeys</code> the file's full path to the <code>&lt;input type="file"&gt;</code>.</details>
3. What must you do before `addCookie`?
   <details><summary>Answer</summary>Open a page of the cookie's site, or the browser refuses it.</details>
4. When is `setAcceptInsecureCerts(true)` a bad idea?
   <details><summary>Answer</summary>On a real site: it hides a broken certificate, which is a bug users will see.</details>

## Summary

- Tables: find the row by its text, the column by its heading.
- Dates: check the field's `value`, not the text on screen.
- Uploads with `sendKeys(fullPath)`; downloads with Chrome preferences and a wait for the file.
- Screenshots with a time in the name, so every failure keeps its picture.
- Cookies: open the site first, then add them. Accept bad certificates only on test servers.

## Next

[Chapter 5: beyond the browser](05-beyond-the-browser.md). Interview questions: tables, files,
screenshots and cookies in [interview-prep.md](../interview-prep.md).
