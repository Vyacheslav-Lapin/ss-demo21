package ibs.training.spring.security.ssdemo2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderDto {

    private long id;

    private double amount;
}
