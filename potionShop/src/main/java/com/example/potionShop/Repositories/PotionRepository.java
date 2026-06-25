package com.example.potionShop.Repositories;

import com.example.potionShop.models.Potion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PotionRepository extends JpaRepository<Potion, Integer> {
}
