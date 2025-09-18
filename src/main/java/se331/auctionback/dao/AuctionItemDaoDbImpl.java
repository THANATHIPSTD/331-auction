package se331.auctionback.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;
import se331.auctionback.entity.AuctionItem;
import se331.auctionback.repository.AuctionItemRepository;

@Repository
@RequiredArgsConstructor
@Profile("db")
public class AuctionItemDaoDbImpl implements AuctionItemDao {
    final AuctionItemRepository auctionItemRepository;

    @Override
    public Integer getItemSize() {
        return Math.toIntExact(auctionItemRepository.count());
    }

    @Override
    public Page<AuctionItem> getItems(Integer pageSize, Integer page) {
        return auctionItemRepository.findAll(PageRequest.of(page - 1, pageSize, Sort.by("id").ascending()));
    }

    @Override
    public AuctionItem getItem(Long id) {
        return auctionItemRepository.findById(id).orElse(null);
    }

    @Override
    public AuctionItem save(AuctionItem item) {
        return auctionItemRepository.save(item);
    }

    @Override
    public Page<AuctionItem> searchByDescription(String description, Pageable page) {
        return auctionItemRepository.findByDescriptionContainingIgnoreCase(description, page);
    }

    @Override
    public Page<AuctionItem> searchByDescriptionOrType(String description, String type, Pageable page) {
        return auctionItemRepository.findByDescriptionContainingIgnoreCaseOrTypeIgnoreCase(description, type, page);
    }

    @Override
    public Page<AuctionItem> searchByDescriptionAndType(String description, String type, Pageable page) {
        return auctionItemRepository.findByDescriptionContainingIgnoreCaseAndTypeIgnoreCase(description, type, page);
    }

    @Override
    public Page<AuctionItem> findSuccessfulBidLessThan(Double value, Pageable page) {
        return auctionItemRepository.findBySuccessfulBid_AmountLessThan(value, page);
    }
}
