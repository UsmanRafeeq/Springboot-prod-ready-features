/*
package com.usman.prod_ready_features.prod_ready_features;

import com.usman.prod_ready_features.prod_ready_features.entities.User;
import com.usman.prod_ready_features.prod_ready_features.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProdReadyFeaturesApplicationTests {

	*/
/*@Autowired
	private JwtService jwtService;*//*


	@Test
	void contextLoads() {

		User user = new User(4L, "anuj@gmail.com", "1234", "Anuj");

		String token = jwtService.generateJwtToken(user);

		System.out.println(token);

		Long id = jwtService.getUserIdFromToken(token);

		System.out.println(id);

	}

}
*/
