package com.example.demo;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BorrowRequest(
    @NotBlank String borrowerName,
    @NotNull Long deviceId,
    @NotNull LocalDateTime borrowedAt,
    @NotNull LocalDateTime dueAt
){
}