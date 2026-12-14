package com.webull.openapi.samples.data;

import com.webull.openapi.core.common.dict.ActiveRankType;
import com.webull.openapi.core.common.dict.Category;
import com.webull.openapi.core.common.dict.ContractType;
import com.webull.openapi.core.common.dict.FiftyTwoWeekRankType;
import com.webull.openapi.core.common.dict.FinancialReportType;
import com.webull.openapi.core.common.dict.IndustryComparisonSortBy;
import com.webull.openapi.core.common.dict.MarketSectorAggType;
import com.webull.openapi.core.common.dict.MarketSectorPeriod;
import com.webull.openapi.core.common.dict.ScreenerOrderBy;
import com.webull.openapi.core.common.dict.ScreenerRankType;
import com.webull.openapi.core.common.dict.SortDirection;
import com.webull.openapi.core.common.dict.Timespan;
import com.webull.openapi.core.http.HttpApiConfig;
import com.webull.openapi.core.logger.Logger;
import com.webull.openapi.core.logger.LoggerFactory;
import com.webull.openapi.data.quotes.api.IDataClient;
import com.webull.openapi.data.quotes.domain.*;
import com.webull.openapi.samples.config.Env;
import com.webull.openapi.trade.response.PaginatedResult;

import java.util.*;
import java.math.BigDecimal;

public class DataClient {

    private static final Logger logger = LoggerFactory.getLogger(DataClient.class);

