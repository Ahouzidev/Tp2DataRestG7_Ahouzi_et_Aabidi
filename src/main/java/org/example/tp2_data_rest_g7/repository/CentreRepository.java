package org.example.tp2_data_rest_g7.repository;

import org.example.tp2_data_rest_g7.model.Centre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CentreRepository extends JpaRepository<Centre, Long> {
}
