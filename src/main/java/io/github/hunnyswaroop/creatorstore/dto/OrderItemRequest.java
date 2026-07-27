package io.github.hunnyswaroop.creatorstore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

//This Class is representing a simplified version of OrderItem Class, we need this bcoz when the user is making request they are going to just pass the orderItem request inside bigger order object.


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

    @NotEmpty(message = "Product Id is Required")
    private Long productId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be atleast 1")
    private Integer quantity;
}
