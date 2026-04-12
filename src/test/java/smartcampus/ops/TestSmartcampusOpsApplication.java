package smartcampus.ops;

import org.springframework.boot.SpringApplication;

public class TestSmartcampusOpsApplication {

	public static void main(String[] args) {
		SpringApplication.from(SmartcampusOpsApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
