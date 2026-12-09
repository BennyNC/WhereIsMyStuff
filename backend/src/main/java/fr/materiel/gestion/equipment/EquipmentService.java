package fr.materiel.gestion.equipment;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EquipmentService {

    private final EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Equipment> findAll(String query, EquipmentStatus status) {
        return repository.search(query == null ? null : query.trim(), status);
    }

    @Transactional(readOnly = true)
    public Equipment findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EquipmentNotFoundException(id));
    }

    public Equipment create(EquipmentRequest request) {
        Equipment equipment = new Equipment("", "", "", 0, 0, EquipmentStatus.AVAILABLE, "");
        request.applyTo(equipment);
        return repository.save(equipment);
    }

    public Equipment update(Long id, EquipmentRequest request) {
        Equipment equipment = findById(id);
        request.applyTo(equipment);
        return repository.save(equipment);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
