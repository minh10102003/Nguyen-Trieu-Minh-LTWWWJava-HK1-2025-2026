package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai2.java_based;

import iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai2.xml_based.Address;
import iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai2.xml_based.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Address address(){
        return new Address("HCM", "Khu 04", "Viet Name");
    }

    @Bean
    public Employee employee(){
        return new Employee(1, "Phat Dang", address());
    }
}
