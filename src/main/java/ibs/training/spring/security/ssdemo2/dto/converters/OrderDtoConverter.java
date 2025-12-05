package ibs.training.spring.security.ssdemo2.dto.converters;

import ibs.training.spring.security.ssdemo2.dto.OrderDto;
import ibs.training.spring.security.ssdemo2.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderDtoConverter {

    public OrderDto toDto(Order domain) {
        return new OrderDto(domain.getId(), domain.getAmount());
    }

    public Order toDomain(OrderDto dto) {
        var domain = new Order();
        domain.setId(dto.getId());
        domain.setAmount(dto.getAmount());
        return domain;
    }
}
