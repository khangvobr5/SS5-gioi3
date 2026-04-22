package com.re.ss5.bai3.model;

import com.re.ss5.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {

    private List<Dish> dishes = new ArrayList<>();

    public AdminDishService() {
        dishes.add(new Dish(1, "Phở bò", 50000));
        dishes.add(new Dish(2, "Bún chả", 45000));
        dishes.add(new Dish(3, "Cơm tấm", 40000));
    }

    public List<Dish> getAll() {
        return dishes;
    }

    public Dish findById(int id) {
        return dishes.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }
}