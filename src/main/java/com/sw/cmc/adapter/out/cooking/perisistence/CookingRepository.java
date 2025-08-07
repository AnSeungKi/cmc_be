package com.sw.cmc.adapter.out.cooking.perisistence;

import com.sw.cmc.domain.cooking.CookingDomain;
import com.sw.cmc.domain.cooking.CookingRecipeStepVo;
import com.sw.cmc.entity.Ingredients;
import com.sw.cmc.entity.RecipeSteps;
import com.sw.cmc.entity.Recipes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * packageName    : com.sw.cmc.adapter.out.cooking.perisistence
 * fileName       : CookingRepository
 * author         : dkstm
 * date           : 2025-06-26
 * description    :
 */
@Repository
public interface CookingRepository extends JpaRepository<Recipes, Long>{
    Page<Recipes> findAllBy(Pageable pageable);


    Page<Recipes> findAllByOrderByCreatedAt(Pageable pageable, String keyword);
    Page<Recipes> findByTitleContainingIgnoreCaseOrderByCreatedAtDesc(String keyword, Pageable pageable);

    @Query("SELECT r FROM Recipes r WHERE (:keyword = '' OR LOWER(r.title) LIKE LOWER(CONCAT('%', :keyword, '%'))) ORDER BY r.createdAt DESC")
    Page<Recipes> searchByTitle(@Param("keyword") String keyword, Pageable pageable);




    Page<Recipes> findAllByOrderByCreatedAtDescLevelAsc(Pageable pageable, String keyword);

    Page<Recipes> findAllByTitleContainingIgnoreCaseOrderByCreatedAtDescLevelAsc(String keyword, Pageable pageable);



    @Query("SELECT r FROM Recipes r " +
            "WHERE (:keyword = '' OR LOWER(r.title) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "ORDER BY r.level DESC, r.createdAt DESC")
    Page<Recipes> searchByTitleWithSorting(@Param("keyword") String keyword, Pageable pageable);


    @Query("SELECT r, s FROM Recipes r LEFT JOIN RecipeSteps s ON r.recipesId = s.recipesId WHERE r.recipesId = :recipesId")
    Optional<CookingDomain> searchCookingDetail(@Param("recipesId") Long recipesId);

    Optional<Recipes> findByRecipesId(Long recipesId);

    @Query(" SELECT s FROM RecipeSteps s WHERE s.recipesId = :recipesId ORDER BY s.recipeStepsId ")
    List<RecipeSteps> searchStepList(@Param("recipesId") Long recipesId);

    @Query(" SELECT i FROM Ingredients i WHERE i.recipesId = :recipesId ORDER BY i.ingredientsId ASC ")
    List<Ingredients> searchIngredientList(@Param("recipesId") Long recipesId);

}
