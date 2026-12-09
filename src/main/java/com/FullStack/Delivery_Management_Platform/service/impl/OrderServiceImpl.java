package com.FullStack.Delivery_Management_Platform.service.impl;

import com.FullStack.Delivery_Management_Platform.dto.order.OrderRequestDTO;
import com.FullStack.Delivery_Management_Platform.dto.order.OrderResponseDTO;
import com.FullStack.Delivery_Management_Platform.entity.Order;
import com.FullStack.Delivery_Management_Platform.entity.OrderItem;
import com.FullStack.Delivery_Management_Platform.entity.Product;
import com.FullStack.Delivery_Management_Platform.entity.User;
import com.FullStack.Delivery_Management_Platform.entity.type.OrderStatus;
import com.FullStack.Delivery_Management_Platform.mapper.OrderMapper;
import com.FullStack.Delivery_Management_Platform.repository.OrderItemRepository;
import com.FullStack.Delivery_Management_Platform.repository.OrderRepository;
import com.FullStack.Delivery_Management_Platform.repository.ProductRepository;
import com.FullStack.Delivery_Management_Platform.repository.UserRepository;
import com.FullStack.Delivery_Management_Platform.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService
{
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    // PLACE ORDER (MAIN LOGIC)
    @Override
    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO request)
    {
        // 1. Validate User
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Fetch Products
        List<Long> productIds = request.getItems()
                .stream()
                .map(i -> i.getProductId())
                .toList();

        List<Product> products = productRepository.findAllById(productIds);

        if (products.size() != productIds.size())
        {
            throw new RuntimeException("Some products not found");
        }

        // 3. STOCK VALIDATION
        for (var item : request.getItems())
        {
            Product product = products.stream()
                    .filter(p -> p.getId().equals(item.getProductId()))
                    .findFirst()
                    .orElseThrow();

            if (product.getStock() < item.getQuantity())
            {
                throw new RuntimeException(
                        "Insufficient stock for product: " + product.getName()
                );
            }
        }

        // 4. CREATE ORDER USING MAPPER
        Order order = OrderMapper.toEntity(request, user, products);

        // 5. REDUCE STOCK
        for (OrderItem item : order.getItems())
        {
            Product product = item.getProduct();
            product.setStock(product.getStock() - item.getQuantity());
        }

        // 6. SAVE ORDER (Cascade saves items)
        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toDTO(savedOrder);
    }

    // GET ORDERS BY USER
    @Override
    public List<OrderResponseDTO> getOrdersByUser(Long userId)
    {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(OrderMapper::toDTO)
                .collect(Collectors.toList());
    }

    // GET ALL ORDERS (ADMIN)
    @Override
    public List<OrderResponseDTO> getAllOrders()
    {
        return orderRepository.findAll()
                .stream()
                .map(OrderMapper::toDTO)
                .collect(Collectors.toList());
    }

    // UPDATE ORDER STATUS
    @Override
    @Transactional
    public OrderResponseDTO updateOrderStatus(Long orderId, OrderStatus status)
    {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        return OrderMapper.toDTO(order);
    }

    // CANCEL ORDER (WITH STOCK ROLLBACK)
    @Override
    @Transactional
    public void cancelOrder(Long orderId)
    {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == OrderStatus.DELIVERED)
        {
            throw new RuntimeException("Cannot cancel delivered order");
        }

        // Restore stock
        for (OrderItem item : order.getItems())
        {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
        }

        order.setStatus(OrderStatus.CANCELLED);
    }
}
