package se331.auctionback.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import se331.auctionback.entity.AuctionItem;
import se331.auctionback.service.AuctionItemService;

@RestController
@RequiredArgsConstructor
public class AuctionItemController {
    private final AuctionItemService service;

    @GetMapping("/auctionitems")
    public ResponseEntity<?> getItems(
            @RequestParam(value = "_limit", required = false) Integer perPage,
            @RequestParam(value = "_page", required = false) Integer page,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "maxSuccessfulBid", required = false) Double maxSuccessfulBid
    ) {
        perPage = perPage == null ? 5 : perPage;
        page    = page    == null ? 1 : page;

        Page<AuctionItem> out;

        if (maxSuccessfulBid != null) {
            out = service.findSuccessfulBidLessThan(maxSuccessfulBid, PageRequest.of(page - 1, perPage));
        } else if (description != null && type != null) {
            out = service.searchByDescriptionAndType(description, type, PageRequest.of(page - 1, perPage));
        } else if (description != null) {
            out = service.searchByDescription(description, PageRequest.of(page - 1, perPage));
        } else if (type != null) {
            // ✅ กรณีค้นหาเฉพาะ type ให้เรียกเมธอด type-only
            out = service.searchByType(type, PageRequest.of(page - 1, perPage));
        } else {
            out = service.getItems(perPage, page);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-total-count", String.valueOf(out.getTotalElements()));
        return new ResponseEntity<>(out.getContent(), headers, HttpStatus.OK);
    }

    @GetMapping("/auctionitems/{id}")
    public ResponseEntity<?> getItem(@PathVariable Long id) {
        AuctionItem item = service.getItem(id);
        return item == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(item);
    }

    @PostMapping("/auctionitems")
    public ResponseEntity<?> addItem(@RequestBody AuctionItem item) {
        return ResponseEntity.ok(service.save(item));
    }

    // (จะเก็บ endpoint แยกไว้ก็ได้ ถ้าใช้อยู่ใน Postman)
    @GetMapping("/auctionitems/under")
    public ResponseEntity<?> getUnder(
            @RequestParam double max,
            @RequestParam(name = "_page", defaultValue = "1") int pageNum,
            @RequestParam(name = "_limit", defaultValue = "5") int size) {
        Page<AuctionItem> out = service.findSuccessfulBidLessThan(max, PageRequest.of(pageNum - 1, size));
        return ResponseEntity.ok()
                .header("x-total-count", String.valueOf(out.getTotalElements()))
                .body(out.getContent());
    }
}
