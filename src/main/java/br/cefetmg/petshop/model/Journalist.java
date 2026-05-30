package br.cefetmg.petshop.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import br.cefetmg.petshop.model.security.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "journalist")
public class Journalist {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 100, nullable = false, unique=false)
    private String name;

    @Column(name="email", length=100, nullable = false, unique=false)
    private String email;

    @OneToOne
    @JoinColumn(name = "usuario_id", unique = true)
    private Usuario usuario;

    @OneToMany(mappedBy="journalist")
    @JsonIgnore
    @Builder.Default
    private List<JournalistNews> journalistNews = new ArrayList<>();
}
