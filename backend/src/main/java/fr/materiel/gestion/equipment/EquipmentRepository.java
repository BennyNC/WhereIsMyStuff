package fr.materiel.gestion.equipment;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    @Query("""
            SELECT e FROM Equipment e
            WHERE (:query IS NULL OR :query = ''
                OR LOWER(e.name) LIKE LOWER(CONCAT('%', :query, '%'))
                OR LOWER(e.category) LIKE LOWER(CONCAT('%', :query, '%'))
                OR LOWER(e.serialNumber) LIKE LOWER(CONCAT('%', :query, '%'))
                OR LOWER(e.location) LIKE LOWER(CONCAT('%', :query, '%')))
              AND (:status IS NULL OR e.status = :status)
            ORDER BY e.createdAt DESC
            """)
    List<Equipment> search(@Param("query") String query, @Param("status") EquipmentStatus status);
}
