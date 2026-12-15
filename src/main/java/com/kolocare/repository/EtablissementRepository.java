package com.kolocare.repository;
import com.kolocare.models.Etablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EtablissementRepository extends JpaRepository<Etablissement, Long> {
    List<Etablissement> findByStatutTrueOrderByNomAsc();
}
