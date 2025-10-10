package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai1.exp06;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class MyFormatService {
    @Autowired
    private MyFormatter formatter;

    public void printFormat() {
        System.out.println(formatter.format("Example data"));
    }
}
