package com.sw.cmc.domain.cooking;

import com.sw.cmc.common.advice.CmcException;

import java.util.Arrays;

/**
 * packageName    : com.sw.cmc.domain.cooking
 * fileName       : CookingListCondition
 * author         : dkstm
 * date           : 2025-06-27
 * description    :
 */
public enum CookingListCondition {
    LATEST(0),
    LEVEL(1);

    private final int value;

    CookingListCondition(int value) { this.value = value;}

    public static CookingListCondition of(int value) {
        return Arrays.stream(values())
                .filter(c -> c.value == value)
                .findFirst()
                .orElseThrow(() -> new CmcException("BATTLE010"));
    }
}
