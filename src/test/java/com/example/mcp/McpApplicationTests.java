package com.example.mcp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class McpApplicationTests {

	@Test
	void contextLoads() {
		assertThat(2+2).isEqualTo(4);
	}

}
