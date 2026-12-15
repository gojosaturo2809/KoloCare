package com.kolocare.repository;
import com.kolocare.models.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findAllByOrderByDateConsultationDesc();
    List<Consultation> findByIdPatientOrderByDateConsultationDesc(Long patientId);
}
