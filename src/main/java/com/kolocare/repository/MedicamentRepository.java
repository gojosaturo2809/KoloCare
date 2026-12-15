package com.kolocare.repository;
import com.kolocare.models.Medicament;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MedicamentRepository extends JpaRepository<Medicament, Long> {
    List<Medicament> findByStatutTrueOrderByNomAsc();
}
