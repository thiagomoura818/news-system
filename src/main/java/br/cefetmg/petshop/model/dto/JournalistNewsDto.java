package br.cefetmg.petshop.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JournalistNewsDto {
    private Long journalistId;
    private Long newsId;

    //private String papel;
    //private String contributionDate;
}
