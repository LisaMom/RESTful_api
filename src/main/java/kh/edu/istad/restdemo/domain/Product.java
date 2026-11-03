package kh.edu.istad.restdemo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Product {
    private Integer id;
    private String title;
    private BigDecimal price;
    private Integer qty;
    private boolean isAvailable;
}
