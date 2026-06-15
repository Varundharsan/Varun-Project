package com.employee.management.service;

import com.employee.management.dto.CartitemRequest;
import com.employee.management.model.Cartitem;
import com.employee.management.model.Product;
import com.employee.management.model.Student;
import com.employee.management.repository.CartitemRepository;
import com.employee.management.repository.ProductRepository;
import com.employee.management.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {
    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;
    private final CartitemRepository cartItemRepository;

    public boolean addToCart(String student_Id, CartitemRequest request) {
        Optional<Product> productOpt = productRepository.findById(request.getProductId());
        if (productOpt.isEmpty()) {
            return false;
        }
        Product product = productOpt.get();
        if (product.getStockQuantity() < request.getQuantity()) {
            return false;
        }
        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(student_Id));
        if (studentOpt.isEmpty()) {
            return false;
        }
        Student student = studentOpt.get();
        Cartitem existingCartItem = cartItemRepository.findByStudentAndProduct(student, product);

        if (existingCartItem == null) {
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        } else {
            Cartitem cartitem = new Cartitem();
            cartitem.setStudent((student));
            cartitem.setProduct(product);
            cartitem.setQuantity(request.getQuantity());
            cartitem.setPrice(product.getPrice().multiply((BigDecimal.valueOf(existingCartItem.getQuantity()))));
            cartItemRepository.save(existingCartItem);
        }
        return true;
    }

    public boolean deleteItemfromCart(String studentId, Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentId));
        if (productOpt.isPresent() && studentOpt.isPresent()) {
            cartItemRepository.deleteByStudentAndProduct(studentOpt.get(), productOpt.get());
            return true;
        }
        return false;
    }

}
