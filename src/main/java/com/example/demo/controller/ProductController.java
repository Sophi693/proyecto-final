package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
public class ProductController {

  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  @GetMapping
  public List<Product> getAll() {
    return service.findAll();
  }

  @GetMapping("/buscar")
  public List<Product> buscar(
      @RequestParam(required = false) String categoria,
      @RequestParam(required = false) String nombre,
      @RequestParam(required = false) Double precio
  ) {
    if (categoria != null) return service.findByCategoria(categoria);
    if (nombre != null) return service.findByNombre(nombre);
    if (precio != null) return service.findByPrecio(precio);
    return service.findAll();
  }

  @GetMapping("/{id}")
  public Product getById(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public Product create(@RequestBody Product product) {
    return service.save(product);
  }

  @PutMapping("/{id}")
  public Product update(@PathVariable Long id, @RequestBody Product product) {
    Product existing = service.findById(id);
    if (existing == null) return null;
    existing.setNombre(product.getNombre());
    existing.setPrecio(product.getPrecio());
    existing.setCategoria(product.getCategoria());
    existing.setDescripcion(product.getDescripcion());
    return service.save(existing);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id) {
    service.delete(id);
  }
}
