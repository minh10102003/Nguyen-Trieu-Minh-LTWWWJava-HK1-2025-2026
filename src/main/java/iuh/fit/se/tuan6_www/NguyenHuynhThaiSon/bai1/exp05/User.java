package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai1.exp05;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class User {
    int id;
    String userName;
    String password;
    Group group;
}
