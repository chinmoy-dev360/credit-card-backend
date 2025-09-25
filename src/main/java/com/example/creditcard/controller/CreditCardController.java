package com.example.creditcard.controller;

import com.example.creditcard.dto.CreditCardRequest;
import com.example.creditcard.model.CreditCard;
import com.example.creditcard.service.CreditCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CreditCardController {

    private final CreditCardService creditCardService;

    @PostMapping
    public ResponseEntity<CreditCard> addCard(@Valid @RequestBody CreditCardRequest request) {
        CreditCard card = creditCardService.addCard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(card);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreditCard> getCard(@PathVariable Long id) {
        return ResponseEntity.ok(creditCardService.getCard(id));
    }

    @GetMapping
    public ResponseEntity<Page<CreditCard>> listCards(Pageable pageable) {
        return ResponseEntity.ok(creditCardService.listCards(pageable));
    }

    @GetMapping("/{id}/limit")
    public ResponseEntity<Map<String, Double>> getCardLimit(@PathVariable Long id) {
        return ResponseEntity.ok(creditCardService.getCardLimit(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        creditCardService.deleteCard(id);
        return ResponseEntity.noContent().build();
    }
}
