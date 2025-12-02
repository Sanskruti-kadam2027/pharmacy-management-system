package com.pharmacy.service;

import com.pharmacy.entity.Medicine;
import java.util.List;

public interface MedicineService {

    Medicine save(Medicine medicine);

    List<Medicine> getAll();

    Medicine getById(Long id);   // ✔ Long ID FINAL

    void delete(Long id);        // ✔ Long ID FINAL
}
