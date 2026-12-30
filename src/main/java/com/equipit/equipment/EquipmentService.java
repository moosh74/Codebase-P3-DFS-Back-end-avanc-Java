package com.equipit.equipment;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EquipmentService {
    private final EquipmentRepository repository;

    public EquipmentService(EquipmentRepository repository) {
        this.repository = repository;
    }

    public List<Equipment> findAll() {
        return repository.findAll();
    }

    public Equipment borrowEquipment(Long id, String firstName, String lastName) {
        Equipment equipment = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found: " + id));

        if (!equipment.isAvailable()) {
            throw new IllegalStateException("Equipment is already borrowed");
        }

        equipment.setAvailable(false);
        equipment.setBorrowerFirstName(firstName);
        equipment.setBorrowerLastName(lastName);
        equipment.setBorrowedAt(LocalDate.now());

        return repository.save(equipment);
    }

    public Equipment returnEquipment(Long id) {
        Equipment equipment = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found: " + id));

        if (equipment.isAvailable()) {
            throw new IllegalStateException("Equipment is already available");
        }

        equipment.setAvailable(true);
        equipment.setBorrowerFirstName(null);
        equipment.setBorrowerLastName(null);
        equipment.setBorrowedAt(null);
        equipment.setLastReturnedAt(LocalDate.now());
        
        return repository.save(equipment);
    }
}