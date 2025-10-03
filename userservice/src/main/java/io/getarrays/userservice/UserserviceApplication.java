package io.getarrays.userservice;

import io.getarrays.userservice.Domain.Role;
import io.getarrays.userservice.Domain.User;
import io.getarrays.userservice.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;

@SpringBootApplication
public class UserserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserserviceApplication.class, args);
	}


	@Bean
	CommandLineRunner run(UserService userservice) {
		return args -> {
			userservice.saveRole(new Role(null,"ROLE_USER"));
			userservice.saveRole(new Role(null,"ROLE_MANAGER"));
			userservice.saveRole(new Role(null,"ROLE_ADMIN"));
			userservice.saveRole(new Role(null,"ROLE_SUPER_ADMIN"));

			userservice.saveUser(new User(null,"SHOIAB","khan", "1234",new ArrayList<>()));
			userservice.saveUser(new User(null,"AQEB","Mufti","1234",new ArrayList<>()));
			userservice.saveUser(new User(null,"ADIL","degree","1234",new ArrayList<>()));
			userservice.saveUser(new User(null,"MEHWEEN","alim","1234",new ArrayList<>()));

			userservice.addRoleToUser("khan","ROLE_USER");
			userservice.addRoleToUser("Mufti","ROLE_MANAGER");
			userservice.addRoleToUser("alim","ROLE_ADMIN");
		};
	}

}
