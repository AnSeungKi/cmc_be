package com.sw.cmc.application.service.cooking;

import com.sw.cmc.adapter.out.cooking.perisistence.CookingRepository;
import com.sw.cmc.adapter.out.cooking.perisistence.IngredientRepository;
import com.sw.cmc.adapter.out.cooking.perisistence.RecipeStepsRepository;
import com.sw.cmc.adapter.out.user.persistence.UserRepository;
import com.sw.cmc.application.port.in.cooking.CookingUseCase;
import com.sw.cmc.common.advice.CmcException;
import com.sw.cmc.common.util.UserUtil;
import com.sw.cmc.domain.cooking.*;
import com.sw.cmc.entity.Ingredients;
import com.sw.cmc.entity.RecipeSteps;
import com.sw.cmc.entity.Recipes;
import com.sw.cmc.entity.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.stream.Collectors;

/**
 * packageName    : com.sw.cmc.application.service.cooking
 * fileName       : CookingService
 * author         : dkstm
 * date           : 2025-06-26
 * description    :
 */

@Service
@RequiredArgsConstructor
public class CookingService implements CookingUseCase {

    private final CookingRepository cookingRepository;
    private final RecipeStepsRepository recipeStepsRepository;
    private final IngredientRepository ingredientRepository;
    private final ModelMapper modelMapper;
    private final UserUtil userUtil;
    private final UserRepository userRepository;
    @Override
    public CookingListDomain selectCookingList(Integer condition, Integer page, Integer size, String keyword) throws Exception {
        Pageable pageable = PageRequest.of(page, size);
//        Page<Recipes> res = cookingRepository.findAllBy(pageable);

        Page<Recipes> res = switch (CookingListCondition.of(condition)) {
            case LATEST -> cookingRepository.searchByTitle(keyword , pageable);
            case LEVEL -> cookingRepository.searchByTitleWithSorting(keyword , pageable);
        };


        List<CookingDomain> list = res.getContent().stream().map(e -> CookingDomain.builder()
                .recipesId(e.getRecipesId())
                .title(e.getTitle())
                .description(e.getDescription())
                .cookingTime(e.getCookingTime())
                .servings(e.getServings())
                .thumbnailUrl(e.getThumbnailUrl())
                .level(e.getLevel())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .userNum(e.getUser().getUserNum())
                .username(e.getUser().getUsername())
                .userImg(e.getUser().getProfileImg())
                .build()).toList();

        return CookingListDomain.builder()
                .pageNumber(res.getPageable().getPageNumber())
                .pageSize(res.getPageable().getPageSize())
                .totalPages(res.getTotalPages())
                .totalElements(res.getTotalElements())
                .cookingList(list)
                .build();
    }

    @Override
    public CookingDomain selectCookingDetail(Long recipesId) throws Exception {
        Recipes found = cookingRepository.findByRecipesId(recipesId).orElseThrow(() -> new CmcException("COOKING"));

        List<RecipeSteps> stepEntities  = cookingRepository.searchStepList(recipesId);
        List<Ingredients> IngredientEntities = cookingRepository.searchIngredientList(recipesId);

        List<CookingRecipeStepVo> stepList = stepEntities.stream()
                .map(CookingRecipeStepVo::new)
                .collect(Collectors.toList());

        List<CookingIngredientsVo> ingredientList = IngredientEntities.stream()
                .map(CookingIngredientsVo::new)
                .toList();

        return CookingDomain.builder()
                .recipesId(found.getRecipesId())
                .title(found.getTitle())
                .description(found.getDescription())
                .level(found.getLevel())
                .thumbnailUrl(found.getThumbnailUrl())
                .cookingTime(found.getCookingTime())
                .servings(found.getServings())
                .stepList(stepList)
                .ingredientList(ingredientList)
                .username(found.getUser().getUsername())
                .userImg(found.getUser().getProfileImg())
                .userNum(found.getUser().getUserNum())
                .createdAt(found.getCreatedAt())
                .updatedAt(found.getUpdatedAt())
                .build();
    }

    @Override
    @Transactional
    public CookingDomain createCookingRecipe(CookingDomain cookingDomain) throws Exception {

        // 저장을 3군데 테이블에 해줘야함
        // 1번 레시피
        // 2번 레시피 순선
        // 3번 재료
        Recipes savingRecipe = convertDomainToEntity(cookingDomain);
        Recipes saveRecipe = cookingRepository.save(savingRecipe);

        List<RecipeSteps> recipeSteps = cookingDomain.getStepList().stream()
                .map(stepDomain -> {
                    RecipeSteps stepEntity = new RecipeSteps();
                    stepEntity.setRecipesId(saveRecipe.getRecipesId());
                    stepEntity.setStepOrder(stepDomain.getStepOrder());
                    stepEntity.setDescription(stepDomain.getDescription());
                    stepEntity.setImageUrl(stepDomain.getImageUrl());
                    return stepEntity;
                }).collect(Collectors.toList());

        recipeStepsRepository.saveAll(recipeSteps);

        List<CookingIngredientsVo> ingredientVos = cookingDomain.getIngredientList();

        List<Ingredients> ingredients = ingredientVos.stream()
                .map(vo -> {
                    Ingredients ingredient = new Ingredients();
                    ingredient.setRecipesId(saveRecipe.getRecipesId()); // 연관관계
                    ingredient.setName(vo.getName());
                    ingredient.setAmount(vo.getAmount());
                    return ingredient;
                })
                .collect(Collectors.toList());

        ingredientRepository.saveAll(ingredients);

        return CookingDomain.builder()
                .recipesId(saveRecipe.getRecipesId())
                .build();
    }


    private Recipes convertDomainToEntity(CookingDomain cookingDomain) {
        Long userNum = userUtil.getAuthenticatedUserNum();

        User savingUser = userRepository.findById(userNum)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        Recipes saving = new Recipes();
        saving.setUser(savingUser); // ✅ 영속 상태 객체
        saving.setTitle(cookingDomain.getTitle());
        saving.setDescription(cookingDomain.getDescription());
        saving.setCookingTime(cookingDomain.getCookingTime());
        saving.setServings(cookingDomain.getServings());
        saving.setThumbnailUrl(cookingDomain.getThumbnailUrl());
        saving.setLevel(cookingDomain.getLevel());

        return saving;
    }

    private RecipeSteps convertRecipeStep(CookingDomain cookingDomain) {
        User savingUser = new User();
        savingUser.setUserNum(userUtil.getAuthenticatedUserNum());

        RecipeSteps saving = new RecipeSteps();
        saving.setRecipesId(cookingDomain.getRecipesId());
        return saving;
    }
}
