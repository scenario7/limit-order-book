package com.kevinthomas.limitorderbook.model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Fill {
    private final long incomingID;
    private final long restingID;
    private final BigDecimal price;
    private final long quantity;
    private final long timestamp;

    public Fill(long incomingID, long restingID, BigDecimal price, long quantity, long timestamp) {
        this.incomingID = incomingID;
        this.restingID = restingID;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = timestamp;
    }

}
