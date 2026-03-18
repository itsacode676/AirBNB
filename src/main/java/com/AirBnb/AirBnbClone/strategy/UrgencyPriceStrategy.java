package com.AirBnb.AirBnbClone.strategy;

import com.AirBnb.AirBnbClone.entities.Inventory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class UrgencyPriceStrategy implements PriceStrategy{
    private final PriceStrategy priceStrategy;
    @Override
    public BigDecimal calculatePrice(Inventory inventory) {
        BigDecimal price = priceStrategy.calculatePrice(inventory);
        LocalDate today = LocalDate.now();
        if(!inventory.getDate().isBefore(today) && inventory.getDate().isBefore(today.plusDays(7)))
            price.multiply(BigDecimal.valueOf(1.25));
        return price;
    }
}
