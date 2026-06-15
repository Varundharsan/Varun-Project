package com.employee.management.repository;

import com.employee.management.model.Cartitem;
import com.employee.management.model.Product;
import com.employee.management.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartitemRepository extends JpaRepository <Cartitem,Long> {
    Cartitem findByStudentAndProduct(Student student, Product product);

    void deleteByStudentAndProduct(Student student, Product product);

}
