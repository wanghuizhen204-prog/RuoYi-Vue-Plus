package com.ruoyi.binance.domain;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BinanceKlineVo {
    private String symbol;        // BTCUSDT
    private String interval;      // 1m/5m/15m/1h/4h/1d/1w/1M
    private LocalDateTime openTime;
    private BigDecimal open;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal close;
    private BigDecimal volume;
    private LocalDateTime closeTime;
    private BigDecimal quoteAssetVolume;
    private Long trades;
    private BigDecimal takerBuyBaseVolume;
    private BigDecimal takerBuyQuoteVolume;
}