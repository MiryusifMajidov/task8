package com.microservice.order_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {

    @NotNull(message = "mehsul id-si boş ola bilmez")
    private Long productId;

    @Min(value = 1, message = "Miqdar en az 1 olmalidir")
    private int quantity;
}