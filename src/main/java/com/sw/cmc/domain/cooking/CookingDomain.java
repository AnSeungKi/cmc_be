package com.sw.cmc.domain.cooking;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * packageName    : com.sw.cmc.domain.cooking
 * fileName       : CookingDomain
 * author         : dkstm
 * date           : 2025-06-26
 * description    :
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CookingDomain {
    private Long recipesId;
    private String title;
    private String description;
    private Long cookingTime;
    private Long servings;
    private String thumbnailUrl;
    private Long level;
    private Long recipeStepsId;
    private Long stepOrder;
    private String imageUrl;
    private Long userNum;
    private String username;
    private String userImg;
    private String createdAt;
    private String updatedAt;
    private List<CookingRecipeStepVo> stepList;
    private List<CookingIngredientsVo> ingredientList;

}
