
package kh.edu.istad.restdemo.db;

import kh.edu.istad.restdemo.domain.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class ProductDbConfig {

    @Bean
    public List<Product> products() {
        List<Product> products = new ArrayList<>();

        Product pro1 = new Product();
        pro1.setId(1);
        pro1.setTitle("Sting");
        pro1.setPrice(BigDecimal.valueOf(89));
        pro1.setQty(20);

        products.add(pro1);

        return products;
    }
}
