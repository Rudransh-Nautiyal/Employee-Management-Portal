package com.demo.service;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.demo.modal.Department;
import com.demo.repository.DepartmentRepository;
@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
    public Department addDepartment(Department d) {
        return departmentRepository.save(d);
    }
    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }  
    @Transactional(readOnly = true)
    public Department getDepartment(int id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }
    public Department updateDepartment(Department d, int id) {
        Department existing = getDepartment(id);

        existing.setShort_name(d.getShort_name());
        existing.setDepartment_name(d.getDepartment_name());

        return departmentRepository.save(existing);
    }
    public Department patchDepartment(Department d, int id) {
        Department existing = getDepartment(id);

        if (d.getShort_name() != null) {
            existing.setShort_name(d.getShort_name());
        }

        if (d.getDepartment_name() != null) {
            existing.setDepartment_name(d.getDepartment_name());
        }

        return departmentRepository.save(existing);
    }
    public void deleteDepartment(int id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }
    public void deleteAllDepartments() {
        departmentRepository.deleteAll();
    }
}
