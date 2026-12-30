package com.lextezy.tambiolo.ui.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import com.lextezy.tambiolo.data.Language

/**
 * All on-screen text, in English and Tagalog. Read with `S.str` inside composables.
 * Game names (Ultra Lotto, Grand Lotto…) stay as-is in both languages.
 */
abstract class Strings {
    // Tabs
    abstract val tabResults: String
    abstract val tabSimulator: String
    abstract val tabSaved: String

    // Results
    abstract val lottoResults: String
    abstract val refresh: String
    abstract val settings: String
    abstract val back: String
    abstract val offlineSaved: String
    abstract val cantLoad: String
    abstract fun updated(time: String): String
    abstract val loadingResults: String
    abstract val noResultsYet: String
    abstract val jackpot: String
    abstract val resultsDisclaimer: String

    // Simulator
    abstract val simTitle: String
    abstract val justForFun: String
    abstract val ready: String
    abstract fun pickMore(n: Int): String
    abstract val mixing: String
    abstract fun ballOf(n: Int): String
    abstract fun matchedSoFar(n: Int): String
    abstract val allMatched: String
    abstract fun youMatched(n: Int): String
    abstract val draw: String
    abstract val drawAgain: String
    abstract val skipToResult: String
    abstract val run1000: String
    abstract val run1000Help: String
    abstract val run1000InfoTitle: String
    abstract val run1000InfoBody: String
    abstract val ok: String
    abstract val yourNumbers: String
    abstract val quickPick: String
    abstract val clear: String
    abstract val randomNote: String
    abstract fun simulatedDraws(n: String): String
    abstract fun matches(h: Int): String
    abstract fun oddsAll(game: String, odds: String): String
    abstract val simTip: String
    abstract val gotIt: String

    // Saved
    abstract val savedTitle: String
    abstract val newCombo: String
    abstract val editCombo: String
    abstract fun editLabel(name: String): String
    abstract val emptyTitle: String
    abstract val emptyBody: String
    abstract fun noResultsLoaded(code: String): String
    abstract fun latestMatched(code: String, date: String, matched: Int): String
    abstract val simulate: String
    abstract fun deleteLabel(name: String): String
    abstract fun deleteTitle(name: String): String
    abstract val deleteBody: String
    abstract val cancel: String
    abstract val delete: String
    abstract val savedNote: String
    abstract val nameLabel: String
    abstract val pick6: String
    abstract val save: String
    abstract val defaultComboName: String

    // Settings
    abstract val theme: String
    abstract val themeSystem: String
    abstract val themeLight: String
    abstract val themeDark: String
    abstract val language: String
    abstract val ads: String
    abstract val adsRemoved: String
    abstract fun removeAds(price: String?): String
    abstract val purchaseUnavailable: String
    abstract val restorePurchase: String
    abstract val about: String

    // Welcome
    abstract val welcomeTitles: List<String>
    abstract val welcomeBodies: List<String>
    abstract val skip: String
    abstract val next: String
    abstract val getStarted: String

    // Schedule
    abstract fun nextDraw(label: String): String
    abstract val tonight9pm: String
    abstract val tomorrow: String
    /** Short weekday names, Monday first. */
    abstract val dayShort: List<String>
    abstract val drawSchedule: String
    abstract val scheduleNote: String

    // Stats
    abstract val tabStats: String
    abstract val statsTitle: String
    abstract val statsIntro: String
    abstract fun periodLabel(p: com.lextezy.tambiolo.data.StatsPeriod): String
    abstract fun basedOnDraws(n: Int, code: String): String
    abstract val noStatsYet: String
    abstract val mostDrawn: String
    abstract val leastDrawn: String
    abstract val tryInSimulator: String
    abstract fun timesShort(n: Int): String
    abstract val allNumbers: String
    abstract val statsNote: String

    // Tambiolo Plus
    abstract val plusName: String
    abstract val plusPitch: String
    abstract fun getPlus(price: String?): String

    // Rate & share
    abstract val rateApp: String
    abstract val shareApp: String
    abstract fun shareMessage(link: String): String

    // Result alerts
    abstract val alertChannel: String
    abstract val alertTitle: String
    abstract fun alertTitleOne(name: String): String
    abstract fun alertComboMatched(name: String, matched: Int): String
    abstract val alertsCardTitle: String
    abstract val alertsCardBody: String
    abstract val turnOn: String
    abstract val notNow: String
    abstract val alertsSetting: String
    abstract val alertsNote: String
    abstract val alertsGames: String
    abstract val alertsBlocked: String
    abstract val adPrivacy: String

