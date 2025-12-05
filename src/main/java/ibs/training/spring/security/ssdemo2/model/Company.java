package ibs.training.spring.security.ssdemo2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@SequenceGenerator(
    name = "company_seq_gen",
    sequenceName = "company_seq",
    initialValue = 1010
)
@Table(name = "company")
public class Company {

  @Id
  @GeneratedValue(generator = "company_seq_gen")
  private long id;
  @Column
  private String name;
  @OneToMany(mappedBy = "customer")
  private List<Order> orders;

}
