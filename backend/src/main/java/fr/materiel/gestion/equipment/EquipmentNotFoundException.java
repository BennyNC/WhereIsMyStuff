package fr.materiel.gestion.equipment;

public class EquipmentNotFoundException extends RuntimeException {
    public EquipmentNotFoundException(Long id) {
        super("Le matériel #" + id + " est introuvable.");
    }
}
