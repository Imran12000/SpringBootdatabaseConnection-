package com.database.databaseConnectionSBoot.control;

 import org.springframework.data.repository.CrudRepository;

import com.database.databaseConnectionSBoot.enties.Emp;

public interface UserRepositary extends CrudRepository<Emp, Integer>{
	

}
