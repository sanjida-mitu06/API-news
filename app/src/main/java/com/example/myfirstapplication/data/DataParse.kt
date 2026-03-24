package com.example.myfirstapplication.data

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.navigation.NavType
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonIgnoreUnknownKeys



val jsonResponse = """
    {
    "status": "ok",
    "totalResults": 18,
    "articles": [
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "John Gruber",
    "title": "Study Concludes That Americans Are the Ones Paying for Tariffs",
    "description": null,
    "url": "https://www.wsj.com/economy/trade/americans-are-the-ones-paying-for-tariffs-study-finds-e254ed2e?st=pw4q2j",
    "urlToImage": null,
    "publishedAt": "2026-01-19T15:54:28Z",
    "content": "Tom Fairless, reporting for The Wall Street Journal (main link is a gift link; here’s a News+ link too):\n\n\n The German research echoes recent reports by the Budget Lab at\nYale and economists at Harva… [+983 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Jiahui Huang and Fabiana Negrin Ochoa",
    "title": "Micron to Buy Taiwan Plant for $1.8 Billion",
    "description": "The Boise, Idaho-based company plans to acquire the Taiwanese chip-making site to meet surging demand for memory-storage products.",
    "url": "https://www.wsj.com/business/deals/micron-to-buy-taiwan-plant-for-1-8-billion-5eef73e5",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/DyvrK1XPG49YaeDRCU7d9w--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/e7a88b57d89bf1ca08c7c3a434b7e209",
    "publishedAt": "2026-01-19T06:58:00Z",
    "content": "The U.S. company has signed a letter of intent to acquire an advanced semiconductor manufacturing fabrication site from Powerchip Semiconductor Manufacturing Corp. - Maxim Shemetov/Reuters\r\nMicron Te… [+2477 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Ed Ballard",
    "title": "S&P 500 Slips After Bank Earnings",
    "description": "Stocks were lower after more bank earnings rolled in.",
    "url": "https://www.wsj.com/finance/u-s-futures-fall-precious-metals-gain-on-iranian-unrest-d8a82a84",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/k_.bTluLmkjR9LdKPnS7Ww--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/ebecb05c0372be6ad53b57af1fee34fe",
    "publishedAt": "2026-01-14T14:58:00Z",
    "content": "- Brendan Mcdermid/Reuters\r\nStocks slipped early Wednesday, after more bank earnings rolled in.\r\nBank of America posted a 12% rise in quarterly profit, boosted by consumer spending. But its stock dro… [+1065 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Alexander Saeedy",
    "title": "Jamie Dimon Warns Political Interference With Fed Would Push Up Rates",
    "description": "The JPMorgan chief reiterated his support of the Fed after the DOJ investigation.",
    "url": "https://www.wsj.com/economy/central-banking/jamie-dimon-warns-political-interference-with-fed-would-push-up-rates-60ccfed6",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/S8x3ZTzglXbAX_r4Yb.AlA--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/9acb4640e7021b8327ed5c139a38ebb8",
    "publishedAt": "2026-01-13T13:44:00Z",
    "content": "JPMorgan Chase CEO Jamie Dimon has been defending the Fed and its leader from attempts at political interference for months. - Eva Marie Uzcategui/Bloomberg News\r\nJamie Dimon on Tuesday defended the … [+3454 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Caitlin McCabe",
    "title": "Dow Futures Inch Down Ahead of Inflation Data, Bank Earnings",
    "description": "U.S. stock futures inched lower amid bank earnings and ahead of inflation data.",
    "url": "https://www.wsj.com/finance/global-markets-mixed-as-investors-await-u-s-inflation-print-a1c75430",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/qawLBzqKtEEqIa_vyJqGIw--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/da5e3515e33726a05e98827479ff427b",
    "publishedAt": "2026-01-13T11:56:00Z",
    "content": "- brendan mcdermid/Reuters\r\nInvestors will get a double whammy of bank earnings and inflation data on Tuesday. JPMorgan Chase will kick off reports from major lenders this morning, while the consumer… [+1129 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Veronica Dagher",
    "title": "What 10% Credit-Card Rate Cap Would Mean for Your Wallet",
    "description": "President Trump’s call for a cap promises to save Americans billions in interest but also can lead to tightened access to credit.",
    "url": "https://www.wsj.com/personal-finance/credit/what-a-10-credit-card-rate-cap-would-mean-for-your-wallet-365f2f8d",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/p_K5M3_.VGy0l8IeNLgUjw--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/f0f40e1bf02fdb9ee29b5b0da7d5653e",
    "publishedAt": "2026-01-12T13:40:00Z",
    "content": "Credit-card interest rates average around 23%, and people with lower credit scores can pay rates of up to 36%. - Nam Y. Huh/AP\r\nIn a move aimed at easing economic pressures on American households, Pr… [+5279 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Carol Ryan",
    "title": "China Has Been Gorging on Black-Market Oil. That’s Now Getting Harder.",
    "description": "The official market for crude could soon start to feel disturbances as the U.S. and Europe crack down on illicit trading.",
    "url": "https://www.wsj.com/business/energy-oil/china-has-been-gorging-on-black-market-oil-thats-now-getting-harder-3b5e1f0c",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/CdjjN_tSBUa22zXONxATOg--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/b6693d005d7ac0c90dbc64a18616c00d",
    "publishedAt": "2026-01-12T10:30:00Z",
    "content": "The U.S. military last week released this photo of what it said was the seizure of a tanker in the North Atlantic. - Handout/U.S. European Command/Agence France-Presse/Getty Images\r\nFor now, the offi… [+5359 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "John Gruber",
    "title": "Jim Moylan and the Moylan Arrow",
    "description": null,
    "url": "https://www.wsj.com/business/autos/ford-gas-arrow-inventor-jim-moylan-6b2ef066?st=uhr6ym&reflink=desktopwebshare_permalink",
    "urlToImage": null,
    "publishedAt": "2026-01-09T14:47:26Z",
    "content": "Ben Cohen, writing last week for The Wall Street Journal (gift link):\n\n\n One rainy day 40 years ago, Moylan was headed to a meeting across\nFord’s campus and hopped in a company car. When he saw the f… [+1964 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Yoko Kubota",
    "title": "China’s EV dominance at home is squeezing out foreign armakers",
    "description": "China’s electrification trend helped local brands take nearly two-thirds of the country’s passenger-car market.",
    "url": "https://www.wsj.com/business/autos/china-auto-sales-slump-amid-slowing-demand-379e7c92",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/UAidHiFBjr0wzkw1D6f3DA--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/ad4cabbafdf8c3ea3941ebeb8fafed04",
    "publishedAt": "2026-01-09T12:10:00Z",
    "content": "BEIJINGChina cemented its global lead in electric vehicles in 2025 with local brands grabbing further share from foreign carmakers in the worlds biggest car market.\r\nNearly 13 million full EVs and pl… [+4253 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Adam Whittaker",
    "title": "Shell Flags Weak Oil-Trading Performance",
    "description": "Shell warned that a weak oil-trading performance would weigh on its earnings, compounding what is shaping up to be a challenging period as prices continue to...",
    "url": "https://www.wsj.com/business/energy-oil/shell-expects-higher-oil-and-gas-production-but-flags-downstream-weakness-613ad4bd",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/wg4X29zWREVOjI671k7OSg--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/1d02add021f1738e088bd7a8d4d3e560",
    "publishedAt": "2026-01-08T11:06:00Z",
    "content": "Shell said it expects to report higher oil and gas production but warned of a weak oil trading performance. - yves herman/Reuters\r\nShell warned that a weak oil-trading performance would weigh on its … [+2224 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Chelsey Dulaney",
    "title": "Stocks Mixed While Oil Futures Decline",
    "description": "The Dow industrials crept higher, edging toward the 50,000-point milestone, while the Nasdaq composite and S 500 were close to flat.",
    "url": "https://www.wsj.com/finance/stocks/global-markets-u-s-futures-nervy-as-geopolitical-tensions-sour-sentiment-c3bed2c2",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/k_.bTluLmkjR9LdKPnS7Ww--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/ebecb05c0372be6ad53b57af1fee34fe",
    "publishedAt": "2026-01-07T14:48:00Z",
    "content": "- Brendan Mcdermid/Reuters\r\nThe Dow industrials crept higher early Wednesday, edging toward the 50,000-point milestone.\r\nThe Nasdaq composite and S&amp;P 500 were close to flat, meanwhile, as investo… [+1148 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Giulia Petroni",
    "title": "Copper Extends Rally, Bursting Through $13,000 a Ton",
    "description": "The rally has been driven by concerns over tightening supply and tariff uncertainty in the U.S.",
    "url": "https://www.wsj.com/finance/commodities-futures/copper-extends-rally-bursting-through-13-000-a-ton-9e66c958",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/iUUN3Zx3LuC45gWF.WQWVw--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/d2ed875cee7e5b6e5e1acbca6885d9f1",
    "publishedAt": "2026-01-06T12:31:00Z",
    "content": "Copper surged to a record high. - Florence Lo/Reuters\r\nCopper prices climbed to a record high, soaring above $13,000 a metric ton for the first time driven by concerns over tightening supply and tari… [+1610 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "The Wall Street Journal",
    "title": "Energy & Utilities Roundup: Market Talk",
    "description": "Find insight on U.S. Gulf Coast refiners, Chevron, Adani Power and more in the latest Market Talks covering Energy and Utilities.",
    "url": "https://www.wsj.com/business/energy-utilities-roundup-market-talk-de2813fc",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/rG9DX2AKvS4l9QqwZJqWJQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/57dd01d13975f53cb36ed7be523c17fe",
    "publishedAt": "2026-01-05T17:23:00Z",
    "content": "- Eli Hartman/Reuters\r\nThe latest Market Talks covering Energy and Utilities. Published exclusively on Dow Jones Newswires at 4:20 ET, 12:20 ET and 16:50 ET.\r\n1052 ET U.S. Gulf Coast refiners, with y… [+8277 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Lauren Thomas",
    "title": "Lululemon Founder Chip Wilson Launches Proxy Fight to Change Board",
    "description": "The founder’s proposal seeks to make boardroom revisions before the athletic-apparel company chooses a new CEO.",
    "url": "https://www.wsj.com/business/lululemon-activist-investor-campaign-70c61e8e",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/VcoGg5fU4Cehcm45MhCmtQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/0e7203a6f29241b9e8d0cc774fb7598b",
    "publishedAt": "2025-12-29T12:30:00Z",
    "content": "Lululemons leggings developed a strong following among women. - Joe Raedle/Getty Images\r\nLululemon Athletica founder Chip Wilson is launching a proxy fight at the athletic-apparel retailer in an effo… [+3825 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Katy Barnato",
    "title": "Silver and Gold Prices Rally; Stocks Hold Near Records",
    "description": "The year’s run-up in precious metals broke new ground, while U.S. stocks held near record highs.",
    "url": "https://www.wsj.com/finance/stocks/global-stocks-markets-dow-update-48806b61",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/L_TdIyw0Bu3Pg.TWhxbRcw--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/58ea0c867159bb613d1165630a6d67bf",
    "publishedAt": "2025-12-26T15:29:00Z",
    "content": "The years run-up in precious metals broke new ground on Friday, while U.S. stocks held close to all-time highs.\r\nMost-active silver futures were up 4.5% at around $75 a troy ounce, after earlier hitt… [+2038 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "The Wall Street Journal",
    "title": "Energy & Utilities Roundup: Market Talk",
    "description": "Find insight on the sale of BP’s stake in its Castrol lubricants, oil futures and more in the latest Market Talks covering Energy and Utilities.",
    "url": "https://www.wsj.com/business/energy-utilities-roundup-market-talk-27a9d211",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/l.UVMOfECPLDn47tDaYYSQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/4a02b5e4f9a4281e196d1002ce033cb0",
    "publishedAt": "2025-12-24T17:30:00Z",
    "content": "- christian hartmann/Reuters\r\nThe latest Market Talks covering Energy and Utilities. Published exclusively on Dow Jones Newswires at 4:20 ET, 12:20 ET and 16:50 ET.\r\n0906 ET Oil futures extend gains … [+3712 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Megan Cheah",
    "title": "Sapporo to Sell Real-Estate Business to KKR-PAG Consortium",
    "description": "The consortium agreed to buy the Japanese beer maker’s real-estate subsidiary valued around $3 billion.",
    "url": "https://www.wsj.com/business/deals/sapporo-to-sell-real-estate-business-to-kkr-pag-consortium-07fb7173",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/F5DsIxfWN2xf2D.b41wAiQ--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/c551be76376209805f2f3c914132c159",
    "publishedAt": "2025-12-24T08:12:00Z",
    "content": "Sapporo Real Estates projects include the Yebisu Garden Place in Tokyo. - Soichiro Koriyama/Bloomberg News\r\nA consortium led by investment firms KKR and PAG has agreed to acquire Sapporo Holdings rea… [+2221 chars]"
    },
    {
    "source": {
    "id": "the-wall-street-journal",
    "name": "The Wall Street Journal"
    },
    "author": "Lauren Thomas",
    "title": "Cintas Isn’t Taking Years of No for an Answer, Makes Fresh Bid for UniFirst",
    "description": "After multiple rejections over the years, Cintas is offering a $350 million payment if the deal is rejected to sweeten the pot.",
    "url": "https://www.wsj.com/business/deals/cintas-isnt-taking-years-of-no-for-an-answer-makes-a-fresh-bid-for-unifirst-da54454d",
    "urlToImage": "https://s.yimg.com/ny/api/res/1.2/G.vxLVXpfEw3joMWykodgg--/YXBwaWQ9aGlnaGxhbmRlcjt3PTEyMDA7aD02MDA-/https://media.zenfs.com/en/the_wall_street_journal_hosted_996/74a6655ef45c843d48ffdc70190277a3",
    "publishedAt": "2025-12-22T13:16:00Z",
    "content": "Cintas, a maker of workplace products, is offering $5.2 billion for smaller uniform supplier UniFirst. - Erik McGregor/LightRocket/Getty Images\r\nCintas, a big maker of workplace products, has submitt… [+3698 chars]"
    }
    ]
    }
""".trimIndent()

