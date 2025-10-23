package org.example.tp2_data_rest_g7.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "Clubs")
public class Centre {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="nom_centre", nullable=false)
    private String NomCentre;

    @Column(name="Adresse_centre", nullable=false)
    private String Adresse;

    @OneToMany(mappedBy = "centre")
    private List<Etudiant> etudiants;


}
