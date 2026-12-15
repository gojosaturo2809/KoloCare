package com.kolocare.repository;
import com.kolocare.models.Parametre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ParametreRepository extends JpaRepository<Parametre, Long> {
    List<Parametre> findByStatutTrueOrderByNomAsc();
}
