package com.AirBnb.AirBnbClone.strategy;

import com.AirBnb.AirBnbClone.entities.Inventory;

import java.math.BigDecimal;

public interface PriceStrategy {
    BigDecimal calculatePrice(Inventory inventory);
}
