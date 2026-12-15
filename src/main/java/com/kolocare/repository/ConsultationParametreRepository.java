package com.kolocare.repository;
import com.kolocare.models.ConsultationParametre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ConsultationParametreRepository extends JpaRepository<ConsultationParametre, Long> {
    List<ConsultationParametre> findByIdConsultationOrderByDateMesureAsc(Long consultationId);
}
