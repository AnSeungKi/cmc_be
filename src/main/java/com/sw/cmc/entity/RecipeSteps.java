package com.sw.cmc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * packageName    : com.sw.cmc.entity
 * fileName       : RecipeSteps
 * author         : dkstm
 * date           : 2025-06-30
 * description    :
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class RecipeSteps {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recipeStepsId;
    private Long recipesId;
    private Long stepOrder;
    private String description;
    private String imageUrl;
    @Column(name = "created_at", updatable = false, insertable = false)
    private String createdAt;
    @Column(name = "updated_at", insertable = false)
    private String updatedAt;

}
