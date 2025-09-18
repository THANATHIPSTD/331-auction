package se331.auctionback.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
    @JsonManagedReference
    List<Bid> bids = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "successful_bid_id")
    @JsonIdentityReference(alwaysAsId = true)
    Bid successfulBid;

    public void addBid(Bid bid) {
        bids.add(bid);
        bid.setItem(this);
    }
}
