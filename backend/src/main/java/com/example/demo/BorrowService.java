package com.example.demo;

import java.util.List;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.example.demo.BorrowRequest;

@Service
public class BorrowService {
    private final BorrowRepository borrowRepository;
    private final DeviceRepository deviceRepository;

    public BorrowService(BorrowRepository borrowRepository,
                         DeviceRepository deviceRepository) {
        this.borrowRepository = borrowRepository;
        this.deviceRepository = deviceRepository;
    }

    public List<Borrow> listBorrows(){
        return borrowRepository.findAll();
    }

    @Transactional
    public Borrow createBorrow(BorrowRequest request){
        Device device = deviceRepository.findById(request.deviceId())
        .orElseThrow(() -> new RuntimeException("device not found"));

        device.setStatus("borrowed");
        deviceRepository.save(device);

        Borrow borrow = new Borrow(
            request.borrowerName(),
            request.deviceId(),
            request.borrowedAt(),
            request.dueAt(),
            "borrowed"
        );
        // Borrow saved = borrowRepository.save(borrow);  // 第一步：成功
        // throw new RuntimeException("模拟：改设备状态失败"); // 第二步：故意失败
        return borrowRepository.save(borrow);
    }
}