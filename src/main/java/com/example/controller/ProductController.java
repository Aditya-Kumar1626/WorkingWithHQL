package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Product;
import com.example.service.ProductService;

@RestController

@RequestMapping("/products")

public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/add")

    public Product addProduct(@RequestBody Product p){
        return service.saveProduct(p);
    }

    @GetMapping("/all")

    public List<Product> getProducts(){
        return service.getAllProducts();
    }

    @GetMapping("/{id}")

    public Product getProduct(@PathVariable int id){
        return service.getProduct(id);
    }

    @PutMapping("/update")

    public Product update(@RequestBody Product p){
        return service.updateProduct(p);
    }

    @DeleteMapping("/delete/{id}")

    public String delete(@PathVariable int id){

        service.deleteProduct(id);

        return "Product deleted";
    }
    @GetMapping("/priceAsc")
    public List<Product> priceAsc(){
    return service.priceAsc();
    }

    @GetMapping("/priceDesc")
    public List<Product> priceDesc(){
    return service.priceDesc();
    }

    @GetMapping("/quantityDesc")
    public List<Product> quantityDesc(){
    return service.quantityDesc();
    }

    @GetMapping("/count")
    public long count(){
    return service.totalProducts();
    }

    @GetMapping("/available")
    public long available(){
    return service.availableProducts();
    }

    @GetMapping("/minprice")
    public double min(){
    return service.minPrice();
    }

    @GetMapping("/maxprice")
    public double max(){
    return service.maxPrice();
    }

    @GetMapping("/range/{min}/{max}")
    public List<Product> range(@PathVariable double min,@PathVariable double max){
    return service.priceRange(min,max);
    }

    @GetMapping("/like/{name}")
    public List<Product> like(@PathVariable String name){
    return service.namePattern(name+"%");
    }
    @GetMapping("/first3")

    public List<Product> first(){
    return service.first3();
    }

    @GetMapping("/next3")

    public List<Product> next(){
    return service.next3();
    }
    @GetMapping("/group")

    public List<Object[]> group(){
    return service.groupDesc();
    }
}
