package br.cefetmg.petshop.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "journalist_news")
public class JournalistNews {

    @EmbeddedId
    private JournalistNewsId journalistNewsId = new JournalistNewsId();

    @ManyToOne
    @MapsId("journalistId")
    @JoinColumn(name="journalist_id")
    @JsonIgnoreProperties("news")
    private Journalist journalist;

    @ManyToOne
    @MapsId("newsId")
    @JoinColumn(name="news_id")
    @JsonIgnoreProperties("journalist")
    private News news;

    /*
    @Enumerated(EnumType.STRING)
    private Papel papel;

    private LocalDateTime contributionDate;*/
}
