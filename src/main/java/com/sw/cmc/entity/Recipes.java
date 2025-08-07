package com.sw.cmc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * packageName    : com.sw.cmc.entity
 * fileName       : Recipes
 * author         : dkstm
 * date           : 2025-06-26
 * description    :
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Recipes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recipesId;
    private String title;
    private String description;
    private Long cookingTime;
    private Long servings;
    private String thumbnailUrl;
    private Long level;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_num", referencedColumnName = "userNum", nullable = false)
    private User user;
    @Column(name = "created_at", updatable = false, insertable = false)
    private String createdAt;
    @Column(name = "updated_at", insertable = false)
    private String updatedAt;

}
