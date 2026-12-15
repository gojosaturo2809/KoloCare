package com.kolocare.repository;
import com.kolocare.models.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MedecinRepository extends JpaRepository<Medecin, Long> {
    List<Medecin> findByStatutTrueOrderByNomAsc();
}
