package com.sw.cmc.application.port.in.cooking;

import com.sw.cmc.domain.cooking.CookingDomain;
import com.sw.cmc.domain.cooking.CookingListDomain;

/**
 * packageName    : com.sw.cmc.application.port.in.cooking
 * fileName       : CookingUseCase
 * author         : dkstm
 * date           : 2025-06-26
 * description    :
 */
public interface CookingUseCase {
    CookingListDomain selectCookingList(Integer condition, Integer page, Integer size, String keyword) throws Exception;

    CookingDomain selectCookingDetail(Long recipesId) throws Exception;

    CookingDomain createCookingRecipe(CookingDomain cookingDomain) throws Exception;

}