    // Digit games
    abstract val sectionLotto: String
    abstract val sectionDigits: String
    /** "Today, 5 PM" or "Tonight, 9 PM". */
    abstract fun laterToday(time: String, evening: Boolean): String
    abstract val digitScheduleDaily: String
    abstract val prize: String

    // Hot numbers and combo history
    abstract val hotSub: String
    abstract val coldSub: String
    abstract val hotLocked: String
    abstract fun bestPast(matched: Int, date: String): String

    // Jackpot alerts
    abstract val jackpotSetting: String
    abstract val jackpotNote: String
    abstract fun jackpotLast(date: String, amount: String): String
    abstract val jackpotOff: String
    abstract fun jackpotOn(list: String): String
    abstract val jackpotChannel: String
    abstract fun jackpotTitleOne(game: String, amount: String): String
    abstract val jackpotTitleMany: String
    abstract fun jackpotBody(date: String): String

    // Build around my numbers
    abstract val builderTitle: String
    abstract fun buildAround(numbers: String): String
    abstract val builderIntro: String
    abstract val builderFillWith: String
    abstract fun buildStyle(b: com.lextezy.tambiolo.data.BuildStyle): String
    abstract fun buildStyleNote(b: com.lextezy.tambiolo.data.BuildStyle): String
    abstract val builderPickFirst: String
    abstract val builderGo: String
    abstract val builderAgain: String
    abstract fun builderHistory(numbers: String, count: Int, times: Int, draws: Int, code: String): String
    abstract fun builtName(numbers: String): String
    abstract val comboSaved: String
    abstract val savedDone: String
}

object EnStrings : Strings() {
    override val tabResults = "Results"
    override val tabSimulator = "Simulator"
    override val tabSaved = "Saved"

    override val lottoResults = "LOTTO RESULTS"
    override val refresh = "Refresh results"
    override val settings = "Settings"
    override val back = "Back"
    override val offlineSaved = "Offline. Showing saved results."
    override val cantLoad = "Can't load results. Check your connection and tap refresh."
    override fun updated(time: String) = "Updated $time"
    override val loadingResults = "Loading results…"
    override val noResultsYet = "No results yet"
    override val jackpot = "Jackpot "
    override val resultsDisclaimer = "Unofficial results for reference only. Always confirm with PCSO before claiming a prize."

    override val simTitle = "Draw simulator"
    override val justForFun = "Just for fun"
    override val ready = "Ready. Tap Draw."
    override fun pickMore(n: Int) = "Pick $n more number${if (n == 1) "" else "s"} below."
    override val mixing = "Mixing…"
    override fun ballOf(n: Int) = "Ball $n of 6"
    override fun matchedSoFar(n: Int) = "$n matched so far"
    override val allMatched = "All 6 matched! That's a jackpot."
    override fun youMatched(n: Int) = "You matched $n of 6"
    override val draw = "Draw"
    override val drawAgain = "Draw again"
    override val skipToResult = "Skip to result"
    override val run1000 = "Run 1,000 draws"
    override val run1000Help = "What does Run 1,000 draws do?"
    override val run1000InfoTitle = "Run 1,000 draws"
    override val run1000InfoBody = "Instantly runs 1,000 draws with your numbers, without the animation. " +
        "The results appear right below the buttons: how many times you matched 0, 1, 2… up to all 6. " +
        "It's a quick way to see how rare a jackpot really is."
    override val ok = "OK"
    override val yourNumbers = "Your numbers"
    override val quickPick = "Quick pick"
    override val clear = "Clear"
    override val randomNote = "Every draw is random. Picking \"lucky\" or past numbers does not change the odds."
    override fun simulatedDraws(n: String) = "$n simulated draws"
    override fun matches(h: Int) = "$h match${if (h == 1) "" else "es"}"
    override fun oddsAll(game: String, odds: String) = "Odds of matching all 6 in $game: 1 in $odds."
    override val simTip = "Tap 6 numbers below or use Quick pick, then tap Draw."
    override val gotIt = "Got it"

