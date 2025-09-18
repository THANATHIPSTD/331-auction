package se331.auctionback.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class AuctionItem {
    @Id
    @GeneratedValue
    @EqualsAndHashCode.Exclude
    Long id;

    String description;
    String type;

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    List<Bid> bids = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "successful_bid_id")
    Bid successfulBid;

    public void addBid(Bid bid) {
        bids.add(bid);
        bid.setItem(this);
    }
}
