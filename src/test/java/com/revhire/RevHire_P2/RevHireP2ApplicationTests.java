package com.revhire.RevHire_P2;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test") // This is the key to stopping the hang
class RevHireP2ApplicationTests {

	@Test
	void contextLoads() {
		// If the context loads without hanging, the test passes.
	}
}