package iuh.fit.se.tuan6_www.NguyenTrieuMinh.bai1.exp03;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString

public class Address {
    String street;
    String city;
    String country;
}
