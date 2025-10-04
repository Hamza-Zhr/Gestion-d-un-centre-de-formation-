package zhr.hamza.Centre_formation.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import zhr.hamza.Centre_formation.Entities.Formation;

import java.time.LocalDate;
import java.util.List;


public interface FormationRepository extends JpaRepository<Formation,Long> {

    // List<Formation> findByCategorieAndVilleAndDateDebutAfter(String categorie, String ville, LocalDate dateDebut);

     @Query("SELECT f FROM Formation f WHERE "
             + "(:categorie IS NULL OR f.categorie = :categorie) AND "
             + "(:ville IS NULL OR f.ville = :ville) AND "
             + "(:dateDebut IS NULL OR f.dateDebut >= :dateDebut)")
     List<Formation> findByFiltres(@Param("categorie") String categorie,
                                   @Param("ville") String ville,
                                   @Param("dateDebut") LocalDate dateDebut);
}
