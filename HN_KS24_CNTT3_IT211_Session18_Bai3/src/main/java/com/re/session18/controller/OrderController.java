package com.re.session18.controller;

import com.re.session18.model.dto.request.OrderRequestDTO;
import com.re.session18.model.dto.response.ApiDataResponse;
import com.re.session18.model.entity.Order;
import com.re.session18.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('USER', 'CUSTOMER') or hasAnyRole('USER', 'CUSTOMER')")
    public ResponseEntity<ApiDataResponse<Order>> createOrder(@RequestBody OrderRequestDTO orderRequest, Authentication authentication) {
        String email = authentication.getName();
        Order newOrder = orderService.createOrder(orderRequest, email);

        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Tạo mới đơn hàng thành công",
                newOrder,
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyAuthority('USER', 'CUSTOMER') or hasAnyRole('USER', 'CUSTOMER')")
    public ResponseEntity<ApiDataResponse<List<Order>>> getMyOrderHistory(Authentication authentication) {
        String email = authentication.getName();
        List<Order> myOrders = orderService.getMyOrderHistory(email);

        return ResponseEntity.ok(new ApiDataResponse<>(
                true,
                "Lấy lịch sử đơn hàng thành công",
                myOrders,
                null,
                HttpStatus.OK
        ));
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'STAFF') or hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiDataResponse<List<Order>>> getAllOrders() {
        List<Order> allOrders = orderService.getAllOrders();

        return ResponseEntity.ok(new ApiDataResponse<>(
                true,
                "Lấy danh sách toàn bộ đơn hàng thành công",
                allOrders,
                null,
                HttpStatus.OK
        ));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyAuthority('STAFF', 'ADMIN') or hasAnyRole('STAFF', 'ADMIN')")
    public ResponseEntity<ApiDataResponse<Order>> updateOrderStatus(@PathVariable Long id, @RequestBody Map<String, String> statusRequest) {
        String status = statusRequest.get("status");
        Order updatedOrder = orderService.updateOrderStatus(id, status);

        return ResponseEntity.ok(new ApiDataResponse<>(
                true,
                "Cập nhật trạng thái đơn hàng thành công",
                updatedOrder,
                null,
                HttpStatus.OK
        ));
    }
}