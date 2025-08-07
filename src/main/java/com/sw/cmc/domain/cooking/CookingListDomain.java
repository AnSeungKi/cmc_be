package com.sw.cmc.domain.cooking;

import com.sw.cmc.domain.battle.BattleDomain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * packageName    : com.sw.cmc.domain.cooking
 * fileName       : CookingListDomain
 * author         : dkstm
 * date           : 2025-06-26
 * description    :
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CookingListDomain {
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private List<CookingDomain> cookingList;
}
