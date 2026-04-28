package com.movieratings.platform;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:testdb;MODE=MySQL;DB_CLOSE_DELAY=-1",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"spring.jpa.hibernate.ddl-auto=none",
		"jwt.secret=VGhpcy1pcy1hLWRlbW8tMzItYnl0ZS1qd3Qtc2VjcmV0IQ==",
		"app.print-data-stats=false"
})
class HealthcheckApplicationTests {

	@Test
	void contextLoads() {
	}

}
