package com.example.schedulertask.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockPrice {

    private int stockId;;
    private String stockName;
    private double stockPrice;
    private LocalDateTime fetchedTime;

}
