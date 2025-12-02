package com.pharmacy.service;

import com.pharmacy.entity.Medicine;
import com.pharmacy.repository.MedicineRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository repo;

    public MedicineServiceImpl(MedicineRepository repo) {
        this.repo = repo;
    }

    @Override
    public Medicine save(Medicine medicine) {
        return repo.save(medicine);
    }

    @Override
    public List<Medicine> getAll() {
        return repo.findAll();
    }

    @Override
    public Medicine getById(Long id) {  // ✔ Long ID FINAL
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {       // ✔ Long ID FINAL
        repo.deleteById(id);
    }
}
