package com.ruoyi.binance.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.security.annotation.RequiresPermissions;
import com.ruoyi.binance.domain.BinanceKlineVo;
import com.ruoyi.binance.service.BinanceKlineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/binance/kline")
public class BinanceKlineController extends BaseController {

    @Autowired
    private BinanceKlineService klineService;

    /**
     * 查询历史K线数据
     */
    @RequiresPermissions("binance:kline:list")
    @GetMapping("/history")
    public TableDataInfo<BinanceKlineVo> history(@RequestParam String symbol,
                                                 @RequestParam String interval,
                                                 @RequestParam(defaultValue = "500") Integer limit) {
        startPage();
        List<BinanceKlineVo> list = klineService.historyKline(symbol, interval, limit);
        return getDataTable(list);
    }

    /**
     * 获取最新一根K线
     */
    @RequiresPermissions("binance:kline:latest")
    @GetMapping("/latest")
    public AjaxResult latest(@RequestParam String symbol,
                             @RequestParam String interval) {
        return success(klineService.latestKline(symbol, interval));
    }

    /**
     * 获取支持的周期列表
     */
    @GetMapping("/intervals")
    public AjaxResult intervals() {
        return success(List.of("1m", "3m", "5m", "15m", "30m", "1h", "2h", "4h", "6h", "8h", "12h", "1d", "3d", "1w", "1M"));
    }
}