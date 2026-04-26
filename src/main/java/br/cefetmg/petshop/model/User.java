package br.cefetmg.petshop.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String login;

    @Column(nullable=false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name="access_level", nullable=false)
    private AccessLevel accessLevel;

}
