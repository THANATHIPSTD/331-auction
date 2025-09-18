package se331.auctionback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.auctionback.entity.Bid;

public interface BidRepository extends JpaRepository<Bid, Long> {}