    override val savedTitle = "Saved combos"
    override val newCombo = "New combo"
    override val editCombo = "Edit combo"
    override fun editLabel(name: String) = "Edit $name"
    override val emptyTitle = "No saved combos yet"
    override val emptyBody = "Tap New combo to save numbers you pick often, like birthdays. " +
        "You can then simulate them or check them against the latest draw."
    override fun noResultsLoaded(code: String) = "No $code results loaded yet"
    override fun latestMatched(code: String, date: String, matched: Int) = "Latest $code draw, $date: matched $matched of 6"
    override val simulate = "Simulate"
    override fun deleteLabel(name: String) = "Delete $name"
    override fun deleteTitle(name: String) = "Delete \"$name\"?"
    override val deleteBody = "This removes the saved numbers from this phone."
    override val cancel = "Cancel"
    override val delete = "Delete"
    override val savedNote = "Every draw is random. Saved or \"lucky\" numbers don't change the odds."
    override val nameLabel = "Name, e.g. Family birthdays"
    override val pick6 = "Pick 6 numbers"
    override val save = "Save"
    override val defaultComboName = "My numbers"

    override val theme = "Theme"
    override val themeSystem = "Phone setting"
    override val themeLight = "Light"
    override val themeDark = "Dark"
    override val language = "Language"
    override val ads = "Tambiolo Plus"
    override val adsRemoved = "You have Tambiolo Plus: no ads and full stats. Salamat for supporting Tambiolo!"
    override fun removeAds(price: String?) = if (price != null) "Get Plus: no ads + full stats · $price" else "Get Plus: no ads + full stats"
    override val purchaseUnavailable = "Purchase isn't available right now. Try again later."
    override val restorePurchase = "Restore purchase"
    override val about = "Tambiolo is an unofficial app and is not affiliated with PCSO. Results are for reference only; " +
        "always confirm with PCSO before claiming a prize. The simulator is for fun and involves no betting or real money."

    override val welcomeTitles = listOf(
        "Lotto results",
        "Spin the tambiolo",
        "Save your numbers",
        "Just for fun",
    )
    override val welcomeBodies = listOf(
        "The latest 6/42 to 6/58 draws in one place, even when you're offline.",
        "Pick 6 numbers and watch the drum mix and draw the balls one by one.",
        "Keep your regular combos, like birthdays, and see how they did in the latest draw.",
        "No betting and no real money here. Tambiolo is unofficial and not affiliated with PCSO. For ages 18 and up.",
    )
    override val skip = "Skip"
    override val next = "Next"
    override val getStarted = "Get started"

    override fun nextDraw(label: String) = "Next draw: $label"
    override val tonight9pm = "Tonight, 9 PM"
    override val tomorrow = "Tomorrow"
    override val dayShort = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    override val drawSchedule = "Draw schedule"
    override val scheduleNote = "All draws are at 9 PM. Results usually show up in the app later that night or by the next morning."

    override val tabStats = "Stats"
    override val statsTitle = "Number stats"
    override val statsIntro = "See which numbers came up most often in past draws."
    override fun periodLabel(p: com.lextezy.tambiolo.data.StatsPeriod) = when (p) {
        com.lextezy.tambiolo.data.StatsPeriod.WEEK -> "Week"
        com.lextezy.tambiolo.data.StatsPeriod.MONTH -> "Month"
        com.lextezy.tambiolo.data.StatsPeriod.YEAR -> "Year"
        com.lextezy.tambiolo.data.StatsPeriod.ALL -> "All"
    }
    override fun basedOnDraws(n: Int, code: String) = "Based on $n $code draw${if (n == 1) "" else "s"}"
    override val noStatsYet = "No draws in this period yet."
    override val mostDrawn = "Hot numbers"
    override val leastDrawn = "Cold numbers"
    override val tryInSimulator = "Use these numbers in the simulator"
    override fun timesShort(n: Int) = "$n×"
    override val allNumbers = "All numbers"
    override val statsNote = "These show past draws only. Every draw is random, so a number that came up often is no more likely to come up next time."

    override val plusName = "Tambiolo Plus"
    override val plusPitch = "See all 6 hot numbers, cold numbers, Week, Year and All-time stats and the full chart of every number. Removes all ads too. One-time purchase."
    override fun getPlus(price: String?) = if (price != null) "Get Plus · $price" else "Get Plus"

    override val rateApp = "Rate Tambiolo"
    override val shareApp = "Share with friends"
    override fun shareMessage(link: String) = "Check out Lotto Tambiolo: PH lotto results plus a fun draw simulator. Just for fun, no betting. $link"

