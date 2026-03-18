package com.AirBnb.AirBnbClone.strategy;

import com.AirBnb.AirBnbClone.entities.Inventory;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class SurgeFactorPriceStrategy implements PriceStrategy{
    private final PriceStrategy priceStrategy;
    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        BigDecimal price = priceStrategy.calculatePrice(inventory);
        return price.multiply(inventory.getSurgeFactor());
    }
}
