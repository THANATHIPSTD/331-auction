package se331.auctionback.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import se331.auctionback.entity.AuctionItem;
import se331.auctionback.entity.Bid;
import se331.auctionback.repository.AuctionItemRepository;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent> {
    final AuctionItemRepository itemRepo;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        itemRepo.saveAll(List.of(
                mk("iPhone 13 128GB", "Electronics", List.of(12000.0, 13200.0, 14500.0, 15000.0), 3),
                mk("Vintage Camera", "Collectible", List.of(3000.0, 3400.0, 3600.0), 2),
                mk("Road Bike", "Sport", List.of(8000.0, 8200.0, 8900.0, 9100.0), 3),
                mk("Gaming Chair", "Furniture", List.of(2500.0, 2700.0, 2900.0), null),
                mk("Air Purifier", "Home", List.of(1800.0, 2000.0, 2300.0, 2400.0), null)
        ));
    }

    private AuctionItem mk(String desc, String type, List<Double> amounts, Integer successIndex) {
        AuctionItem item = AuctionItem.builder()
                .description(desc)
                .type(type)
                .build();

        for (int i = 0; i < amounts.size(); i++) {
            Bid bid = Bid.builder()
                    .amount(amounts.get(i))
                    .datetime(LocalDateTime.now().minusDays(5 - i))
                    .item(item)
                    .build();
            item.addBid(bid);
        }

        if (successIndex != null) {
            item.setSuccessfulBid(item.getBids().get(successIndex)); // ให้ชนิดเป็น Bid
        }
        return item;
    }
}