    override val alertChannel = "Draw results"
    override val alertTitle = "Lotto results are out"
    override fun alertTitleOne(name: String) = "$name results are out"
    override fun alertComboMatched(name: String, matched: Int) = "Your \"$name\" matched $matched of 6"
    override val alertsCardTitle = "Get an alert when results are out"
    override val alertsCardBody = "One notification after each draw, with the winning numbers."
    override val turnOn = "Turn on"
    override val notNow = "Not now"
    override val alertsSetting = "Result alerts"
    override val alertsNote = "Results usually arrive late at night or by morning. Alerts stay silent from 10 PM to 7 AM."
    override val alertsGames = "Alert me for"
    override val alertsBlocked = "Notifications are blocked for Tambiolo. Allow them in your phone's settings."
    override val adPrivacy = "Ad privacy choices"

    override val sectionLotto = "Lotto"
    override val sectionDigits = "Swertres & more"
    override fun laterToday(time: String, evening: Boolean) = if (evening) "Tonight, $time" else "Today, $time"
    override val digitScheduleDaily = "Daily at 2 PM, 5 PM and 9 PM"
    override val prize = "Prize "

    override val hotSub = "Drawn most often in this period"
    override val coldSub = "Drawn least often in this period"
    override val hotLocked = "3 of 6 shown. Get Plus to see all 6."
    override fun bestPast(matched: Int, date: String) = "Best past result: matched $matched of 6 on $date"

    override val jackpotSetting = "Jackpot alerts"
    override val jackpotNote = "Get one alert when a game's jackpot reaches your amount. Set each game separately."
    override fun jackpotLast(date: String, amount: String) = "Last draw, $date: $amount"
    override val jackpotOff = "Off"
    override fun jackpotOn(list: String) = "Alerts on: $list"
    override val jackpotChannel = "Jackpot alerts"
    override fun jackpotTitleOne(game: String, amount: String) = "$game jackpot reached $amount"
    override val jackpotTitleMany = "Jackpots reached your amount"
    override fun jackpotBody(date: String) = "That was the jackpot on $date. If nobody won it, the next one is bigger."

    override val builderTitle = "Build around my numbers"
    override fun buildAround(numbers: String) = "Build around $numbers"
    override val builderIntro = "Pick 1 to 5 numbers you want to keep. Tambiolo fills in the rest."
    override val builderFillWith = "Fill the rest with"
    override fun buildStyle(b: com.lextezy.tambiolo.data.BuildStyle) = when (b) {
        com.lextezy.tambiolo.data.BuildStyle.RANDOM -> "Random"
        com.lextezy.tambiolo.data.BuildStyle.TOGETHER -> "Often together"
        com.lextezy.tambiolo.data.BuildStyle.HOT -> "Hot numbers"
        com.lextezy.tambiolo.data.BuildStyle.COLD -> "Cold numbers"
    }
    override fun buildStyleNote(b: com.lextezy.tambiolo.data.BuildStyle) = when (b) {
        com.lextezy.tambiolo.data.BuildStyle.RANDOM -> "Any numbers, picked at random."
        com.lextezy.tambiolo.data.BuildStyle.TOGETHER -> "Numbers that came out most in the same draws as yours."
        com.lextezy.tambiolo.data.BuildStyle.HOT -> "Numbers drawn most often in the past year."
        com.lextezy.tambiolo.data.BuildStyle.COLD -> "Numbers drawn least often in the past year."
    }
    override val builderPickFirst = "Pick at least 1 number"
    override val builderGo = "Build combos"
    override val builderAgain = "Build again"
    override fun builderHistory(numbers: String, count: Int, times: Int, draws: Int, code: String) =
        "$numbers came out ${if (count > 1) "together " else ""}$times time${if (times == 1) "" else "s"} in $draws past $code draws."
    override fun builtName(numbers: String) = "Around $numbers"
    override val comboSaved = "Saved to your combos"
    override val savedDone = "Saved"
}

object TlStrings : Strings() {
    override val tabResults = "Resulta"
    override val tabSimulator = "Simulator"
    override val tabSaved = "Naka-save"

