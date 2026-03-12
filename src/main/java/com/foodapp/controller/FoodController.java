package com.foodapp.controller;

import com.foodapp.model.Food;
import com.foodapp.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class FoodController {

    List<Food> foodMenu = new ArrayList<>();
    List<Order> orders = new ArrayList<>();

    public FoodController() {

        foodMenu.add(new Food(1, "Pizza", 200));
        foodMenu.add(new Food(2, "Burger", 150));
        foodMenu.add(new Food(3, "Pasta", 180));
    }

    @GetMapping("/foods")
    public List<Food> getFoods() {
        return foodMenu;
    }

    @PostMapping("/order")
    public String placeOrder(@RequestBody Order order) {

        orders.add(order);
        return "Order placed successfully";
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return orders;
    }

    // DELETE ORDER API
    @DeleteMapping("/order/{id}")
    public String deleteOrder(@PathVariable int id) {

        orders.removeIf(order -> order.getOrderId() == id);

        return "Order deleted";
    }

}
