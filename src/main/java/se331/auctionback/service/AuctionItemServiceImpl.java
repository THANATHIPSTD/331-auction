package se331.auctionback.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import se331.auctionback.dao.AuctionItemDao;
import se331.auctionback.entity.AuctionItem;

@Service
@RequiredArgsConstructor
public class AuctionItemServiceImpl implements AuctionItemService {
    final AuctionItemDao dao;

    @Override
    public Integer getItemSize() { return dao.getItemSize(); }

    @Override
    public Page<AuctionItem> getItems(Integer pageSize, Integer page) {
        return dao.getItems(pageSize, page);
    }

    @Override
    public AuctionItem getItem(Long id) { return dao.getItem(id); }

    @Override
    public AuctionItem save(AuctionItem item) { return dao.save(item); }

    @Override
    public Page<AuctionItem> searchByDescription(String description, Pageable page) {
        return dao.searchByDescription(description, page);
    }

    @Override
    public Page<AuctionItem> searchByDescriptionOrType(String description, String type, Pageable page) {
        return dao.searchByDescriptionOrType(description, type, page);
    }

    @Override
    public Page<AuctionItem> searchByDescriptionAndType(String description, String type, Pageable page) {
        return dao.searchByDescriptionAndType(description, type, page);
    }

    @Override
    public Page<AuctionItem> findSuccessfulBidLessThan(Double value, Pageable page) {
        return dao.findSuccessfulBidLessThan(value, page);
    }
}
