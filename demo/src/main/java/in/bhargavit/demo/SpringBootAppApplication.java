package in.bhargavit.demo;

import in.bhargavit.service.RepostService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication(scanBasePackages = "in.bhargavit")
public class SpringBootAppApplication {

	public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(SpringBootAppApplication.class, args);
        RepostService bean = context.getBean(RepostService.class);
        bean.printName(100);
        System.out.println("Spring boot run successfully");
    }

}
