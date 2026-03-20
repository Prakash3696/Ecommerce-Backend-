package com.prakash.Ecommerce.repo;

import com.prakash.Ecommerce.model.Product;
import com.prakash.Ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<Product,Long> {
}
