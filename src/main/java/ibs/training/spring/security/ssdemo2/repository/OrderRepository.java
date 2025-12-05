package ibs.training.spring.security.ssdemo2.repository;

import ibs.training.spring.security.ssdemo2.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
