package com.re.ss5.bai3.controller;


import com.re.ss5.bai3.model.AdminDishService;
import com.re.ss5.common.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    @Autowired
    private AdminDishService service;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("dishes", service.getAll());
        return "bai3/dish-list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model, RedirectAttributes redirectAttributes) {

        Dish dish = service.findById(id);

        if (dish == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/list";
        }

        model.addAttribute("dish", dish);
        return "bai3/edit-dish";
    }
}