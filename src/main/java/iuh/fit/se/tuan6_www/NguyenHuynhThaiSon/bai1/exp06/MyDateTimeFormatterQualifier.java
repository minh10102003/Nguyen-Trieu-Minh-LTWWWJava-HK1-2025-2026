package iuh.fit.se.tuan6_www.NguyenHuynhThaiSon.bai1.exp06;

import org.springframework.stereotype.Component;

@Component("myDateTimeFormatter")
public class MyDateTimeFormatterQualifier implements MyFormatter{
    @Override
    public String format(String data) {
        return "MyDateTimeFormatter";
    }
}
