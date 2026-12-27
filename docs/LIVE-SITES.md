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
| `InterviewQuestions.GetGoogleSuggestions` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check in CI): Wikipedia's search suggestions |
| `InterviewQuestions.HighLight` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check, `btnK` gone): Wikipedia's search button |
| `InterviewQuestions.SearchResultLinks` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check): Wikipedia's result list |
| `InterviewQuestions.TextUnderlinedOrNot` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google: the Tamil link in Wikipedia's language list |
| `InterviewQuestions.UST_AutomationQuestion` | chrome | <https://the-internet.herokuapp.com/windows> | `theinternet/windows.html` | moved from a retailer's corporate site (changed, not a practice site) |
| `InterviewQuestions.activeElementExamples` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check); box is `name="search"` |
| `InterviewQuestions.differentWays_GoogleSearch` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check); runs all four ways by default |
| `InterviewQuestions.inputWithoutSendKeysExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google (bot check) |
| `advanceSeleniumExamples.clipBoardCopyPasteExamples` | chrome | <https://clipboardjs.com/> | `clipboardjs/index.html` | was manual; now runs on the CI virtual screen; waits for the clipboard |
| `advanceSeleniumExamples.fileDownloadExamples` | chrome | <https://www.selenium.dev/selenium/web/downloads/download.html> | `seleniumdev/download.html` | old page gone: Selenium's own download page |
| `advanceSeleniumExamples.fileUploadExamples` | chrome | <https://the-internet.herokuapp.com/upload> | `theinternet/upload.html` | old page gone; chooses the file, never presses Upload |
| `calendarExamples.handleCalendar_usingSendKeys` | chrome | <https://demo.guru99.com/test/> | `guru99/test.html` | the site it was written for, live; types in the browser's date order |
| `cookiesExamples.ReadCookieDetails` | chrome | <https://www.saucedemo.com/> | `saucedemo/` | local login only before; Sauce Demo keeps its login in a cookie |
| `cookiesExamples.useStoredCookie` | chrome | <https://www.saucedemo.com/> | `saucedemo/` | Sauce Demo's products page opens with the stored cookie |
| `desiredCapabilitiesExamples.runInExistingBrowserExamples` | chrome | <https://www.leafground.com/input.xhtml> | `leafground/input.html` | was manual; starts its own Chrome with a debugging port when no port is given |
| `dragAndDropExamples.Example_moveToElement` | chrome | <https://the-internet.herokuapp.com/hovers> | `theinternet/hovers.html` | store menu gone: hover a picture to show its caption |
| `dynamicTablesExamples.dynamicTable_TestLeaf` | chrome | <https://the-internet.herokuapp.com/tables> | `theinternet/tables.html` | TestLeaf table gone: the-internet's table #table1 |
| `javascriptExecutorExamples.scrollDownExamples` | chrome | <http://www.echoecho.com/htmlforms11.htm> | `echoecho/htmlforms11.html` | the tutorial page it was written for, live |
| `robotClassExamples.RobotMouseEvent` | firefox | <https://www.leafground.com/input.xhtml> | `leafground/input.html` | LeafGround's new input page; clicks where the field really is |
| `robotClassExamples.scrollDownExamples_usingRobot` | chrome | <http://www.echoecho.com/htmlforms11.htm> | `echoecho/htmlforms11.html` | the tutorial page it was written for, live |
| `seleniumExceptionsExamples.ElementNotVisibleExample` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/1> | `theinternet/dynamic_loading/1.html` | local HiddenField.html replaced by a hidden element on a live page |
| `seleniumExceptionsExamples.InvalidElementStateExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` | local HiddenField.html replaced by the form's read-only field |
| `seleniumExceptionsExamples.NoSuchElementExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google |
| `seleniumExceptionsExamples.NoSuchFrameExceptionExample` | chrome | <https://www.leafground.com/frame.xhtml> | `leafground/frame.html` | LeafGround's new frame page |
| `seleniumExceptionsExamples.NoSuchSessionExceptionExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google |
| `seleniumExceptionsExamples.StaleElementReferenceExample` | chrome | <https://www.wikipedia.org/> | `wikipedia/index.html` | moved from Google; waits for the new page first |
| `seleniumExceptionsExamples.UnhandledAlertExample` | chrome | <https://the-internet.herokuapp.com/javascript_alerts> | `theinternet/javascript_alerts.html` | old page gone |
| `seleniumWebElementExamples.alertExamples` | chrome | <https://the-internet.herokuapp.com/javascript_alerts>, <https://the-internet.herokuapp.com/entry_ad> | `theinternet/javascript_alerts.html`, `theinternet/entry_ad.html` | old page gone; multi-line alert opened with JavaScript |
| `seleniumWebElementExamples.autoCompletionExamples` | chrome | <https://jqueryui.com/resources/demos/autocomplete/default.html> | `jqueryui/autocomplete-default.html` | old page gone: jQuery UI's own demo; waits for the list |
| `seleniumWebElementExamples.buttonExamples` | chrome | <https://www.leafground.com/button.xhtml> | `leafground/button.html` | LeafGround's new button page; buttons found from their headings |
| `seleniumWebElementExamples.checkBoxExample` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` | old page gone (LeafGround's new boxes are not real check boxes) |
| `seleniumWebElementExamples.editFieldsExamples` | chrome | <https://www.leafground.com/input.xhtml> | `leafground/input.html` | LeafGround's new input page; fields found from their headings |
| `seleniumWebElementExamples.handleDropDown_TestLeaf` | chrome | <https://www.selenium.dev/selenium/web/web-form.html>, <https://www.selenium.dev/selenium/web/formPage.html> | `seleniumdev/web-form.html`, `seleniumdev/formPage.html` | old page gone (LeafGround's new drop-downs are not `<select>`) |
| `seleniumWebElementExamples.hyperLinkExamples` | chrome | <https://www.leafground.com/link.xhtml> | `leafground/link.html` | LeafGround's new link page |
| `seleniumWebElementExamples.radioButtonExampes` | chrome | <https://www.selenium.dev/selenium/web/web-form.html> | `seleniumdev/web-form.html` | old page gone (LeafGround's new radios are not real radio buttons) |
| `seleniumWebElementExamples.tooltipExample_usingActionClass` | chrome | <https://demoqa.com/tool-tips> | `demoqa/tool-tips.html` | the site it was written for, live; hovers again if an advert moves the field |
| `seleniumWebElementExamples.tooltipExample_usingTitleAttribute` | chrome | <https://jqueryui.com/resources/demos/tooltip/default.html> | `jqueryui/tooltip-default.html` | blog tooltip gone: jQuery UI's own tooltip demo |
| `waitConceptExamples.ExplicitWait_alertIsPresent` | chrome | <https://letcode.in/waits> | `letcode/waits.html` | LetCode's waits page, live |
| `waitConceptExamples.ExplicitWait_invisibilityOf` | chrome | <https://the-internet.herokuapp.com/dynamic_controls> | `theinternet/dynamic_controls.html` | LeafGround page gone |
| `waitConceptExamples.ExplicitWait_presenceOfElementLocated` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/2> | `theinternet/dynamic_loading/2.html` | LeafGround page gone |
| `waitConceptExamples.ExplicitWait_textToBe` | chrome | <https://the-internet.herokuapp.com/dynamic_controls> | `theinternet/dynamic_controls.html` | LeafGround page gone |
| `waitConceptExamples.FluentWaitExample` | chrome | <https://the-internet.herokuapp.com/login> | `theinternet/login.html` | travel site blocks automated browsers: the-internet login (tomsmith, printed on the page) |
| `waitConceptExamples.Fluent_Wait_Function` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/1> | `theinternet/dynamic_loading/1.html` | blog timer gone |
| `waitConceptExamples.Fluent_Wait_Predicate` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/1> | `theinternet/dynamic_loading/1.html` | blog timer gone |
| `waitConceptExamples.ImplicitWait` | chrome | <https://the-internet.herokuapp.com/dynamic_loading/2> | `theinternet/dynamic_loading/2.html` | bus booking site changed |
| `windowHandlingExamples.windowHandling_LearnAutomation` | chrome | <https://the-internet.herokuapp.com/windows> | `theinternet/windows.html` | job site no longer opens pop-ups: two "Click Here" windows |

## Already on a live site (31)

These had no local copy and were already checked by the live run; they are unchanged.

| Example | Browser | Live page |
| --- | --- | --- |
| `InterviewQuestions.ItemsPrice` | chrome | <https://letcode.in/table> |
| `InterviewQuestions.PrintTitle` | chrome | <https://letcode.in/> |
| `InterviewQuestions.differentWays_Maximize` | chrome | <https://www.leafground.com> |
| `InterviewQuestions.differentWays_Refresh` | chrome | <https://www.leafground.com> |
| `advanceSeleniumExamples.handleUntrustedSSL_Chrome` | chrome | <https://expired.badssl.com/> |
| `advanceSeleniumExamples.handleUntrustedSSL_Edge` | edge | <https://self-signed.badssl.com/> |
| `advanceSeleniumExamples.handleUntrustedSSL_Firefox` | firefox | <https://self-signed.badssl.com/> |
| `advanceSeleniumExamples.httpWindowAuthenicationExamples` | chrome | <https://the-internet.herokuapp.com/basic_auth> |
| `calendarExamples.handleCalendar_clickDatePicker` | chrome | <https://jqueryui.com/datepicker/> |
| `calendarExamples.handleCalendar_usingList` | firefox | <https://jqueryui.com/datepicker/> |
| `calendarExamples.handleCalendar_usingXpath` | firefox | <https://jqueryui.com/datepicker/> |
| `desiredCapabilitiesExamples.chromeIncognitoExamples` | chrome | <https://the-internet.herokuapp.com/> |
| `desiredCapabilitiesExamples.edgeIncognitoExamples` | edge | <https://the-internet.herokuapp.com/> |
| `desiredCapabilitiesExamples.firefoxIncognitoExamples` | firefox | <https://the-internet.herokuapp.com/> |
| `dragAndDropExamples.RightClick` | chrome | <https://the-internet.herokuapp.com/context_menu> |
| `dragAndDropExamples.draggableExample_dragAndDropBy` | chrome | <https://jqueryui.com/draggable/> |
| `dragAndDropExamples.droppableExample_clickAndHold` | chrome | <https://jqueryui.com/droppable/> |
| `dragAndDropExamples.droppableExample_dragAndDrop` | chrome | <https://jqueryui.com/droppable/> |
| `dragAndDropExamples.selectableExample_keyDown` | chrome | <https://jqueryui.com/selectable/> |
| `dragAndDropExamples.sortableExample` | chrome | <https://jqueryui.com/sortable/> |
| `dynamicTablesExamples.dynamicTable_letCode` | chrome | <https://letcode.in/table> |
| `framesHandlingExamples.handlingIFrames_LetCode` | chrome | <https://letcode.in/frame> |
| `framesHandlingExamples.handlingIFrames_TestLeaf` | chrome | <https://www.leafground.com/frame.xhtml> |
| `javascriptExecutorExamples.handleSSLExamples` | chrome | <https://self-signed.badssl.com/> |
| `seleniumWebElementExamples.handleDropDown_letCode` | chrome | <https://letcode.in/dropdowns>, <https://semantic-ui.com/modules/dropdown.html> |
| `takesScreenShotExamples.cropParticularElement` | chrome | <https://demoqa.com> |
| `takesScreenShotExamples.takesEntireScreen_usingAShot` | chrome | <https://demoqa.com/alerts> |
| `takesScreenShotExamples.takesFullScreenShot` | chrome | <https://demoqa.com/alerts> |
| `takesScreenShotExamples.takesScreenShotwithAlert_usingRobot` | chrome | <https://demoqa.com/alerts> |
| `takesScreenShotExamples.takesparticularElementScreenShot` | chrome | <https://demoqa.com> |
| `windowHandlingExamples.windowHandling_letCode` | chrome | <https://the-internet.herokuapp.com/windows>, <https://the-internet.herokuapp.com/> |

## Extensions and Opera (December 2026)

These three were `manual` (not run by CI). They run now:

| Example | Was | Now | In CI |
| --- | --- | --- | --- |
| `advanceSeleniumExamples.AutomateWeatherApp` | a third-party `.crx` loaded with `addExtensions()`, which Google Chrome 137+ ignores (it relies on `--load-extension`) | `Extension/weather-panel`, our own Manifest V3 extension, installed with `driver.installWebExtension(path)` over WebDriver BiDi | `live` in `live-sites.yml` (needs no site, but runs in the real Chrome with the live examples) |
| `advanceSeleniumExamples.ChromeExtDictionary` | the same, and the extension was Manifest V2, which Chrome no longer runs | `Extension/word-lookup` (popup and options page, same element ids), installed the same way | `live` in `live-sites.yml`, the same way |
| `desiredCapabilitiesExamples.operaIncognitoExamples` | needed Opera, which CI does not have | ChromeDriver with Opera's binary and Opera's operadriver; opens <https://the-internet.herokuapp.com/> | `live` in `live-sites.yml`, which installs Opera from Opera's apt repository and the matching operadriver (`.github/scripts/install-opera.sh`) |

The two offline examples (`zipFileExamples`, `UnreachableBrowserExample`) and the two extension examples need no site.
