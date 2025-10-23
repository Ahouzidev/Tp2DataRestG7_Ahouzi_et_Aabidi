package org.example.tp2_data_rest_g7;

import org.example.tp2_data_rest_g7.enums.Genre;
import org.example.tp2_data_rest_g7.model.Centre;
import org.example.tp2_data_rest_g7.model.Etudiant;
import org.example.tp2_data_rest_g7.repository.CentreRepository;
import org.example.tp2_data_rest_g7.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Tp2DataRestG7Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Tp2DataRestG7Application.class, args);
    }

    @Autowired
    EtudiantRepository etudiantRepository;

    @Autowired
    CentreRepository centreRepository;

    @Override
    public void run(String... args) throws Exception {

        Centre ct1=Centre.builder()
                .NomCentre("Emsi-Maarif")
                .Adresse("Casa")
                .build();
        centreRepository.save(ct1);

        Centre ct2=Centre.builder()
                .NomCentre("Emsi-centre")
                .Adresse("Casa")
                .build();
        centreRepository.save(ct2);


        Etudiant et1=Etudiant.builder()
                .nom("aabidi")
                .prenom("zohair")
                .genre(Genre.Homme)
                .centre(ct1)
                .build();
        etudiantRepository.save(et1);

        Etudiant et2=Etudiant.builder()
                .nom("sara")
                .prenom("aya")
                .genre(Genre.Femme)
                .centre(ct2)
                .build();
        etudiantRepository.save(et2);

        Etudiant et3=Etudiant.builder()
                .nom("Ahouzi")
                .prenom("hossam")
                .genre(Genre.Homme)
                .centre(ct1)
                .build();
        etudiantRepository.save(et3);

    }




}
