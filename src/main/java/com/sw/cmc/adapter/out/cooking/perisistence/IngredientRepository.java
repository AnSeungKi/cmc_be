package com.sw.cmc.adapter.out.cooking.perisistence;

import com.sw.cmc.entity.Ingredients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * packageName    : com.sw.cmc.adapter.out.cooking.perisistence
 * fileName       : IngredientRepository
 * author         : dkstm
 * date           : 2025-07-14
 * description    :
 */
@Repository
public interface IngredientRepository extends JpaRepository<Ingredients, Long> {
}
