package br.cefetmg.petshop.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "disciplina")
public class News {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="title", nullable = false, length = 255)
    private String title;

    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

    @OneToMany(mappedBy="news")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<JournalistNews> journalistNews = new ArrayList<>();

    @Lob
    private String content;

    @Temporal(TemporalType.TIME)
    private Date publicationTime;

    @JsonIgnoreProperties("disciplina")
    public List<Journalist> getJournalists() {
        if (journalistNews == null) return List.of();

        return journalistNews.stream()
                .map(JournalistNews::getJournalist)
                .toList();
    }
}
