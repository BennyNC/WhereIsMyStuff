package fr.materiel.gestion.equipment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record EquipmentRequest(
        @NotBlank(message = "Le nom du matériel est obligatoire.") @Size(max = 150, message = "Le nom ne doit pas dépasser 150 caractères.") String name,
        @NotBlank(message = "La catégorie est obligatoire.") @Size(max = 100, message = "La catégorie ne doit pas dépasser 100 caractères.") String category,
        @NotBlank(message = "Le numéro de série est obligatoire.") @Size(max = 100, message = "Le numéro de série ne doit pas dépasser 100 caractères.") String serialNumber,
        @NotNull(message = "La quantité est obligatoire.") @PositiveOrZero(message = "La quantité doit être positive ou nulle.") Integer quantity,
        @NotNull(message = "Le seuil minimum est obligatoire.") @PositiveOrZero(message = "Le seuil minimum doit être positif ou nul.") Integer minimumQuantity,
        @NotNull(message = "Le statut est obligatoire.") EquipmentStatus status,
        @Size(max = 150, message = "L’emplacement ne doit pas dépasser 150 caractères.") String location,
        @Size(max = 1000, message = "La description ne doit pas dépasser 1 000 caractères.") String description
) {
    public void applyTo(Equipment equipment) {
        equipment.setName(name.trim());
        equipment.setCategory(category.trim());
        equipment.setSerialNumber(serialNumber.trim());
        equipment.setQuantity(quantity);
        equipment.setMinimumQuantity(minimumQuantity);
        equipment.setStatus(status);
        equipment.setLocation(location == null ? "" : location.trim());
        equipment.setDescription(description == null ? "" : description.trim());
    }
}
