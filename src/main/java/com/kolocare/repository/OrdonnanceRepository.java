package com.kolocare.repository;
import com.kolocare.models.Ordonnance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrdonnanceRepository extends JpaRepository<Ordonnance, Long> {
    List<Ordonnance> findByIdConsultationOrderByDateCreationDesc(Long consultationId);
}
