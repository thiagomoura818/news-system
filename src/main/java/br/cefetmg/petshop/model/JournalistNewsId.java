package br.cefetmg.petshop.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class JournalistNewsId implements Serializable {

    @Column(name="journalist_id")
    private Long journalistId;

    @Column(name="news_id")
    private Long newsId;

}