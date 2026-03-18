package com.AirBnb.AirBnbClone.strategy;

import com.AirBnb.AirBnbClone.entities.Inventory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DynamicPriceStrategy implements PriceStrategy{

    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        PriceStrategy priceStrategy = new BasePriceStrategy();

        // Here we will implement Decorator Design pattern.
        priceStrategy = new SurgeFactorPriceStrategy(priceStrategy);
        priceStrategy = new UrgencyPriceStrategy(priceStrategy);
        // So on we can add as much wrapper as we want, and we will get final value at end.
        return priceStrategy.calculatePrice(inventory);
    }
}
