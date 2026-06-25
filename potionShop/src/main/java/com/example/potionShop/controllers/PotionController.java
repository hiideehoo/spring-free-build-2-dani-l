package com.example.potionShop.controllers;

import com.example.potionShop.Repositories.PotionRepository;
import com.example.potionShop.models.Potion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/potions")
public class PotionController {

    @Autowired
    private PotionRepository potionRepository;

    private final List<Potion> potions = List.of(
        new Potion("Keep Asleep", "aid", 50),
        new Potion("Calves of Steel", "buff", 30),
        new Potion("Anthrax", "poison", 100)
    );

    @GetMapping
    public List<Potion> getPotions() {
        return potions;
    }
}
