package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai1.exp03;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Person {
    int age;
    List<Address> addresses;
    List<String> emails;
    String name;
}
