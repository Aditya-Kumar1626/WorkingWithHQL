package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Integer>{

@Query("from Product order by price asc")
List<Product> sortPriceAsc();

@Query("from Product order by price desc")
List<Product> sortPriceDesc();

@Query("from Product order by quantity desc")
List<Product> sortQuantity();

@Query("from Product")
List<Product> firstThree(org.springframework.data.domain.Pageable pageable);

@Query("select count(p) from Product p")
long countProducts();

@Query("select count(p) from Product p where quantity>0")
long countAvailable();

@Query("select min(price) from Product")
double minPrice();

@Query("select max(price) from Product")
double maxPrice();

@Query("from Product where price between ?1 and ?2")
List<Product> priceRange(double min,double max);

@Query("from Product where name like ?1")
List<Product> nameLike(String pattern);
@Query("select description,count(*) from Product group by description")

List<Object[]> groupByDescription();

}