    override val lottoResults = "RESULTA NG LOTTO"
    override val refresh = "I-refresh ang resulta"
    override val settings = "Settings"
    override val back = "Bumalik"
    override val offlineSaved = "Offline. Ipinapakita ang huling naka-save na resulta."
    override val cantLoad = "Hindi ma-load ang resulta. Tingnan ang internet mo at i-tap ang refresh."
    override fun updated(time: String) = "Na-update $time"
    override val loadingResults = "Nilo-load ang resulta…"
    override val noResultsYet = "Wala pang resulta"
    override val jackpot = "Jackpot "
    override val resultsDisclaimer = "Hindi opisyal na resulta, pang-reference lang. Laging kumpirmahin sa PCSO bago mag-claim ng premyo."

    override val simTitle = "Draw simulator"
    override val justForFun = "Laro lang"
    override val ready = "Handa na. I-tap ang Draw."
    override fun pickMore(n: Int) = "Pumili pa ng $n numero sa ibaba."
    override val mixing = "Hinahalo…"
    override fun ballOf(n: Int) = "Bola $n sa 6"
    override fun matchedSoFar(n: Int) = "$n na ang tumama"
    override val allMatched = "Tumama lahat ng 6! Jackpot 'yan."
    override fun youMatched(n: Int) = "Tumama ka ng $n sa 6"
    override val draw = "Draw"
    override val drawAgain = "Draw ulit"
    override val skipToResult = "Laktawan"
    override val run1000 = "1,000 draws"
    override val run1000Help = "Ano ang ginagawa ng 1,000 draws?"
    override val run1000InfoTitle = "1,000 draws"
    override val run1000InfoBody = "Agad itong gagawa ng 1,000 draw gamit ang mga numero mo, nang walang animation. " +
        "Lalabas ang resulta sa ilalim ng mga button: ilang beses kang tumama ng 0, 1, 2… hanggang 6. " +
        "Mabilis na paraan para makita kung gaano kabihira ang jackpot."
    override val ok = "Sige"
    override val yourNumbers = "Mga numero mo"
    override val quickPick = "Quick pick"
    override val clear = "Burahin"
    override val randomNote = "Random ang bawat draw. Hindi nagbabago ang tsansa kahit \"swerte\" o lumang numero ang piliin mo."
    override fun simulatedDraws(n: String) = "$n na simulated draw"
    override fun matches(h: Int) = "$h tama"
    override fun oddsAll(game: String, odds: String) = "Tsansang tumama lahat ng 6 sa $game: 1 sa $odds."
    override val simTip = "Pumili ng 6 na numero sa ibaba o i-tap ang Quick pick, tapos i-tap ang Draw."
    override val gotIt = "Sige"

    override val savedTitle = "Naka-save na combo"
    override val newCombo = "Bagong combo"
    override val editCombo = "I-edit ang combo"
    override fun editLabel(name: String) = "I-edit ang $name"
    override val emptyTitle = "Wala ka pang naka-save na combo"
    override val emptyBody = "I-tap ang Bagong combo para i-save ang mga numerong madalas mong piliin, gaya ng birthdays. " +
        "Puwede mo silang i-simulate o itapat sa pinakabagong draw."
    override fun noResultsLoaded(code: String) = "Wala pang na-load na resulta ng $code"
    override fun latestMatched(code: String, date: String, matched: Int) = "Huling $code draw, $date: $matched sa 6 ang tumama"
    override val simulate = "I-simulate"
    override fun deleteLabel(name: String) = "Burahin ang $name"
    override fun deleteTitle(name: String) = "Burahin ang \"$name\"?"
    override val deleteBody = "Mabubura ang mga numerong ito sa phone na ito."
    override val cancel = "Kanselahin"
    override val delete = "Burahin"
    override val savedNote = "Random ang bawat draw. Hindi nagbabago ang tsansa kahit naka-save o \"swerte\" ang numero."
    override val nameLabel = "Pangalan, hal. Birthdays ng pamilya"
    override val pick6 = "Pumili ng 6 na numero"
    override val save = "I-save"
    override val defaultComboName = "Mga numero ko"

    override val theme = "Itsura"
    override val themeSystem = "Sundin ang phone"
    override val themeLight = "Light"
    override val themeDark = "Dark"
    override val language = "Wika"
    override val ads = "Tambiolo Plus"
    override val adsRemoved = "May Tambiolo Plus ka na: walang ads at buong stats. Salamat sa pagsuporta sa Tambiolo!"
    override fun removeAds(price: String?) = if (price != null) "Kunin ang Plus: walang ads + buong stats · $price" else "Kunin ang Plus: walang ads + buong stats"
    override val purchaseUnavailable = "Hindi pa puwedeng bumili ngayon. Subukan ulit mamaya."
    override val restorePurchase = "Ibalik ang nabili"
    override val about = "Hindi opisyal na app ang Tambiolo at hindi konektado sa PCSO. Pang-reference lang ang resulta; " +
        "laging kumpirmahin sa PCSO bago mag-claim ng premyo. Laro lang ang simulator, walang taya at walang totoong pera."

