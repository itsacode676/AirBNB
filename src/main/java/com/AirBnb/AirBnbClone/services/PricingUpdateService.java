package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.HotelMinPrice;
import com.AirBnb.AirBnbClone.entities.Inventory;
import com.AirBnb.AirBnbClone.repositories.HotelMinPriceRepository;
import com.AirBnb.AirBnbClone.repositories.HotelRepository;
import com.AirBnb.AirBnbClone.repositories.InventoryRepository;
import com.AirBnb.AirBnbClone.strategy.PriceStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PricingUpdateService {
    final private InventoryRepository inventoryRepository;
    final private HotelMinPriceRepository hotelMinPriceRepository;
    final private HotelRepository hotelRepository;

    final private PriceStrategy priceStrategy;

    @Scheduled(cron = "0 0 * * * *")
    void updateFuturePrices(){
        int page = 0;
        int batchSize = 100;
        while(true){
            Page<Hotel> hotels = hotelRepository.findAll(PageRequest.of(page,batchSize));
            if(hotels.isEmpty())
                break;
            List<Hotel> allHotels = hotels.getContent(); // this returns list of hotels
            allHotels.forEach(hotel -> updateHotelPrices(hotel));
            page+=1;
        }
    }

    void updateHotelPrices(Hotel hotel){
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now().plusYears(1);
        List<Inventory> inventories = inventoryRepository.findAllByHotelAndDateBetween(hotel,startDate,endDate);
        // This update the accurate price for each the inventory in of all hotels for 1 year
        updateInventoryPrices(inventories);
        // We need to update the minimum price for each Day for one year depending on inventory
        updateHotelMinPrice(inventories , startDate , endDate , hotel);
    }

    void updateInventoryPrices( List<Inventory> inventories){
        inventories.forEach(
                inventory -> {
                    BigDecimal dynamicPrice = priceStrategy.calculatePrice(inventory);
                    inventory.setPrice(dynamicPrice);
                }
        );
        inventoryRepository.saveAll(inventories);
    }

    // Get minimum price per date across all room inventories for listing
    void updateHotelMinPrice(List<Inventory> inventories, LocalDate startDate, LocalDate endDate , Hotel hotel){
        // For each date, multiple room inventories may exist.
        // This computes the minimum price per date to show the cheapest option in listings.
        // Maps each date to its minimum price.

        Map<LocalDate , BigDecimal> dailyMinPrices = inventories.stream().collect(Collectors.groupingBy(
                Inventory::getDate,
                Collectors.mapping(Inventory::getPrice,Collectors.minBy(Comparator.naturalOrder()))
        )).entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey,e -> e.getValue().orElse(BigDecimal.ZERO)));


        // For-Loop version for same code for understanding
//        Map<LocalDate , BigDecimal> dailyMinPrices = new HashMap<>();
//        for(Inventory inventory : inventories){
//            if(!dailyMinPrices.containsKey(inventory.getDate())){
//                dailyMinPrices.put(inventory.getDate(),inventory.getPrice());
//            }
//            else {
//                BigDecimal currPrice = dailyMinPrices.get(inventory.getDate());
//                if(currPrice.compareTo(inventory.getPrice())>0){
//                    dailyMinPrices.put(inventory.getDate(),inventory.getPrice());
//                }
//            }
//        }



        List<HotelMinPrice> hotelMinPrices = new ArrayList<>();
        dailyMinPrices.forEach(((date, price) ->{
            HotelMinPrice hotelMinPrice = hotelMinPriceRepository.findByHotelAndDate(hotel,date)
                    .orElse(new HotelMinPrice(hotel,date));
            hotelMinPrice.setPrice(price);
            hotelMinPrices.add(hotelMinPrice);
        } ));

        hotelMinPriceRepository.saveAll(hotelMinPrices);



    }

}
