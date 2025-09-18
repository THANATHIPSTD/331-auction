package se331.auctionback.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Bid {
    @Id
    @GeneratedValue
    @EqualsAndHashCode.Exclude
    Long id;

    Double amount;
    LocalDateTime datetime;

    @ManyToOne
    @JoinColumn(name = "item_id")
    @JsonBackReference
    AuctionItem item;
}
