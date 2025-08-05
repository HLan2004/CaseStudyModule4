package org.example.cinemamanagement.service;

import org.example.cinemamanagement.model.Promotion;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromotionService {
    List<Promotion> getAllPromotions();

    Optional<Promotion> getPromotionById(Long id);

    void addPromotion(Promotion promotion);

    void deletePromotion(Long id);

    List<Promotion> searchPromotions(Double discount, LocalDate startDate, LocalDate endDate);
}
