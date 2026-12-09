package fr.materiel.gestion;

import fr.materiel.gestion.equipment.Equipment;
import fr.materiel.gestion.equipment.EquipmentRepository;
import fr.materiel.gestion.equipment.EquipmentStatus;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionMaterielApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionMaterielApplication.class, args);
    }

    @Bean
    CommandLineRunner seedEquipment(EquipmentRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Equipment("MacBook Pro 14 pouces", "Informatique", "INFO-001", 8, 2,
                        EquipmentStatus.AVAILABLE, "Salle informatique"));
                repository.save(new Equipment("Écran Dell 27 pouces", "Informatique", "INFO-002", 3, 2,
                        EquipmentStatus.AVAILABLE, "Bureau 204"));
                repository.save(new Equipment("Vidéoprojecteur Epson", "Audiovisuel", "AV-001", 2, 1,
                        EquipmentStatus.IN_USE, "Salle de réunion"));
                repository.save(new Equipment("Appareil photo Canon", "Audiovisuel", "AV-002", 1, 1,
                        EquipmentStatus.MAINTENANCE, "Atelier technique"));
                repository.save(new Equipment("Casque audio", "Accessoires", "ACC-001", 12, 3,
                        EquipmentStatus.AVAILABLE, "Stock central"));
            }
        };
    }
}
