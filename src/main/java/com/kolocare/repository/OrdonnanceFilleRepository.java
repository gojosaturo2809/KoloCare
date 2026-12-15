package com.kolocare.repository;
import com.kolocare.models.OrdonnanceFille;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrdonnanceFilleRepository extends JpaRepository<OrdonnanceFille, Long> {
    List<OrdonnanceFille> findByIdOrdonnanceOrderByIdOrdonnanceFilleAsc(Long ordonnanceId);
}
