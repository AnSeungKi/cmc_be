package com.sw.cmc.adapter.out.cooking.perisistence;

import com.sw.cmc.entity.RecipeSteps;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * packageName    : com.sw.cmc.adapter.out.cooking.perisistence
 * fileName       : RecipeStepsRepository
 * author         : dkstm
 * date           : 2025-07-14
 * description    :
 */

@Repository
public interface RecipeStepsRepository extends JpaRepository<RecipeSteps, Long> {
}