fun main() {
    val articleResponse = Json.decodeFromString<ArticleResponse>(jsonResponse)
    print("articleResponse $articleResponse")
}

/*@OptIn(ExperimentalSerializationApi::class)
@SuppressLint("UnsafeOptInUsageError")*/
@Serializable
@JsonIgnoreUnknownKeys
data class ArticleResponse(
    val articles: List<Article>
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@Entity(tableName = "articles")
@JsonIgnoreUnknownKeys
data class Article(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val publishedAt: String?,
    val content: String?
)


@OptIn(ExperimentalSerializationApi::class)
@SuppressLint("UnsafeOptInUsageError")
@Serializable
//@JsonIgnoreUnknownKeys
data class Articles(
    val source: Source?,
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val publishedAt: String?,
    val content: String?
)
@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class Source(
    val id: String?,
    val name: String
)

/*
@Serializable
data class DetailRoute(
    val info: Article
)

val DetailScreenInfoType = object : NavType<Article>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): Article? =
        bundle.getString(key)?.let { Json.decodeFromString(it) }

    override fun parseValue(value: String): Article = Json.decodeFromString(value)

    override fun put(bundle: Bundle, key: String, value: Article) {
        bundle.putString(key, Json.encodeToString(value))
    }

    override fun serializeAsValue(value: Article): String = Json.encodeToString(value)
}
*/


//val article = Article(
//    article = listOf(
//        ArticleDetails(
//            source = Source(
//                id = null,
//                name = "The Punch"
//            ),
//            author = "Punch Newspapers",
//            title = "Elon Musk hints at buying Ryanair after spat with CEO",
//            description = "Elon Musk suggests buying Ryanair on X after a public feud with CEO Michael O’Leary, which began over the airline’s refusal to install Starlink Wi-Fi.\n\nRead More: https://punchng.com/elon-musk-hints-at-buying-ryanair-after-spat-with-ceo/",
//            url = "https://punchng.com/elon-musk-hints-at-buying-ryanair-after-spat-with-ceo/",
//            urlToImage = "https://cdn.punchng.com/wp-content/uploads/2023/09/19085501/Elon-Musk-e1695110101898.jpeg",
//            publishedAt = "2026-01-21T08:50:20Z",
//            content = "Billionaire tech entrepreneur Elon Musk has suggested he could buy budget airline Ryanair, escalating a public war of words with the carriers outspoken chief executive, Michael OLeary.\r\nThe clash beg… [+2352 chars]"
//        )
//    )
//)

