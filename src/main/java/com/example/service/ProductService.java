package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Product;
import com.example.repository.ProductRepository;
import org.springframework.data.domain.PageRequest;

@Service

public class ProductService {

    @Autowired
    ProductRepository repo;

    public Product saveProduct(Product p){
        return repo.save(p);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProduct(int id){
        return repo.findById(id).orElse(null);
    }

    public Product updateProduct(Product p){
        return repo.save(p);
    }

    public void deleteProduct(int id){
        repo.deleteById(id);
    }
    public List<Product> priceAsc(){
    	return repo.sortPriceAsc();
    	}

    	public List<Product> priceDesc(){
    	return repo.sortPriceDesc();
    	}

    	public List<Product> quantityDesc(){
    	return repo.sortQuantity();
    	}

    	public long totalProducts(){
    	return repo.countProducts();
    	}

    	public long availableProducts(){
    	return repo.countAvailable();
    	}

    	public double minPrice(){
    	return repo.minPrice();
    	}

    	public double maxPrice(){
    	return repo.maxPrice();
    	}

    	public List<Product> priceRange(double min,double max){
    	return repo.priceRange(min,max);
    	}

    	public List<Product> namePattern(String pattern){
    	return repo.nameLike(pattern);
    	}
    	public List<Product> first3(){
    		return repo.firstThree(PageRequest.of(0,3));
    		}

    		public List<Product> next3(){
    		return repo.firstThree(PageRequest.of(1,3));
    		}
    		public List<Object[]> groupDesc(){
    			return repo.groupByDescription();
    			}
}