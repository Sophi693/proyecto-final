package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

  private final ProductRepository repo;

  public ProductService(ProductRepository repo) {
    this.repo = repo;
  }

  public List<Product> findAll() { return repo.findAll(); }
  public Product save(Product p) { return repo.save(p); }
  public Product findById(Long id) { return repo.findById(id).orElse(null); }
  public void delete(Long id) { repo.deleteById(id); }

  public List<Product> findByCategoria(String categoria) { return repo.findByCategoria(categoria); }
  public List<Product> findByNombre(String nombre) { return repo.findByNombreContaining(nombre); }
  public List<Product> findByPrecio(Double precio) { return repo.findByPrecio(precio); }
}
