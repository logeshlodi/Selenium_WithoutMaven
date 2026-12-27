# Migration notes: the December 2026 renames

The examples were renamed to the naming convention shared by all the learning repositories. Nothing an
example does has changed: the same steps, pages, locators and checks, and CI runs the same examples.

- **Base package.** Every example now has the base package `io.github.logeshlodi.selenium`, and its
  folder follows the package name: `src/waitConceptExamples/ImplicitWait.java` is now
  `src/io/github/logeshlodi/selenium/classic/waits/ImplicitWaitExample.java`. The package and class names
  are the same as the classic programs in `Selenium_Maven`, so the two repositories can be compared file by file.
- **Packages** are short and lowercase, named for their topic (`waits`, `webelements`, `frames`...).
- **Classes** are PascalCase, say what the example shows and end in `Example`. `UST_AutomationQuestion`,
  named after a company, is now `SwitchToNewWindowExample`.
- **Variables** say what they hold (`ele` became `dateCell` or `helloText`, `ck` became `cookie`, the
  lambda parameter `d` became `webDriver`...).
- **Folders and files:** `Extension/` is `extensions/` (`automate-weather-app.crx`, `chrome-dictionary.crx`,
  `http-window-authentication.crx`), `ScreenShots/` is `screenshots/`, and the docs are lowercase
  (`docs/LIVE-SITES.md` is `docs/live-sites.md`).
- **Running an example** takes the full class name, the way `java` itself does:
  `./scripts/run.sh io.github.logeshlodi.selenium.classic.waits.ImplicitWaitExample`. `examples.txt` lists them all.
- **Eclipse / IntelliJ / VS Code:** the source folder is still `src`; refresh the project (Eclipse: F5) so the IDE
  sees the new package folders.

## Old and new names

