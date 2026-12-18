package com.demoECommerce.Amazon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demoECommerce.Amazon.entity.Catagory;

@Repository
public interface CatagoryRepository extends JpaRepository<Catagory, Long> {

}
