package br.cefetmg.petshop.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NewsDto {
    private Long id;
    private String title;
    private Long categoryId;
    private String content;
    private List<Long> journalists;
}
