package com.AirBnb.AirBnbClone.strategy;

import com.AirBnb.AirBnbClone.entities.Inventory;

import java.math.BigDecimal;

public class BasePriceStrategy implements PriceStrategy{
    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        return inventory.getBasePrice();
    }
}
