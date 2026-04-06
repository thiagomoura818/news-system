package br.cefetmg.petshop.model.dto;

import lombok.*;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class CommentaryDto {
    private Long id;
    private String name;
    private String email;
    private String message;
    private Long newsId;
    private Boolean approved;


}