| Old package and class | Package and class now (`io.github.logeshlodi.selenium.classic`) |
| --- | --- |
| `dragAndDropExamples.droppableExample_clickAndHold` | `actions.ClickAndHoldDropExample` |
| `dragAndDropExamples.draggableExample_dragAndDropBy` | `actions.DragAndDropByOffsetExample` |
| `dragAndDropExamples.droppableExample_dragAndDrop` | `actions.DragAndDropExample` |
| `dragAndDropExamples.selectableExample_keyDown` | `actions.KeyDownMultiSelectExample` |
| `dragAndDropExamples.Example_moveToElement` | `actions.MoveToElementExample` |
| `dragAndDropExamples.RightClick` | `actions.RightClickExample` |
| `dragAndDropExamples.sortableExample` | `actions.SortableListExample` |
| `advanceSeleniumExamples.clipBoardCopyPasteExamples` | `advanced.ClipboardCopyPasteExample` |
| `advanceSeleniumExamples.ChromeExtDictionary` | `advanced.DictionaryExtensionExample` |
| `advanceSeleniumExamples.fileDownloadExamples` | `advanced.FileDownloadExample` |
| `advanceSeleniumExamples.fileUploadExamples` | `advanced.FileUploadRobotExample` |
| `advanceSeleniumExamples.httpWindowAuthenicationExamples` | `advanced.HttpBasicAuthenticationExample` |
| `advanceSeleniumExamples.handleUntrustedSSL_Chrome` | `advanced.UntrustedCertificateChromeExample` |
| `advanceSeleniumExamples.handleUntrustedSSL_Edge` | `advanced.UntrustedCertificateEdgeExample` |
| `advanceSeleniumExamples.handleUntrustedSSL_Firefox` | `advanced.UntrustedCertificateFirefoxExample` |
| `advanceSeleniumExamples.AutomateWeatherApp` | `advanced.WeatherExtensionExample` |
| `advanceSeleniumExamples.zipFileExamples` | `advanced.ZipFileExample` |
| `calendarExamples.handleCalendar_clickDatePicker` | `calendars.DatePickerClickExample` |
| `calendarExamples.handleCalendar_usingList` | `calendars.DatePickerListExample` |
| `calendarExamples.handleCalendar_usingSendKeys` | `calendars.DatePickerSendKeysExample` |
| `calendarExamples.handleCalendar_usingXpath` | `calendars.DatePickerXpathExample` |
| `desiredCapabilitiesExamples.runInExistingBrowserExamples` | `capabilities.AttachToRunningBrowserExample` |
| `desiredCapabilitiesExamples.chromeIncognitoExamples` | `capabilities.ChromeIncognitoExample` |
| `desiredCapabilitiesExamples.edgeIncognitoExamples` | `capabilities.EdgeInPrivateExample` |
| `desiredCapabilitiesExamples.firefoxIncognitoExamples` | `capabilities.FirefoxPrivateExample` |
| `desiredCapabilitiesExamples.operaIncognitoExamples` | `capabilities.OperaPrivateExample` |
| `cookiesExamples.ReadCookieDetails` | `cookies.SaveCookiesExample` |
| `cookiesExamples.useStoredCookie` | `cookies.UseStoredCookiesExample` |
| `seleniumExceptionsExamples.ElementNotVisibleExample` | `exceptions.ElementNotVisibleExample` |
| `seleniumExceptionsExamples.InvalidElementStateExample` | `exceptions.InvalidElementStateExample` |
| `seleniumExceptionsExamples.NoSuchElementExample` | `exceptions.NoSuchElementExample` |
| `seleniumExceptionsExamples.NoSuchFrameExceptionExample` | `exceptions.NoSuchFrameExample` |
| `seleniumExceptionsExamples.NoSuchSessionExceptionExample` | `exceptions.NoSuchSessionExample` |
| `seleniumExceptionsExamples.StaleElementReferenceExample` | `exceptions.StaleElementReferenceExample` |
| `seleniumExceptionsExamples.UnhandledAlertExample` | `exceptions.UnhandledAlertExample` |
| `seleniumExceptionsExamples.UnreachableBrowserExample` | `exceptions.UnreachableBrowserExample` |
| `framesHandlingExamples.handlingIFrames_TestLeaf` | `frames.FramesByIndexExample` |
| `framesHandlingExamples.handlingIFrames_LetCode` | `frames.NestedFramesExample` |
| `InterviewQuestions.activeElementExamples` | `interview.ActiveElementExample` |
| `InterviewQuestions.HighLight` | `interview.HighlightElementExample` |
| `InterviewQuestions.inputWithoutSendKeysExample` | `interview.InputWithoutSendKeysExample` |
| `InterviewQuestions.ItemsPrice` | `interview.ItemsPriceTotalExample` |
| `InterviewQuestions.PrintTitle` | `interview.PrintTitleExample` |
| `InterviewQuestions.SearchResultLinks` | `interview.SearchResultLinksExample` |
| `InterviewQuestions.GetGoogleSuggestions` | `interview.SearchSuggestionsExample` |
| `InterviewQuestions.UST_AutomationQuestion` | `interview.SwitchToNewWindowExample` |
| `InterviewQuestions.TextUnderlinedOrNot` | `interview.TextUnderlinedExample` |
| `InterviewQuestions.differentWays_Maximize` | `interview.WaysToMaximizeExample` |
| `InterviewQuestions.differentWays_GoogleSearch` | `interview.WaysToPressEnterExample` |
| `InterviewQuestions.differentWays_Refresh` | `interview.WaysToRefreshExample` |
| `javascriptExecutorExamples.handleSSLExamples` | `javascript.SafariCertificateWarningExample` |
| `javascriptExecutorExamples.scrollDownExamples` | `javascript.ScrollWithJavaScriptExample` |
| `robotClassExamples.RobotMouseEvent` | `robot.RobotMouseClickExample` |
| `robotClassExamples.scrollDownExamples_usingRobot` | `robot.RobotScrollExample` |
| `takesScreenShotExamples.takesScreenShotwithAlert_usingRobot` | `screenshots.AlertScreenshotRobotExample` |
| `takesScreenShotExamples.cropParticularElement` | `screenshots.CropElementScreenshotExample` |
| `takesScreenShotExamples.takesparticularElementScreenShot` | `screenshots.ElementScreenshotExample` |
| `takesScreenShotExamples.takesEntireScreen_usingAShot` | `screenshots.FullPageAShotExample` |
| `takesScreenShotExamples.takesFullScreenShot` | `screenshots.WindowScreenshotExample` |
| `dynamicTablesExamples.dynamicTable_letCode` | `tables.TableRowCheckboxExample` |
| `dynamicTablesExamples.dynamicTable_TestLeaf` | `tables.WebTableExample` |
| `waitConceptExamples.ExplicitWait_alertIsPresent` | `waits.ExplicitWaitAlertIsPresentExample` |
| `waitConceptExamples.ExplicitWait_invisibilityOf` | `waits.ExplicitWaitInvisibilityOfExample` |
| `waitConceptExamples.ExplicitWait_presenceOfElementLocated` | `waits.ExplicitWaitPresenceOfElementExample` |
| `waitConceptExamples.ExplicitWait_textToBe` | `waits.ExplicitWaitTextToBeExample` |
| `waitConceptExamples.FluentWaitExample` | `waits.FluentWaitExample` |
| `waitConceptExamples.Fluent_Wait_Function` | `waits.FluentWaitFunctionExample` |
| `waitConceptExamples.Fluent_Wait_Predicate` | `waits.FluentWaitPredicateExample` |
| `waitConceptExamples.ImplicitWait` | `waits.ImplicitWaitExample` |
| `seleniumWebElementExamples.alertExamples` | `webelements.AlertExample` |
| `seleniumWebElementExamples.autoCompletionExamples` | `webelements.AutoCompleteExample` |
| `seleniumWebElementExamples.buttonExamples` | `webelements.ButtonExample` |
| `seleniumWebElementExamples.checkBoxExample` | `webelements.CheckBoxExample` |
| `seleniumWebElementExamples.handleDropDown_letCode` | `webelements.CustomDropDownExample` |
| `seleniumWebElementExamples.hyperLinkExamples` | `webelements.HyperlinkExample` |
| `seleniumWebElementExamples.radioButtonExampes` | `webelements.RadioButtonExample` |
| `seleniumWebElementExamples.handleDropDown_TestLeaf` | `webelements.SelectDropDownExample` |
| `seleniumWebElementExamples.editFieldsExamples` | `webelements.TextFieldExample` |
| `seleniumWebElementExamples.tooltipExample_usingActionClass` | `webelements.TooltipHoverExample` |
| `seleniumWebElementExamples.tooltipExample_usingTitleAttribute` | `webelements.TooltipTitleAttributeExample` |
| `windowHandlingExamples.windowHandling_LearnAutomation` | `windows.CloseChildWindowsExample` |
| `windowHandlingExamples.windowHandling_letCode` | `windows.SwitchWindowsByIndexExample` |
| `support.Check`, `support.PracticePages` | `io.github.logeshlodi.selenium.support.Check`, `...support.PracticePages` |
