package com.example.schedulertask.scheduler;

import com.example.schedulertask.model.StockPrice;
import com.example.schedulertask.service.StockService;
import jdk.jfr.Category;
import lombok.experimental.Accessors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StockPriceScheduler {

    @Autowired
    private StockService stockService;

    @Scheduled(fixedRate = 4000)
    public void fetchStockPriceTask() {
        stockService.fetchedLatestPrice();
    }


}
