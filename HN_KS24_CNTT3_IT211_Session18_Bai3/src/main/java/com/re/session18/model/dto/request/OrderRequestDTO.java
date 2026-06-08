package com.re.session18.model.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequestDTO {
    private List<CartItemDTO> items;
}