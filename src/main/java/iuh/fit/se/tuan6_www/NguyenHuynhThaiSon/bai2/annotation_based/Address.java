package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai2.annotation_based;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
@Component
public class Address {
    String city = "HCM";
    String state = "Nothing there!";
    String country = "Viet Nam";
}
