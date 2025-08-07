package com.sw.cmc.adapter.in.cooking.web;

import com.sw.cmc.adapter.in.cooking.dto.CreateCookingRecipeReqDTO;
import com.sw.cmc.adapter.in.cooking.dto.CreateCookingResDTO;
import com.sw.cmc.adapter.in.cooking.dto.SelectCookingDetailResDTO;
import com.sw.cmc.adapter.in.cooking.dto.SelectCookingListResDTO;
import com.sw.cmc.application.port.in.cooking.CookingUseCase;
import com.sw.cmc.domain.cooking.CookingDomain;
import com.sw.cmc.domain.cooking.CookingIngredientsVo;
import com.sw.cmc.domain.cooking.CookingRecipeStepVo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * packageName    : com.sw.cmc.adapter.in.cooking.web
 * fileName       : CookingControllerImpl
 * author         : An Seung Gi
 * date           : 2025-06-26
 * description    :
 */

@RestController
@RequiredArgsConstructor
public class CookingControllerImpl implements CookingControllerApi {

    private final CookingUseCase cookingUseCase;
    private final ModelMapper modelMapper;


    @Override
    public ResponseEntity<SelectCookingListResDTO> selectCookingList(Integer condition, Integer page, Integer size, String keyword) throws Exception {
        // null 방지 처리
        if (keyword == null) {
            keyword = "";
        }
        return ResponseEntity.ok(modelMapper.map(cookingUseCase.selectCookingList(condition, page, size, keyword), SelectCookingListResDTO.class));
    }

    @Override
    public ResponseEntity<SelectCookingDetailResDTO> selectCookingDetail(Long receipeId) throws Exception {
        return ResponseEntity.ok(modelMapper.map(cookingUseCase.selectCookingDetail(receipeId), SelectCookingDetailResDTO.class));
    }

    @Override
    public ResponseEntity<CreateCookingResDTO> createCookingRecipe(CreateCookingRecipeReqDTO createCookingRecipeReqDTO) throws Exception {

        List<CookingRecipeStepVo> stepDomainList = createCookingRecipeReqDTO.getStepList()
                .stream()
                .map(stepDTO -> modelMapper.map(stepDTO, CookingRecipeStepVo.class))
                .toList();

        List<CookingIngredientsVo> ingredientDomainList = createCookingRecipeReqDTO.getIngredientList()
                .stream()
                .map(ingredientDTO -> modelMapper.map(ingredientDTO, CookingIngredientsVo.class))
                .collect(Collectors.toList());

        CookingDomain cookingDomain = CookingDomain.builder()
                .title(createCookingRecipeReqDTO.getTitle())
                .description(createCookingRecipeReqDTO.getDescription())
                .cookingTime(createCookingRecipeReqDTO.getCookingTime())
                .level(createCookingRecipeReqDTO.getLevel())
                .thumbnailUrl(createCookingRecipeReqDTO.getThumbnailUrl())
                .servings(createCookingRecipeReqDTO.getServings())
                .stepList(stepDomainList)
                .ingredientList(ingredientDomainList)
                .build();


        return ResponseEntity.ok(modelMapper.map(cookingUseCase.createCookingRecipe(cookingDomain), CreateCookingResDTO.class));
    }
}
