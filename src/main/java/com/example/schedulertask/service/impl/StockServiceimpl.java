package com.example.schedulertask.service.impl;

import com.example.schedulertask.model.StockPrice;
import com.example.schedulertask.service.StockService;
import org.springframework.stereotype.Service;

@Service
public class StockServiceimpl implements StockService {
    @Override
    public void fetchedLatestPrice() {
//        StockPrice stockPrice = new StockPrice("STK-001", "ACME INC", 2000);
        System.out.println("Fetched price for <stockName> at <time>");

    }
}
