package org.example.cinemamanagement.controller;

import org.example.cinemamanagement.model.Promotion;
import org.example.cinemamanagement.service.PromotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private PromotionService promotionService;

    @GetMapping
    public String listPromotions(Model model) {
        List<Promotion> promotions = promotionService.getAllPromotions();
        model.addAttribute("promotions", promotions);
        return "views/promotion-user";
    }

    @GetMapping("/search")
    public String searchPromotions(@RequestParam(required = false) Double discount,
                                   @RequestParam(required = false) LocalDate startDate,
                                   @RequestParam(required = false) LocalDate endDate,
                                   Model model) {
        List<Promotion> promotions = promotionService.searchPromotions(discount, startDate, endDate);
        model.addAttribute("promotions", promotions);
        return "views/promotion-user";
    }


}
