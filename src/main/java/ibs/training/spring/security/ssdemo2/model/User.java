package ibs.training.spring.security.ssdemo2.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@SequenceGenerator(
    name = "user_seq_gen",
    sequenceName = "user_seq",
    initialValue = 3010
)
@Table(name = "users")
public class User {

  @Id
  @GeneratedValue(generator = "user_seq_gen")
  private long id;

  @Column
  private String login;

  @Column
  private String password;

  @ElementCollection
  private List<String> roles;

  @JoinTable(name = "user_company")@ManyToMany(cascade = CascadeType.ALL)
  private List<Company> companies;

}
