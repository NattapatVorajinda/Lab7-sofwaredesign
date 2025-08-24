package com.cpsec3.lab7.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.cpsec3.lab7.model.*;
@Repository
public interface CustomerRepository  extends CrudRepository<Customer, Long>{

}
