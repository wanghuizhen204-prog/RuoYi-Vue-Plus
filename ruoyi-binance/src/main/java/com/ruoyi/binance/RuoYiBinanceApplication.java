package com.ruoyi.binance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

@SpringBootApplication
@EnableRyFeignClients
public class RuoYiBinanceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RuoYiBinanceApplication.class, args);
        System.out.println("Binance K-Line 模块启动成功");
    }
}