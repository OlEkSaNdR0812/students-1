package com.sane4ka.students;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

@SpringBootTest
// Додаємо цю анотацію і сюди, щоб він не падав без H2
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class StudentsApplicationTests {

	@Test
	void contextLoads() {
		// Тест просто перевіряє, чи завантажується додаток
	}
}