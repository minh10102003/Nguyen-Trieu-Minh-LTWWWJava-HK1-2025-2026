package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai2.xml_based;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Address {
    String city;
    String state;
    String country;
}
