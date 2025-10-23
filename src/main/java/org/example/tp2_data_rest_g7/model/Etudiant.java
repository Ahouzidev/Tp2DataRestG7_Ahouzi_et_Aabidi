package org.example.tp2_data_rest_g7.model;

import jakarta.persistence.*;
import lombok.*;
import org.example.tp2_data_rest_g7.enums.Genre;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder


@Table(name="etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;
    @Column(name="nom_etudiant", nullable=false)
    String nom;
    @Column(name="prenom_etudiant")
    String prenom;
    @Enumerated(EnumType.STRING)
    Genre genre;

    @ManyToOne
    @JoinColumn(name = "centre_id")
    private Centre centre;

}