    public static void main(String[] args) {
        HttpApiConfig apiConfig = HttpApiConfig.builder()
                .appKey(Env.APP_KEY)
                .appSecret(Env.APP_SECRET)
                .regionId(Env.REGION_ID)
                 //.endpoint("<api_endpoint>")
                /*
                 * The tokenDir parameter can be used to specify the directory for storing the 2FA token. Both absolute and relative paths are supported and this option has the highest priority.
                 * Alternatively, the storage directory can be configured via an environment variable with the key WEBULL_OPENAPI_TOKEN_DIR, which also supports both absolute and relative paths.
                 * If neither is specified, the default configuration will be used, and the token will be stored at conf/token.txt under the current working directory.
                 */
                //.tokenDir("conf_custom_relative")
                .build();
        IDataClient dataClient = new com.webull.openapi.data.DataClient(apiConfig);

        Set<String> symbols = new HashSet<>();
        symbols.add("AAPL");
        symbols.add("TSLA");

        List<String> tradingSessions = new ArrayList<>();
        tradingSessions.add("PRE");
        tradingSessions.add("RTH");
        tradingSessions.add("ATH");
        //tradingSessions.add("OVN");

        // get instruments
        List<Instrument> instruments = dataClient.getInstruments(symbols, Category.US_STOCK.name());
        logger.info("Instruments: {}", instruments);

        // get instrumentsv1
        InstrumentQueryParam instrumentQueryParam = new InstrumentQueryParam();
        instrumentQueryParam.setCategory(Category.US_CRYPTO.name());
        List<StockInstrumentDetail> instrumentsv1 = dataClient.getInstrumentsV1(instrumentQueryParam);
        logger.info("Instruments v1: {}", instrumentsv1);

        // get all crypto instruments
        List<CryptoInstrumentDetail> cryptoInstruments = dataClient.getCryptoInstrument(instrumentQueryParam);
        logger.info("Crypto instruments(all): {}", cryptoInstruments);
        // get all crypto instruments
        HashSet<String> cryptoSymbols = new HashSet<>();
        cryptoSymbols.add("BTCUSD");
        instrumentQueryParam.setSymbols(cryptoSymbols);
        cryptoInstruments = dataClient.getCryptoInstrument(instrumentQueryParam);
        logger.info("Crypto instruments: {}", cryptoInstruments);

        // get crypto bars (startTime/endTime are optional timestamps in milliseconds; leave them null to omit the time range)
        BarsQueryParam cryptoBarsParam = new BarsQueryParam();
        cryptoBarsParam.setSymbols(new ArrayList<>(cryptoSymbols));
        cryptoBarsParam.setCategory(Category.US_CRYPTO.name());
        cryptoBarsParam.setTimespan(Timespan.M1.name());
        cryptoBarsParam.setCount(100);
        cryptoBarsParam.setRealTimeRequired(true);
        cryptoBarsParam.setStartTime(1711262998500L);
        cryptoBarsParam.setEndTime(1711349398500L);
        List<NBar> cryptoBars = dataClient.getCryptoBars(cryptoBarsParam);
        logger.info("Crypto bars: {}", cryptoBars);

        //get crypto snapshot
        List<Snapshot> cryptoSnapshot = dataClient.getCryptoSnapshots(cryptoSymbols,Category.US_CRYPTO.name());
        logger.info("Crypto snapshot: {}", cryptoSnapshot);

        // get bars
        List<Bar> bars = dataClient.getBars("AAPL", Category.US_STOCK.name(), Timespan.M1.name(), 10, true, tradingSessions);
        logger.info("Bars: {}", bars);

        // get bars with symbols
        BatchBarResponse batchBars = dataClient.getBatchBars(new ArrayList<>(symbols), Category.US_STOCK.name(), Timespan.M1.name(), 10, true, tradingSessions);
        logger.info("Batch bars: {}", batchBars);

        // get batch bars with price adjustment: NO_ADJ, PRE_ADJ or AFTER_ADJ
        BatchBarResponse adjustedBars = dataClient.getBatchBars(new ArrayList<>(symbols), Category.US_STOCK.name(), Timespan.D.name(), 10, true, tradingSessions, null, null, "AFTER_ADJ");
        logger.info("Batch bars with adjust type: {}", adjustedBars);

        // get snapshots
        List<Snapshot> snapshots = dataClient.getSnapshots(symbols, Category.US_STOCK.name(), true, false);
        logger.info("Snapshots: {}", snapshots);

        // get quotes
        Quote quote = dataClient.getQuote("AAPL", Category.US_STOCK.name(), "1", false);
        logger.info("Quote: {}", quote);

        // get ticks
        Tick tick = dataClient.getTicks("AAPL", Category.US_STOCK.name(), 100, tradingSessions);
        logger.info("Tick: {}", tick);

        List<FootprintResponse> footprint = dataClient.getFootprint(symbols, Category.US_STOCK.name(), Timespan.S5.name(), 200, null, null);
        logger.info("Footprint: {}", footprint);

        DepthOfBook futureDepth = dataClient.getFuturesDepth("SILZ5", Category.US_FUTURES.name(), "1");
        logger.info("Futures depth: {}", futureDepth);

        Tick futureTicks = dataClient.getFutureTicks("SILZ5", Category.US_FUTURES.name(), 100);
        logger.info("Futures Ticks: {}", futureTicks);

        Set<String> futuresSymbols = new HashSet<>();
        futuresSymbols.add("ESZ5");
        futuresSymbols.add("6BM6");
        List<Snapshot> futureSnapshots = dataClient.getFuturesSnapshots(futuresSymbols, Category.US_FUTURES.name());
        logger.info("Futures Snapshots: {}", futureSnapshots);

        // get futures bars (startTime/endTime are optional timestamps in milliseconds; leave them null to omit the time range)
        BarsQueryParam futuresBarsParam = new BarsQueryParam();
        futuresBarsParam.setSymbols(new ArrayList<>(futuresSymbols));
        futuresBarsParam.setCategory(Category.US_FUTURES.name());
        futuresBarsParam.setTimespan(Timespan.M1.name());
        futuresBarsParam.setCount(10);
        futuresBarsParam.setRealTimeRequired(false);
        futuresBarsParam.setStartTime(1711262998500L);
        futuresBarsParam.setEndTime(1711349398500L);
        List<NBar> futureBars = dataClient.getFuturesBars(futuresBarsParam);
        logger.info("Futures Bars: {}", futureBars);

        List<FuturesProduct> futuresProducts = dataClient.getFuturesProducts(Category.US_FUTURES.name());
        logger.info("Futures Products: {}", futuresProducts);

        List<FuturesInstrument> futuresInstruments = dataClient.getFuturesInstruments(futuresSymbols, Category.US_FUTURES.name());
        logger.info("Futures Instruments: {}", futuresInstruments);

        List<FuturesInstrument> futuresInstrumentsByCode = dataClient.getFuturesInstrumentsByCode("ES", Category.US_FUTURES.name(), ContractType.MONTHLY.name());
        logger.info("Futures Instruments By Code: {}", futuresInstrumentsByCode);

        List<FootprintResponse> futuresFootprint = dataClient.getFuturesFootprint(futuresSymbols, Category.US_FUTURES.name(), Timespan.S5.name(), 200, null, null);
        logger.info("FuturesFootprint: {}", futuresFootprint);

        // get company profile
        CompanyProfile companyProfile = dataClient.getCompanyProfile("AAPL", Category.US_STOCK.name());
        logger.info("Company Profile: {}", companyProfile);

        // get analyst target price
        AnalystTargetPrice analystTargetPrice = dataClient.getAnalystTargetPrice("AAPL", Category.US_STOCK.name());
        logger.info("Analyst Target Price: {}", analystTargetPrice);

        // get analyst rating
        AnalystRating analystRating = dataClient.getAnalystRating("AAPL", Category.US_STOCK.name());
        logger.info("Analyst Rating: {}", analystRating);

        // Get NOII bars for opening imbalance
        List<NoiiBar> openBars = dataClient.getNoiiBars("AAPL", Category.US_STOCK.name(), "PRE_OPEN");
        logger.info("NOII opening bars: {}", openBars);

        // Get NOII bars for closing imbalance
        List<NoiiBar> closeBars = dataClient.getNoiiBars("AAPL", Category.US_STOCK.name(), "PRE_CLOSE");
        logger.info("NOII closing bars: {}", closeBars);

        // Get NOII snapshot for opening imbalance
        NoiiSnapshot openSnapshot = dataClient.getNoiiSnapshot("AAPL", Category.US_STOCK.name(), "PRE_OPEN");
        logger.info("NOII opening snapshot: {}", openSnapshot);

        // Get NOII snapshot for closing imbalance
        NoiiSnapshot closeSnapshot = dataClient.getNoiiSnapshot("AAPL", Category.US_STOCK.name(), "PRE_CLOSE");
        logger.info("NOII closing snapshot: {}", closeSnapshot);

        Set<String> optionSymbols = new HashSet<>();
        optionSymbols.add("AAPL260522C00300000");
        List<OptionSnapshot> optionSnapshots = dataClient.getOptionSnapshots(optionSymbols, Category.US_OPTION.name());
        logger.info("Option Snapshots: {}", optionSnapshots);

        // get option bars (startTime/endTime are optional timestamps in milliseconds; leave them null to omit the time range)
        BarsQueryParam optionBarsParam = new BarsQueryParam();
        optionBarsParam.setSymbols(new ArrayList<>(optionSymbols));
        optionBarsParam.setCategory(Category.US_OPTION.name());
        optionBarsParam.setTimespan(Timespan.M1.name());
        optionBarsParam.setCount(10);
        optionBarsParam.setRealTimeRequired(false);
        optionBarsParam.setStartTime(1711262998500L);
        optionBarsParam.setEndTime(1711349398500L);
        List<OptionBars> optionBars = dataClient.getOptionBars(optionBarsParam);
        logger.info("Option Bars: {}", optionBars);

        OptionTick OptionTicks = dataClient.getOptionTicks("AAPL260522C00300000", Category.US_OPTION.name(), 30);
        logger.info("Option Ticks: {}", OptionTicks);

        // Get capital flow data (default 5 days)
        List<CapitalFlow> capitalFlow = dataClient.getCapitalFlow("AAPL", Category.US_STOCK.name(), null);
        logger.info("Capital Flow (default 5 days): {}", capitalFlow);

        // Get capital flow data with specific count
        List<CapitalFlow> capitalFlow3 = dataClient.getCapitalFlow("AAPL", Category.US_STOCK.name(), 3);
        logger.info("Capital Flow (3 days): {}", capitalFlow3);

        // Get industry comparison (default sort by EPS_TTM)
        IndustryComparison industryComparison = dataClient.getIndustryComparison("AAPL", Category.US_STOCK.name(), null);
        logger.info("Industry Comparison (default EPS_TTM): {}", industryComparison);

        // Get industry comparison sorted by PE_TTM
        IndustryComparison industryComparisonPe = dataClient.getIndustryComparison("AAPL", Category.US_STOCK.name(), IndustryComparisonSortBy.PE_TTM.name());
        logger.info("Industry Comparison (PE_TTM): {}", industryComparisonPe);

        // Get earnings calendar
        List<EarningsCalendar> earningsCalendar = dataClient.getEarningsCalendar("AAPL", Category.US_STOCK.name());
        logger.info("Earnings Calendar: {}", earningsCalendar);

        // Get dividend calendar
        List<DividendCalendar> dividendCalendar = dataClient.getDividendCalendar("AAPL", Category.US_STOCK.name());
        logger.info("Dividend Calendar: {}", dividendCalendar);

        // Get forecast EPS
        List<ForecastEps> forecastEps = dataClient.getForecastEps("AAPL", Category.US_STOCK.name());
        logger.info("Forecast EPS: {}", forecastEps);

        // Get SEC filings
        SecFilings secFilings = dataClient.getSecFilings("AAPL", Category.US_STOCK.name());
        logger.info("SEC Filings: {}", secFilings);

        // Get fund splits
        List<FundSplit> fundSplits = dataClient.getFundSplits("QQQ", Category.US_STOCK.name());
        logger.info("Fund Splits: {}", fundSplits);

        // Get fund rating
        List<FundRating> fundRating = dataClient.getFundRating("QQQ", Category.US_STOCK.name());
        logger.info("Fund Rating: {}", fundRating);

        // Get fund performance
        FundPerformance fundPerformance = dataClient.getFundPerformance("QQQ", Category.US_STOCK.name());
        logger.info("Fund Performance: {}", fundPerformance);

        // Get fund net value (default 5 records)
        List<FundNetValue> fundNetValue = dataClient.getFundNetValue("QQQ", Category.US_STOCK.name(), null, null);
        logger.info("Fund Net Value: {}", fundNetValue);

        // Get fund holdings
        List<FundHolding> fundHoldings = dataClient.getFundHoldings("QQQ", Category.US_STOCK.name());
        logger.info("Fund Holdings: {}", fundHoldings);

        // Get fund files
        List<FundFile> fundFiles = dataClient.getFundFiles("QQQ", Category.US_STOCK.name());
        logger.info("Fund Files: {}", fundFiles);

        // Get fund dividends
        List<FundDividend> fundDividends = dataClient.getFundDividends("QQQ", Category.US_STOCK.name(), 1, 10);
        logger.info("Fund Dividends: {}", fundDividends);

        // Get fund brief
        FundBrief fundBrief = dataClient.getFundBrief("QQQ", Category.US_STOCK.name());
        logger.info("Fund Brief: {}", fundBrief);

        // Get fund allocation
        List<FundAllocation> fundAllocation = dataClient.getFundAllocation("QQQ", Category.US_STOCK.name());
        logger.info("Fund Allocation: {}", fundAllocation);

        // Get financial indicators (quarterly, default 5)
        FinancialIndicators indicators = dataClient.getFinancialsIndicators("AAPL", Category.US_STOCK.name(), FinancialReportType.QUARTERLY.name(), 5);
        logger.info("Financial Indicators: {}", indicators);

        // Get income statement (quarterly, default 5)
        List<FinancialIncome> incomeStatements = dataClient.getFinancialsIncome("AAPL", Category.US_STOCK.name(), FinancialReportType.QUARTERLY.name(), 5);
        logger.info("Income Statements: {}", incomeStatements);

        // Get cash flow statement (quarterly, default 5)
        List<FinancialCashflow> cashflows = dataClient.getFinancialsCashflow("AAPL", Category.US_STOCK.name(), FinancialReportType.QUARTERLY.name(), 5);
        logger.info("Cash Flow Statements: {}", cashflows);

        // Get balance sheet (quarterly, default 5)
        List<FinancialBalanceSheet> balanceSheets = dataClient.getFinancialsBalanceSheet("AAPL", Category.US_STOCK.name(), FinancialReportType.QUARTERLY.name(), 5);
        logger.info("Balance Sheets: {}", balanceSheets);

        // Get financial alert
        FinancialAlert financialAlert = dataClient.getFinancialsAlert("AAPL", Category.US_STOCK.name());
        logger.info("Financial Alert: {}", financialAlert);

        // Get market sectors
        List<MarketSector> marketSectors = dataClient.getMarketSectors(Category.US_STOCK.name(), MarketSectorAggType.MARKET_VALUE.name(), MarketSectorPeriod.D1.name(), 1, 10, SortDirection.DESC.name());
        logger.info("Market Sectors: {}", marketSectors);

        // Get market sector detail
        MarketSectorDetail sectorDetail = dataClient.getMarketSectorsDetail("6391", Category.US_STOCK.name(), MarketSectorPeriod.D1.name(), 1, 10, ScreenerOrderBy.CHANGE_RATIO.name(), SortDirection.DESC.name());
        logger.info("Market Sector Detail: {}", sectorDetail);

        // Get high dividend stocks
        HighDividendResponse highDividend = dataClient.getHighDividend(Category.US_STOCK.name(), ScreenerOrderBy.YIELD.name(), 1, 10, SortDirection.DESC.name());
        logger.info("High Dividend Stocks: {}", highDividend);

        // Get 52-week new high stocks
        FiftyTwoWeekResponse newHighs = dataClient.get52Whl(FiftyTwoWeekRankType.NEW_HIGH.name(), Category.US_STOCK.name(), ScreenerOrderBy.CHANGE_RATIO_52W.name(), 1, 10, SortDirection.DESC.name());
        logger.info("52-Week New Highs: {}", newHighs);

        // ==================== Screener ranking APIs (not paginated, returns top 200) ====================

        // Get top gainers/losers ranking
        List<ScreenerStock> gainersLosersRank = dataClient.getGainersLosers(ScreenerRankType.DAY_1.name(), Category.US_STOCK.name(), ScreenerOrderBy.CHANGE_RATIO.name(), SortDirection.DESC.name());
        logger.info("Gainers/Losers ranking (top 200): {}", gainersLosersRank);

        // Get most active stocks ranking
        List<ScreenerStock> mostActiveRank = dataClient.getMostActive(Category.US_STOCK.name(), ActiveRankType.VOLUME.name(), ScreenerOrderBy.VOLUME.name(), SortDirection.DESC.name());
        logger.info("Most Active ranking (top 200): {}", mostActiveRank);

        // Get high dividend stocks ranking
        List<HighDividendStock> highDividendRank = dataClient.getHighDividend(Category.US_STOCK.name(), ScreenerOrderBy.YIELD.name(), SortDirection.DESC.name());
        logger.info("High Dividend ranking (top 200): {}", highDividendRank);

        // Get 52-week high/low ranking
        List<FiftyTwoWeekStock> fiftyTwoWeekRank = dataClient.get52Whl(FiftyTwoWeekRankType.NEW_HIGH.name(), Category.US_STOCK.name(), ScreenerOrderBy.CHANGE_RATIO_52W.name(), SortDirection.DESC.name());
        logger.info("52-Week High/Low ranking (top 200): {}", fiftyTwoWeekRank);

        // Get option contracts
        OptionContractQueryParam optionParam = new OptionContractQueryParam();
        optionParam.setCategory(Category.US_OPTION.name());
        optionParam.setUnderlyingSymbols("AAPL");
        List<OptionContract> optionContracts = dataClient.getOptionContracts(optionParam);
        logger.info("Option Contracts: {}", optionContracts);

        // Community APIs
        CreatePostResponse post = dataClient.createPost(
                "Hello, this is a test post from OpenAPI!",
                "NVDA",
                Category.US_STOCK.name());
        logger.info("Created post: {}", post);

        CreateCommentResponse comment = dataClient.createComment(
                "995005758239301632",
                "Hello, this is a test comment from OpenAPI!");
        logger.info("Created comment: {}", comment);

        List<HotStock> hotStocks = dataClient.listHotStocks();
        logger.info("Hot stocks: {}", hotStocks);

        PaginatedResult<PostSummary> posts = dataClient.listPostsBySymbol(
                "NVDA", Category.US_STOCK.name(), null, null);
        logger.info("Posts by symbol: {}", posts);

        PostDetail detail = dataClient.getPost("995005758239301632");
        logger.info("Post detail: {}", detail);

        PaginatedResult<PostSummary> myPosts = dataClient.listMyPosts(null);
        logger.info("My posts: {}", myPosts);

//        // get end of day market
//        List<EodBars> eodBars = IDataClient.getEodBars(instrumentIds, "2023-01-01", 10);
//        logger.info("Eod bars: {}", eodBars);
//
//        // get corp action
//        CorpActionRequest corpActionReq = new CorpActionRequest();
//        corpActionReq.setEventTypes(eventTypes);
//        corpActionReq.setInstrumentIds(instrumentIds);
//        List<CorpAction> corpAction = IDataClient.getCorpAction(corpActionReq);
//        logger.info("Corp action: {}", corpAction);
    }
}
