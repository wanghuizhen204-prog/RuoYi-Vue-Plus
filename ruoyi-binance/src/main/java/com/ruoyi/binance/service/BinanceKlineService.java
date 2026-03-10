package com.ruoyi.binance.service;

import com.ruoyi.binance.domain.BinanceKlineVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class BinanceKlineService {

    /**
     * 获取历史K线数据（模拟数据）
     * @param symbol   交易对
     * @param interval 周期
     * @param limit    数量
     * @return K线数据列表
     */
    public List<BinanceKlineVo> historyKline(String symbol, String interval, Integer limit) {
        List<BinanceKlineVo> list = new ArrayList<>();
        
        // 模拟K线数据
        double basePrice = 0.03968; // 基于之前看到的CHZ价格
        
        for (int i = 0; i < limit; i++) {
            BinanceKlineVo vo = new BinanceKlineVo();
            vo.setSymbol(symbol);
            vo.setInterval(interval);
            vo.setOpenTime(LocalDateTime.now().minusMinutes(i * 5));
            
            double random = (Math.random() - 0.5) * 0.002;
            double open = basePrice + random;
            double high = open + Math.random() * 0.001;
            double low = open - Math.random() * 0.001;
            double close = low + Math.random() * (high - low);
            
            vo.setOpen(BigDecimal.valueOf(open));
            vo.setHigh(BigDecimal.valueOf(high));
            vo.setLow(BigDecimal.valueOf(low));
            vo.setClose(BigDecimal.valueOf(close));
            vo.setVolume(BigDecimal.valueOf(Math.random() * 1000000));
            vo.setCloseTime(LocalDateTime.now().minusMinutes((i - 1) * 5));
            vo.setQuoteAssetVolume(BigDecimal.valueOf(Math.random() * 50000));
            vo.setTrades((long)(Math.random() * 1000));
            vo.setTakerBuyBaseVolume(BigDecimal.valueOf(Math.random() * 500000));
            vo.setTakerBuyQuoteVolume(BigDecimal.valueOf(Math.random() * 25000));
            
            list.add(vo);
        }
        
        return list;
    }

    /**
     * 获取最新一根K线
     */
    public BinanceKlineVo latestKline(String symbol, String interval) {
        List<BinanceKlineVo> list = historyKline(symbol, interval, 1);
        return list.isEmpty() ? null : list.get(0);
    }
}