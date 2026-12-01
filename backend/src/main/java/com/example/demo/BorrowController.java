package com.example.demo;

import java.net.ResponseCache;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.BorrowRequest;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

@RestController
public class BorrowController {
    private final BorrowService borrowService;
    public BorrowController(BorrowService borrowService){
        this.borrowService = borrowService;
    }

    @GetMapping("/borrows")
    public List<Borrow> listBorrows(){
        return borrowService.listBorrows();
    }

    @PostMapping("/borrows")
    public ResponseEntity<Borrow> createBorrowBorrow(@Valid @RequestBody BorrowRequest request){
        Borrow created = borrowService.createBorrow(request);
        return ResponseEntity.status(201).body(created);
    }
}
