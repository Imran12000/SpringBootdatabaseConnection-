package com.database.databaseConnectionSBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.database.databaseConnectionSBoot.control.UserRepositary;
import com.database.databaseConnectionSBoot.enties.Emp;

@SpringBootApplication
public class DatabaseConnectionSBootApplication {

	public static void main(String[] args) {
		ApplicationContext ct= SpringApplication.run(DatabaseConnectionSBootApplication.class, args);

        UserRepositary userepositary= ct.getBean(UserRepositary.class);
        
        Emp e1=new Emp();
	    
        e1.setName("jamil");
        e1.setSelary(10000);
        
        Emp result = userepositary.save(e1);
	   System.out.println(result);
	
	}

}
