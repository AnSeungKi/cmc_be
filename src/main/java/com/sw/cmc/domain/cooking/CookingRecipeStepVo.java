package com.sw.cmc.domain.cooking;

import com.sw.cmc.entity.RecipeSteps;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CookingRecipeStepVo {
    private Long recipesId;
    private Long recipeStepsId;
    private Long stepOrder;
    private String description;
    private String imageUrl;

    public CookingRecipeStepVo(RecipeSteps entity) {
        this.recipesId = entity.getRecipesId();
        this.recipeStepsId = entity.getRecipeStepsId();
        this.stepOrder = entity.getStepOrder();
        this.description = entity.getDescription();
        this.imageUrl = entity.getImageUrl();
    }
}
