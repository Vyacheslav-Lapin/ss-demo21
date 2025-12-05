package ibs.training.spring.security.ssdemo2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@SequenceGenerator(
    name = "order_seq_gen",
    sequenceName = "order_seq",
    initialValue = 2010
)
@Table(name = "orders")
public class Order {

  @Id
  @GeneratedValue(generator = "order_seq_gen")
  private long id;
  @Column
  private double amount;
  @ManyToOne
  private Company customer;

}
