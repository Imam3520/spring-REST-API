package com.ImamKhan.ECommerce;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ECommerceApplicationTests {

	@Test
	void contextLoads() {
	}
	
	Calculator c = new Calculator();
	
	@Test
	public void testAdd()
	{
		int actualResult = c.add(25, 10);
		int expectedResult = 35;
		
		assertEquals(expectedResult, actualResult);
	}

}