    override val welcomeTitles = listOf(
        "Resulta ng lotto",
        "Paikutin ang tambiolo",
        "I-save ang mga numero mo",
        "Laro lang ito",
    )
    override val welcomeBodies = listOf(
        "Ang pinakabagong draw ng 6/42 hanggang 6/58 sa iisang lugar, kahit offline.",
        "Pumili ng 6 na numero at panoorin ang paghalo at pagbunot ng mga bola isa-isa.",
        "Itabi ang mga paborito mong combo, gaya ng birthdays, at tingnan kung tumama sila sa huling draw.",
        "Walang taya at walang totoong pera dito. Hindi opisyal ang Tambiolo at hindi konektado sa PCSO. Para sa 18 pataas.",
    )
    override val skip = "Laktawan"
    override val next = "Susunod"
    override val getStarted = "Simulan"

    override fun nextDraw(label: String) = "Susunod na draw: $label"
    override val tonight9pm = "Mamayang 9 PM"
    override val tomorrow = "Bukas"
    override val dayShort = listOf("Lun", "Mar", "Miy", "Huw", "Biy", "Sab", "Lin")
    override val drawSchedule = "Iskedyul ng draw"
    override val scheduleNote = "Lahat ng draw ay 9 PM. Karaniwang lumalabas ang resulta sa app mamayang gabi o kinabukasan ng umaga."

    override val tabStats = "Stats"
    override val statsTitle = "Stats ng numero"
    override val statsIntro = "Tingnan kung aling mga numero ang pinakamadalas lumabas sa mga nakaraang draw."
    override fun periodLabel(p: com.lextezy.tambiolo.data.StatsPeriod) = when (p) {
        com.lextezy.tambiolo.data.StatsPeriod.WEEK -> "Linggo"
        com.lextezy.tambiolo.data.StatsPeriod.MONTH -> "Buwan"
        com.lextezy.tambiolo.data.StatsPeriod.YEAR -> "Taon"
        com.lextezy.tambiolo.data.StatsPeriod.ALL -> "Lahat"
    }
    override fun basedOnDraws(n: Int, code: String) = "Batay sa $n na $code draw"
    override val noStatsYet = "Wala pang draw sa panahong ito."
    override val mostDrawn = "Hot numbers"
    override val leastDrawn = "Cold numbers"
    override val tryInSimulator = "Gamitin ang mga numerong ito sa simulator"
    override fun timesShort(n: Int) = "$n×"
    override val allNumbers = "Lahat ng numero"
    override val statsNote = "Mga nakaraang draw lang ang ipinapakita nito. Random ang bawat draw, kaya hindi mas malamang lumabas ulit ang numerong madalas lumabas."

    override val plusName = "Tambiolo Plus"
    override val plusPitch = "Makita ang lahat ng 6 na hot numbers, cold numbers, stats para sa Linggo, Taon at Lahat, at ang buong chart ng bawat numero. Tanggal din ang lahat ng ads. Isang bayad lang."
    override fun getPlus(price: String?) = if (price != null) "Kunin ang Plus · $price" else "Kunin ang Plus"

    override val rateApp = "I-rate ang Tambiolo"
    override val shareApp = "Ibahagi sa kaibigan"
    override fun shareMessage(link: String) = "Subukan ang Lotto Tambiolo: resulta ng PH lotto at masayang draw simulator. Laro lang, walang taya. $link"

    override val alertChannel = "Resulta ng draw"
    override val alertTitle = "Lumabas na ang resulta ng lotto"
    override fun alertTitleOne(name: String) = "Lumabas na ang resulta ng $name"
    override fun alertComboMatched(name: String, matched: Int) = "Tumama ng $matched sa 6 ang \"$name\" mo"
    override val alertsCardTitle = "Magpa-alert kapag lumabas na ang resulta"
    override val alertsCardBody = "Isang notification pagkatapos ng bawat draw, kasama ang mga nanalong numero."
    override val turnOn = "I-on"
    override val notNow = "Hindi muna"
    override val alertsSetting = "Alert sa resulta"
    override val alertsNote = "Karaniwang dumarating ang resulta sa gabi o kinaumagahan. Tahimik ang alert mula 10 PM hanggang 7 AM."
    override val alertsGames = "I-alert ako para sa"
    override val alertsBlocked = "Naka-block ang notifications ng Tambiolo. Payagan ito sa settings ng phone mo."
    override val adPrivacy = "Mga pagpipilian sa ad privacy"

