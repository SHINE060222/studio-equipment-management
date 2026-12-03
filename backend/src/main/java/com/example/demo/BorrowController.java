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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "借用", description = "设备借用相关接口")
public class BorrowController {
    private final BorrowService borrowService;
    public BorrowController(BorrowService borrowService){
        this.borrowService = borrowService;
    }

    @Operation(summary = "借用列表", description = "查询全部借用记录")
    @GetMapping("/borrows")
    public List<Borrow> listBorrows(){
        return borrowService.listBorrows();
    }

    @Operation(summary = "创建借用", description = "借出设备并写入借用记录，成功返回 201")
    @PostMapping("/borrows")
    public ResponseEntity<Borrow> createBorrowBorrow(@Valid @RequestBody BorrowRequest request){
        Borrow created = borrowService.createBorrow(request);
        return ResponseEntity.status(201).body(created);
    }
}
