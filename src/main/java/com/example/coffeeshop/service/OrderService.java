package com.example.coffeeshop.service;

import com.example.coffeeshop.model.entity.Order;
import com.example.coffeeshop.model.service.OrderServiceModel;
import com.example.coffeeshop.model.view.OrderViewModel;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface OrderService {
    void addOrder(OrderServiceModel orderServiceModel);

    List<OrderViewModel> findAllByOrderByPriceDesc();

    void readyOrder(Long id);
}
