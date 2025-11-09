package iuh.se.fit.web;

import iuh.se.fit.entities.Employee;
import iuh.se.fit.entities.Employee.Gender;
import iuh.se.fit.repo.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    public CommandLineRunner seed(EmployeeRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            List<Employee> samples = List.of(
                    new Employee("Nguyen","Anh", Gender.male,   LocalDate.of(2025, 9,20), "anhnguyen@gmail.com", "(123)456-789","HCMC"),
                    new Employee("Le",    "Minh", Gender.male,   LocalDate.of(2025,10, 6), "minhle@gmail.co",     "(123)345-6789","HCMC"),
                    new Employee("Tran",  "Lan",  Gender.female, LocalDate.of(2002, 3,15), "tranlan@example.com", "0901 234 567","Da Nang"),
                    new Employee("Pham",  "Hung", Gender.male,   LocalDate.of(1999,12, 1), "phamhung@example.com","0912 345 678","Ha Noi")
            );
            samples.forEach(e -> { if (!repo.existsByEmail(e.getEmail())) repo.save(e); });
        };
    }
}