    override val sectionLotto = "Lotto"
    override val sectionDigits = "Swertres atbp."
    override fun laterToday(time: String, evening: Boolean) = "Mamayang $time"
    override val digitScheduleDaily = "Araw-araw, 2 PM, 5 PM at 9 PM"
    override val prize = "Premyo "

    override val hotSub = "Pinakamadalas lumabas sa panahong ito"
    override val coldSub = "Pinakabihirang lumabas sa panahong ito"
    override val hotLocked = "3 sa 6 ang ipinapakita. Kunin ang Plus para makita lahat ng 6."
    override fun bestPast(matched: Int, date: String) = "Pinakamagandang resulta noon: $matched sa 6 ang tumama noong $date"

    override val jackpotSetting = "Alert sa jackpot"
    override val jackpotNote = "Isang alert kapag umabot na sa halagang pinili mo ang jackpot. Hiwalay ang setting ng bawat laro."
    override fun jackpotLast(date: String, amount: String) = "Huling draw, $date: $amount"
    override val jackpotOff = "Off"
    override fun jackpotOn(list: String) = "Naka-on: $list"
    override val jackpotChannel = "Alert sa jackpot"
    override fun jackpotTitleOne(game: String, amount: String) = "Umabot na sa $amount ang jackpot ng $game"
    override val jackpotTitleMany = "Umabot na ang mga jackpot sa halaga mo"
    override fun jackpotBody(date: String) = "Ito ang jackpot noong $date. Kung walang nanalo, mas malaki pa ang susunod."

    override val builderTitle = "Buuin mula sa numero ko"
    override fun buildAround(numbers: String) = "Buuin mula sa $numbers"
    override val builderIntro = "Pumili ng 1 hanggang 5 numerong gusto mong nandoon. Pupunuan ng Tambiolo ang kulang."
    override val builderFillWith = "Punuan ng"
    override fun buildStyle(b: com.lextezy.tambiolo.data.BuildStyle) = when (b) {
        com.lextezy.tambiolo.data.BuildStyle.RANDOM -> "Random"
        com.lextezy.tambiolo.data.BuildStyle.TOGETHER -> "Madalas magkasama"
        com.lextezy.tambiolo.data.BuildStyle.HOT -> "Hot numbers"
        com.lextezy.tambiolo.data.BuildStyle.COLD -> "Cold numbers"
    }
    override fun buildStyleNote(b: com.lextezy.tambiolo.data.BuildStyle) = when (b) {
        com.lextezy.tambiolo.data.BuildStyle.RANDOM -> "Kahit anong numero, random ang pili."
        com.lextezy.tambiolo.data.BuildStyle.TOGETHER -> "Mga numerong pinakamadalas lumabas kasabay ng sa iyo."
        com.lextezy.tambiolo.data.BuildStyle.HOT -> "Mga numerong pinakamadalas lumabas nitong nakaraang taon."
        com.lextezy.tambiolo.data.BuildStyle.COLD -> "Mga numerong pinakabihirang lumabas nitong nakaraang taon."
    }
    override val builderPickFirst = "Pumili ng kahit 1 numero"
    override val builderGo = "Buuin ang combo"
    override val builderAgain = "Buuin ulit"
    override fun builderHistory(numbers: String, count: Int, times: Int, draws: Int, code: String) =
        "$times beses lumabas ${if (count > 1) "nang magkasama " else ""}ang $numbers sa $draws na nakaraang $code draw."
    override fun builtName(numbers: String) = "Mula sa $numbers"
    override val comboSaved = "Na-save sa mga combo mo"
    override val savedDone = "Naka-save"
}

fun stringsFor(lang: Language): Strings = if (lang == Language.TL) TlStrings else EnStrings

val LocalStrings = staticCompositionLocalOf<Strings> { EnStrings }

object S {
    val str: Strings
        @Composable get() = LocalStrings.current
}
