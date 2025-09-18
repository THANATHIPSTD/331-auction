package se331.auctionback.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import se331.auctionback.entity.AuctionItem;
import se331.auctionback.repository.AuctionItemRepository;

@Service
@RequiredArgsConstructor
public class AuctionItemServiceImpl implements AuctionItemService {
    private final AuctionItemRepository repo;

    @Override
    public Page<AuctionItem> getItems(Integer pageSize, Integer page) {
        return repo.findAll(PageRequest.of(page - 1, pageSize));
    }

    @Override
    public AuctionItem getItem(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public AuctionItem save(AuctionItem item) {
        return repo.save(item);
    }

    @Override
    public Page<AuctionItem> searchByDescription(String description, Pageable pageable) {
        return repo.findByDescriptionContainingIgnoreCase(description, pageable);
    }

    @Override
    public Page<AuctionItem> searchByType(String type, Pageable pageable) {        // ✅ ใหม่
        return repo.findByTypeContainingIgnoreCase(type, pageable);
    }

    @Override
    public Page<AuctionItem> searchByDescriptionAndType(String description, String type, Pageable pageable) {
        return repo.findByDescriptionContainingIgnoreCaseAndTypeContainingIgnoreCase(description, type, pageable);
    }

    @Override
    public Page<AuctionItem> findSuccessfulBidLessThan(Double max, Pageable pageable) {
        return repo.findBySuccessfulBid_AmountLessThan(max, pageable);
    }
}
