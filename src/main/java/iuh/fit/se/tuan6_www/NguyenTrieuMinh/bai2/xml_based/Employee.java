package iuh.fit.se.tuan6_www.NguyenTrieuMinh.bai2.xml_based;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Employee {
    int id;
    String name;
    Address address;
}
