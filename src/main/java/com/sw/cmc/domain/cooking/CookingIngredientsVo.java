package com.sw.cmc.domain.cooking;

import com.sw.cmc.entity.Ingredients;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * packageName    : com.sw.cmc.domain.cooking
 * fileName       : CookingIngredientsVo
 * author         : dkstm
 * date           : 2025-07-04
 * description    :
 */

@Getter
@Setter
@NoArgsConstructor
public class CookingIngredientsVo {
    private Long ingredientsId;
    private Long recipesId;
    private String name;
    private String amount;

    public CookingIngredientsVo(Ingredients ingredients) {
        this.ingredientsId = ingredients.getIngredientsId();
        this.recipesId = ingredients.getRecipesId();
        this.name = ingredients.getName();
        this.amount = ingredients.getAmount();
    }
}
