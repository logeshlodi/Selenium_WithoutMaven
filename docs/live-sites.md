# Which site each example opens

Every browser example opens a **public practice site** by default: that is what you will automate at
work. In December 2026, 46 examples still opened only hand-made copies of their pages in
`practice-pages/` (44 marked `local`, and two marked `manual`), so a run only showed that they
worked on those copies. They now open the live sites below, and the live run checks them on real
pages, with real delays, adverts and redesigns.

The local copies are kept, rebuilt to match the **new** live pages (same ids, names and structure),
so the fast pull-request check can still run without the internet:

| You want | Run with |
| --- | --- |
| the live site (default) | `./scripts/run.sh package.ClassName` |
| the local copy | `JAVA_OPTS=-Dpages=local ./scripts/run.sh package.ClassName` |
| every example on its live site, as `live-sites.yml` does | `./scripts/run-examples.sh live` |
| every example on its local copy, as `build.yml` does | `./scripts/run-examples.sh offline local` |

`support/PracticePages.page(localCopy, liveUrl)` makes the choice. Each changed program starts with a
"Dec 2026" note that says what changed and why, and now checks what it teaches (`support/Check`),
so a run that only printed something can no longer pass by accident.

Where the original site still works, the example uses it (LetCode, LeafGround's new pages, demoqa,
Guru99, echoecho, clipboard.js). Where it is gone, changed beyond use or shows a bot check to CI, the
example moved to a well-known practice site that keeps the lesson:
[the-internet](https://the-internet.herokuapp.com/) (Sauce Labs), Selenium's own
[test pages](https://www.selenium.dev/selenium/web/web-form.html), [jQuery UI's demos](https://jqueryui.com/),
[Wikipedia](https://www.wikipedia.org/) instead of Google (Google shows CI browsers a bot check) and
[Sauce Demo](https://www.saucedemo.com/) for the cookie lessons. The choices follow the same programs in
the Selenium_Maven repository's classic package. Uploads choose a file but never send it, and the only
logins are the demo logins the sites print on their own pages.

## Moved to a live site in December 2026 (46)

| Example | Browser | Live page | Local copy (`practice-pages/`) | Why |
| --- | --- | --- | --- | --- |
| `interview.SearchSuggestionsExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check in CI): Wikipedia's search suggestions |
| `interview.HighlightElementExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check, `btnK` gone): Wikipedia's search button |
| `interview.SearchResultLinksExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check): Wikipedia's result list |
| `interview.TextUnderlinedExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google: the Tamil link in Wikipedia's language list |
| `interview.SwitchToNewWindowExample` | chrome | <https://the-internet.herokuapp.com/windows> | `theinternet/windows.html` | moved from a retailer's corporate site (changed, not a practice site) |
| `interview.ActiveElementExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check); box is `name="search"` |
| `interview.WaysToPressEnterExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check); runs all four ways by default |
| `interview.InputWithoutSendKeysExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check) |
| `advanced.ClipboardCopyPasteExample` | chrome | <https://clipboardjs.com/> | `clipboardjs/index.html` | was manual; now runs on the CI virtual screen; waits for the clipboard |
| `advanced.FileDownloadExample` | chrome | <https://www.selenium.dev/selenium/web/downloads/download.html> | `seleniumdev/download.html` | old page gone: Selenium's own download page |
| `advanced.FileUploadRobotExample` | chrome | <https://the-internet.herokuapp.com/upload> | `theinternet/upload.html` | old page gone; chooses the file, never presses Upload |
| `calendars.DatePickerSendKeysExample` | chrome | <https://demo.guru99.com/test/> | `guru99/test.html` | the site it was written for, live; types in the browser's date order |
| `cookies.SaveCookiesExample` | chrome | <https://www.saucedemo.com/> | `saucedemo/` | local login only before; Sauce Demo keeps its login in a cookie |
| `cookies.UseStoredCookiesExample` | chrome | <https://www.saucedemo.com/> | `saucedemo/` | Sauce Demo's products page opens with the stored cookie |
| `capabilities.AttachToRunningBrowserExample` | chrome | <https://www.leafground.com/input.xhtml> | `leafground/input.html` | was manual; starts its own Chrome with a debugging port when no port is given |
| `actions.MoveToElementExample` | chrome | <https://the-internet.herokuapp.com/hovers> | `theinternet/hovers.html` | store menu gone: hover a picture to show its caption |
| `tables.WebTableExample` | chrome | <https://the-internet.herokuapp.com/tables> | `theinternet/tables.html` | TestLeaf table gone: the-internet's table #table1 |
| `javascript.ScrollWithJavaScriptExample` | chrome | <http://www.echoecho.com/htmlforms11.htm> | `echoecho/htmlforms11.html` | the tutorial page it was written for, live |
| `robot.RobotMouseClickExample` | firefox | <https://www.leafground.com/input.xhtml> | `leafground/input.html` | LeafGround's new input page; clicks where the field really is |
| `robot.RobotScrollExample` | chrome | <http://www.echoecho.com/htmlforms11.htm> | `echoecho/htmlforms11.html` | the tutorial page it was written for, live |
| `exceptions.ElementNotVisibleExample` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/1> | `theinternet/dynamic_loading/1.html` | local HiddenField.html replaced by a hidden element on a live page |
| `exceptions.InvalidElementStateExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` | local HiddenField.html replaced by the form's read-only field |
| `exceptions.NoSuchElementExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google |
| `exceptions.NoSuchFrameExample` | chrome | <https://www.leafground.com/frame.xhtml> | `leafground/frame.html` | LeafGround's new frame page |
| `exceptions.NoSuchSessionExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google |
| `exceptions.StaleElementReferenceExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google; waits for the new page first |
| `exceptions.UnhandledAlertExample` | chrome | <https://the-internet.herokuapp.com/javascript_alerts> | `theinternet/javascript_alerts.html` | old page gone |
| `webelements.AlertExample` | chrome | <https://the-internet.herokuapp.com/javascript_alerts>, <https://the-internet.herokuapp.com/entry_ad> | `theinternet/javascript_alerts.html`, `theinternet/entry_ad.html` | old page gone; multi-line alert opened with JavaScript |
| `webelements.AutoCompleteExample` | chrome | <https://jqueryui.com/resources/demos/autocomplete/default.html> | `jqueryui/autocomplete-default.html` | old page gone: jQuery UI's own demo; waits for the list |
| `webelements.ButtonExample` | chrome | <https://www.leafground.com/button.xhtml> | `leafground/button.html` | LeafGround's new button page; buttons found from their headings |
| `webelements.CheckBoxExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` | old page gone (LeafGround's new boxes are not real check boxes) |
| `webelements.TextFieldExample` | chrome | <https://www.leafground.com/input.xhtml> | `leafground/input.html` | LeafGround's new input page; fields found from their headings |
| `webelements.SelectDropDownExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html>, <https://www.selenium.dev/selenium/web/formPage.html> | `seleniumdev/web-form.html`, `seleniumdev/formPage.html` | old page gone (LeafGround's new drop-downs are not `<select>`) |
| `webelements.HyperlinkExample` | chrome | <https://www.leafground.com/link.xhtml> | `leafground/link.html` | LeafGround's new link page |
| `webelements.RadioButtonExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` | old page gone (LeafGround's new radios are not real radio buttons) |
| `webelements.TooltipHoverExample` | chrome | <https://demoqa.com/tool-tips> | `demoqa/tool-tips.html` | the site it was written for, live; hovers again if an advert moves the field |
| `webelements.TooltipTitleAttributeExample` | chrome | <https://jqueryui.com/resources/demos/tooltip/default.html> | `jqueryui/tooltip-default.html` | blog tooltip gone: jQuery UI's own tooltip demo |
| `waits.ExplicitWaitAlertIsPresentExample` | chrome | <https://letcode.in/waits> | `letcode/waits.html` | LetCode's waits page, live |
| `waits.ExplicitWaitInvisibilityOfExample` | chrome | <https://the-internet.herokuapp.com/dynamic_controls> | `theinternet/dynamic_controls.html` | LeafGround page gone |
| `waits.ExplicitWaitPresenceOfElementExample` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/2> | `theinternet/dynamic_loading/2.html` | LeafGround page gone |
| `waits.ExplicitWaitTextToBeExample` | chrome | <https://the-internet.herokuapp.com/dynamic_controls> | `theinternet/dynamic_controls.html` | LeafGround page gone |
| `waits.FluentWaitExample` | chrome | <https://the-internet.herokuapp.com/login> | `theinternet/login.html` | travel site blocks automated browsers: the-internet login (tomsmith, printed on the page) |
| `waits.FluentWaitFunctionExample` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/1> | `theinternet/dynamic_loading/1.html` | blog timer gone |
| `waits.FluentWaitPredicateExample` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/1> | `theinternet/dynamic_loading/1.html` | blog timer gone |
| `waits.ImplicitWaitExample` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/2> | `theinternet/dynamic_loading/2.html` | bus booking site changed |
| `windows.CloseChildWindowsExample` | chrome | <https://the-internet.herokuapp.com/windows> | `theinternet/windows.html` | job site no longer opens pop-ups: two "Click Here" windows |

## Already on a live site (31)

These had no local copy and were already checked by the live run; they are unchanged.

| Example | Browser | Live page |
| --- | --- | --- |
| `interview.ItemsPriceTotalExample` | chrome | <https://letcode.in/table> |
| `interview.PrintTitleExample` | chrome | <https://letcode.in/> |
| `interview.WaysToMaximizeExample` | chrome | <https://www.leafground.com> |
| `interview.WaysToRefreshExample` | chrome | <https://www.leafground.com> |
| `advanced.UntrustedCertificateChromeExample` | chrome | <https://expired.badssl.com/> |
| `advanced.UntrustedCertificateEdgeExample` | edge | <https://self-signed.badssl.com/> |
| `advanced.UntrustedCertificateFirefoxExample` | firefox | <https://self-signed.badssl.com/> |
| `advanced.HttpBasicAuthenticationExample` | chrome | <https://the-internet.herokuapp.com/basic_auth> |
| `calendars.DatePickerClickExample` | chrome | <https://jqueryui.com/datepicker/> |
| `calendars.DatePickerListExample` | firefox | <https://jqueryui.com/datepicker/> |
| `calendars.DatePickerXpathExample` | firefox | <https://jqueryui.com/datepicker/> |
| `capabilities.ChromeIncognitoExample` | chrome | <https://the-internet.herokuapp.com/> |
| `capabilities.EdgeInPrivateExample` | edge | <https://the-internet.herokuapp.com/> |
| `capabilities.FirefoxPrivateExample` | firefox | <https://the-internet.herokuapp.com/> |
| `actions.RightClickExample` | chrome | <https://the-internet.herokuapp.com/context_menu> |
| `actions.DragAndDropByOffsetExample` | chrome | <https://jqueryui.com/draggable/> |
| `actions.ClickAndHoldDropExample` | chrome | <https://jqueryui.com/droppable/> |
| `actions.DragAndDropExample` | chrome | <https://jqueryui.com/droppable/> |
| `actions.KeyDownMultiSelectExample` | chrome | <https://jqueryui.com/selectable/> |
| `actions.SortableListExample` | chrome | <https://jqueryui.com/sortable/> |
| `tables.TableRowCheckboxExample` | chrome | <https://letcode.in/table> |
| `frames.NestedFramesExample` | chrome | <https://letcode.in/frame> |
| `frames.FramesByIndexExample` | chrome | <https://www.leafground.com/frame.xhtml> |
| `javascript.SafariCertificateWarningExample` | chrome (and Safari on macOS) | <https://self-signed.badssl.com/> (Safari: <https://revoked.badssl.com>) |
| `webelements.CustomDropDownExample` | chrome | <https://letcode.in/dropdowns>, <https://semantic-ui.com/modules/dropdown.html> |
| `screenshots.CropElementScreenshotExample` | chrome | <https://demoqa.com> |
| `screenshots.FullPageAShotExample` | chrome | <https://demoqa.com/alerts> |
| `screenshots.WindowScreenshotExample` | chrome | <https://demoqa.com/alerts> |
| `screenshots.AlertScreenshotRobotExample` | chrome | <https://demoqa.com/alerts> |
| `screenshots.ElementScreenshotExample` | chrome | <https://demoqa.com> |
| `windows.SwitchWindowsByIndexExample` | chrome | <https://the-internet.herokuapp.com/windows>, <https://the-internet.herokuapp.com/> |

## Added for every common control (December 2026, 14)

A check of the 84 examples against the controls a tester meets found 14 with no example. Each now has
one, the same program as in learn-selenium-java's classic package (where the tested version is topic 26),
opening a live practice site by default, with a local copy for the pull-request build:

| Example | Browser | Live page | Local copy (`practice-pages/`) | What it shows |
| --- | --- | --- | --- | --- |
| `webelements.TextAreaExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` (got the text area) | several lines, `value` versus `getText()`, empty it two ways |
| `webelements.SliderExample` | chrome | <https://the-internet.herokuapp.com/horizontal_slider> | `theinternet/horizontal_slider.html` | arrow keys, a drag, JavaScript plus the `change` event |
| `webelements.ReactSelectExample` | chrome | <https://demoqa.com/select-menu> | `demoqa/select-menu.html` | a react-select drop-down, single and multiple; remove a chip |
| `shadowdom.ShadowRootExample` | chrome | <https://www.selenium.dev/selenium/web/shadowRootPage.html>, <https://the-internet.herokuapp.com/shadowdom> | `seleniumdev/shadowRootPage.html`, `theinternet/shadowdom.html` | `getShadowRoot()`, a page-level search that finds nothing, a slot's text |
| `tables.PaginatedTableExample` | chrome | <https://datatables.net/examples/core/basic_init/zero_configuration.html> | `datatables/zero_configuration.html` | every page with Next, the total, sort, search, page size |
| `tables.SortableTableExample` | chrome | <https://the-internet.herokuapp.com/tables> | `theinternet/tables.html` (got sorting) | sort A to Z and back; money as numbers |
| `actions.DoubleClickExample` | chrome | <https://www.selenium.dev/selenium/web/mouse_interaction.html> | `seleniumdev/mouse_interaction.html` | double-click, right-click, hover, drag and drop |
| `actions.KeyPressesExample` | chrome | <https://the-internet.herokuapp.com/key_presses> | `theinternet/key_presses.html` | special keys, `Keys.chord`, Shift held |
| `javascript.InfiniteScrollExample` | chrome | <https://the-internet.herokuapp.com/infinite_scroll> | `theinternet/infinite_scroll.html` | scroll to the end and wait for more, JavaScript and the wheel |
| `waits.DisappearingElementsExample` | chrome | <https://the-internet.herokuapp.com/disappearing_elements> | `theinternet/disappearing_elements.html` | `findElements(...).isEmpty()` for an item that comes and goes |
| `advanced.WebStorageExample` | chrome | <https://the-internet.herokuapp.com/login> | `theinternet/login.html` | local and session storage, a reload, a new tab |
| `advanced.BrokenLinksImagesExample` | chrome | <https://the-internet.herokuapp.com/broken_images>, <https://the-internet.herokuapp.com/status_codes> | `theinternet/broken_images.html`, `status_codes.html` | `naturalWidth` 0, link status codes with `HttpClient` |
| `advanced.GeolocationExample` | chrome | <https://the-internet.herokuapp.com/geolocation> | `theinternet/geolocation.html` | a made-up location through `executeCdpCommand` |
| `advanced.NotificationsExample` | chrome | <https://the-internet.herokuapp.com/login> | `theinternet/login.html` | notifications allowed or blocked with a Chrome preference |

The local page server (`support/PracticePages`) now answers `theinternet/status_codes/<code>` with that
status code, like the live page. Already covered before, so no new example: alerts, confirm and prompt,
frames with a form, windows and tabs, drag and drop, hover, right-click, tooltips, a modal window, date
pickers, upload and download, HTTP Basic login, cookies, screenshots and dynamic loading.

## Restored from the old version (December 2026)

| Example | Browser | Live page |
| --- | --- | --- |
| `screenshots.TimestampedScreenshotExample` | chrome | <https://www.lambdatest.com/selenium-playground/> (local copy: `practice-pages/lambdatest/`) |
| `calendars.FlightSearchDatePickerExample` | chrome | none: SpiceJet's old form is gone, so it is "offline" and always opens `practice-pages/spicejet/flight-search.html` |

## The worked example (January 2027)

| Example | Browser | Live page |
| --- | --- | --- |
| `cricket.StrikeRateExample` | none | none: it checks a calculation and reads `testdata/cricket-batters.csv` |
| `cricket.CricketScoreboardExample` | chrome | none: the scoreboard was made for this repository, so it is "offline" and always opens `practice-pages/cricket/scoreboard.html` |

## Extensions and Opera (December 2026)

These three were `manual` (not run by CI). They run now:

| Example | Was | Now | In CI |
| --- | --- | --- | --- |
| `advanced.WeatherExtensionExample` | a third-party `.crx` loaded with `addExtensions()`, which Google Chrome 137+ ignores (it relies on `--load-extension`) | `extensions/weather-panel`, our own Manifest V3 extension, installed with `driver.installWebExtension(path)` over WebDriver BiDi | `live` in `live-sites.yml` (needs no site, but runs in the real Chrome with the live examples) |
| `advanced.DictionaryExtensionExample` | the same, and the extension was Manifest V2, which Chrome no longer runs | `extensions/word-lookup` (popup and options page, same element ids), installed the same way | `live` in `live-sites.yml`, the same way |
| `capabilities.OperaPrivateExample` | needed Opera, which CI does not have | ChromeDriver with Opera's binary and Opera's operadriver; opens <https://the-internet.herokuapp.com/> | `live` in `live-sites.yml`, which installs Opera from Opera's apt repository and the matching operadriver (`.github/scripts/install-opera.sh`) |

The two offline examples (`ZipFileExample`, `UnreachableBrowserExample`) and the two extension examples need no site.
