package co.istad.itpmongodb;

import co.istad.itpmongodb.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


//@Enabl
@SpringBootTest
class ItpmongodbApplicationTests {

	@Autowired
	private UserRepository userRepository;

	@Test
	void testFindUserByName_Query() {
		System.out.println(userRepository.filterUserByName("Clementine Bauch"));
	}

	@Test
	void testFilter_Query() {
		System.out.println(userRepository.filter("PP", 29));
	}

}
