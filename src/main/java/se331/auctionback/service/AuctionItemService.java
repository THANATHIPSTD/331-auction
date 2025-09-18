package se331.auctionback.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.auctionback.entity.AuctionItem;

public interface AuctionItemService {
    Page<AuctionItem> getItems(Integer pageSize, Integer page);
    AuctionItem getItem(Long id);
    AuctionItem save(AuctionItem item);

    Page<AuctionItem> searchByDescription(String description, Pageable pageable);
    Page<AuctionItem> searchByType(String type, Pageable pageable);
    Page<AuctionItem> searchByDescriptionAndType(String description, String type, Pageable pageable);
    Page<AuctionItem> findSuccessfulBidLessThan(Double max, Pageable pageable);
}
