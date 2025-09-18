package se331.auctionback.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.auctionback.entity.AuctionItem;

public interface AuctionItemService {
    Integer getItemSize();
    Page<AuctionItem> getItems(Integer pageSize, Integer page);
    AuctionItem getItem(Long id);
    AuctionItem save(AuctionItem item);

    Page<AuctionItem> searchByDescription(String description, Pageable page);
    Page<AuctionItem> searchByDescriptionOrType(String description, String type, Pageable page);
    Page<AuctionItem> searchByDescriptionAndType(String description, String type, Pageable page);
    Page<AuctionItem> findSuccessfulBidLessThan(Double value, Pageable page);
}
