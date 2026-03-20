package com.prakash.Ecommerce.controller;

import com.prakash.Ecommerce.model.Product;
import com.prakash.Ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductController {
@Autowired
ProductService productService;
@GetMapping
  public List<Product> getAllProducts()
    {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long Id)
    {
        return productService.getProductById(Id);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product)
    {
        return productService.addProduct(product);
    }

    public void deleteProduct(@PathVariable Long id)
    {
        productService.deleteProduct(id);
    }
}
