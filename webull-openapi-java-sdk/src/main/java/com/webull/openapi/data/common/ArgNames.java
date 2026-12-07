/*
 * Copyright 2022 Webull
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.webull.openapi.data.common;

public final class ArgNames {

    private ArgNames() {
    }

    public static final String SESSION_ID = "session_id";
    public static final String SYMBOLS = "symbols";
    public static final String SYMBOL = "symbol";
    public static final String CATEGORY = "category";
    public static final String TIMESPAN = "timespan";
    public static final String COUNT = "count";
    public static final String REAL_TIME_REQUIRED = "real_time_required";
    public static final String TRADING_SESSIONS = "trading_sessions";
    public static final String DEPTH = "depth";
    public static final String EXTEND_HOUR_REQUIRED = "extend_hour_required";
    public static final String OVERNIGHT_REQUIRED = "overnight_required";
    public static final String SUBTYPES = "sub_types";
    public static final String UNSUBSCRIBE_ALL = "unsubscribe_all";
    public static final String INSTRUMENT_IDS = "instrument_ids";
    public static final String LAST_INSTRUMENT_ID = "last_instrument_id";
    public static final String DATE = "date";
    public static final String START_DATE = "start_date";
    public static final String END_DATE = "end_date";
    public static final String EVENT_TYPES = "event_types";
    public static final String LAST_UPDATE_TIME = "last_update_time";
    public static final String PAGE_NUMBER = "page_number";
    public static final String PAGE_NO = "page_no";
    public static final String PAGE_SIZE = "page_size";
    public static final String CODE = "code";
    public static final String TYPE = "contract_type";
    public static final String NEXT_CURSOR = "next_cursor";
    public static final String STATUS = "status";
    public static final String PARAMETER = "parameter";
    public static final String SERIES_SYMBOL = "series_symbol";
    public static final String EVNET_SYMBOL = "event_symbol";
    public static final String EXPIRATION_DATE_AFTER = "expiration_date_after";
    public static final String LAST_SERIES_ID = "last_series_id";
    public static final String PRODUCT_CLASS_ID = "product_class_id";
    public static final String SUB_CATEGORY = "sub_category";
    public static final String PAGINATION_KEY = "pagination_key";

    // Watchlist related
    public static final String WATCHLIST_ID = "watchlist_id";
    public static final String NAME = "name";
    public static final String SORT = "sort";
    public static final String INSTRUMENTS = "instruments";

    // Screener related
    public static final String RANK_TYPE = "rank_type";
    public static final String SORT_BY = "sort_by";
    public static final String PAGE_INDEX = "page_index";
    public static final String DIRECTION = "direction";

    // News related
    public static final String CATEGORY_SYMBOLS = "category_symbols";
    public static final String LANG = "lang";
    public static final String NEWS_ID = "news_id";
    public static final String SENTIMENT = "sentiment";

    // Community / market insights related ( US only)
    public static final String ALERT_TYPES = "alert_types";
    public static final String EXTENDED_HOURS_REQUIRED = "extended_hours_required";
    public static final String CIK = "cik";
    public static final String POSITION = "position";
    public static final String SIDE = "side";
    public static final String COMPARE_MONTHS = "compare_months";
    public static final String REGION = "region";
    public static final String DEFAULT_REGION = "US";

    // Time range
    public static final String START_TIME = "start_time";
    public static final String END_TIME = "end_time";
    // Price adjustment
    public static final String ADJUST_TYPE = "adjust_type";

    // NOII related
    public static final String IMBALANCE_ACTION_TYPE = "imbalance_action_type";

    // Fundamentals related
    public static final String LAST_DATE = "last_date";

    // Screener market sectors related
    public static final String AGG_TYPE = "agg_type";
    public static final String PERIOD = "period";
    public static final String SECTOR_ID = "sector_id";

    // Option contract related
    public static final String UNDERLYING_SYMBOLS = "underlying_symbols";
    public static final String OPTION_SYMBOL = "option_symbol";
    public static final String OPTION_TYPE = "option_type";
    public static final String STYLE = "style";
    public static final String STRIKE_PRICE_GTE = "strike_price_gte";
    public static final String STRIKE_PRICE_LTE = "strike_price_lte";
    public static final String ROOT_SYMBOL = "root_symbol";
    public static final String PPIND = "ppind";
    public static final String SHOW_DELIVERABLES = "show_deliverables";

    // Community related
    public static final String TEXT = "text";
    public static final String POST_ID = "post_id";
    public static final String KEYWORD = "keyword";
}
