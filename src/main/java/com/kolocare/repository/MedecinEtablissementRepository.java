package com.kolocare.repository;
import com.kolocare.models.MedecinEtablissement;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
public interface MedecinEtablissementRepository extends JpaRepository<MedecinEtablissement, Long> {
    @Query("select count(a) > 0 from MedecinEtablissement a where a.idMedecin = :medecin and a.idEtablissement = :etablissement and a.statut = true and a.dateDebut <= :jour and (a.dateFin is null or a.dateFin >= :jour)")
    boolean existsValidAssignment(@Param("medecin") Long medecin, @Param("etablissement") Long etablissement, @Param("jour") LocalDate jour);
}
