package com.demoECommerce.Amazon.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demoECommerce.Amazon.entity.Catagory;
import com.demoECommerce.Amazon.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

//	@Query(value="select * from catagory where id={catagoryId}", native=true)
//	List<Product> findByCatagory_Catagory_id(long catagoryId);

	
	List<Product> findByCatagory(Catagory catagory);
}
