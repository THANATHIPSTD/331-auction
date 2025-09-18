package se331.auctionback.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.auctionback.entity.AuctionItem;

public interface AuctionItemRepository extends JpaRepository<AuctionItem, Long> {

    Page<AuctionItem> findByDescriptionContainingIgnoreCase(String description, Pageable pageable);

    Page<AuctionItem> findByTypeContainingIgnoreCase(String type, Pageable pageable);

    Page<AuctionItem> findByDescriptionContainingIgnoreCaseAndTypeContainingIgnoreCase(
            String description, String type, Pageable pageable);

    Page<AuctionItem> findBySuccessfulBid_AmountLessThan(Double amount, Pageable pageable);
}
