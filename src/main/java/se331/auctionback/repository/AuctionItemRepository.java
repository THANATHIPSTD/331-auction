package se331.auctionback.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.auctionback.entity.AuctionItem;

public interface AuctionItemRepository extends JpaRepository<AuctionItem, Long> {
    Page<AuctionItem> findByDescriptionContainingIgnoreCase(String description, Pageable page);
    Page<AuctionItem> findByDescriptionContainingIgnoreCaseOrTypeIgnoreCase(String description, String type, Pageable page);
    Page<AuctionItem> findByDescriptionContainingIgnoreCaseAndTypeIgnoreCase(String description, String type, Pageable page);

    //  3.3
    Page<AuctionItem> findBySuccessfulBid_AmountLessThan(Double value, Pageable page);
}