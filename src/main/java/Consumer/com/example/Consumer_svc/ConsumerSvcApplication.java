package Consumer.com.example.Consumer_svc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ConsumerSvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConsumerSvcApplication.class, args);
	}

}
