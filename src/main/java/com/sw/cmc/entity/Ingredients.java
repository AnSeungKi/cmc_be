package com.sw.cmc.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * packageName    : com.sw.cmc.entity
 * fileName       : Ingredients
 * author         : dkstm
 * date           : 2025-07-04
 * description    :
 */

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Ingredients {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ingredientsId;
    private Long recipesId;
    private String name;
    private String amount;
    @Column(name = "created_at", updatable = false, insertable = false)
    private String createdAt;
    @Column(name = "updated_at", insertable = false)
    private String updatedAt;
}
