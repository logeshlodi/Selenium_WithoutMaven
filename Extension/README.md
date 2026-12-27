# Chrome extensions for the extension lessons

| What | Written by | Used by |
| --- | --- | --- |
| `weather-panel/` | this repository (Manifest V3, a few files) | `advanceSeleniumExamples.AutomateWeatherApp` |
| `word-lookup/` | this repository (Manifest V3, a few files) | `advanceSeleniumExamples.ChromeExtDictionary` |
| `AutomateWeatherApp.crx`, `ChromeExtDictionary.crx` | third parties (from the Chrome Web Store) | nothing any more (kept from the laptop) |
| `httpWindowAuthenication.crx` | a third party | only way 3 of `advanceSeleniumExamples.httpWindowAuthenicationExamples`, which current Chrome no longer loads |

`weather-panel` is a popup with a place, a sample reading and a search box; `word-lookup` is a popup
that defines a word and an options page that picks the language (saved with `chrome.storage`).
Both work offline: the readings and definitions are a few sample entries in their `data.js`,
not a live service.

Why the lessons no longer use the `.crx` files (December 2026): Google Chrome 137 and newer ignore
the `--load-extension` switch that `ChromeOptions.addExtensions(...)` relies on, and Chrome no
longer runs Manifest V2 extensions such as `ChromeExtDictionary.crx`. The examples now install the
unpacked folders with Selenium's `driver.installWebExtension(path)` (WebDriver BiDi), which works on
current Chrome.

Load one by hand: `chrome://extensions`, turn on Developer mode, "Load unpacked", pick the folder,
then click the extension's icon.
