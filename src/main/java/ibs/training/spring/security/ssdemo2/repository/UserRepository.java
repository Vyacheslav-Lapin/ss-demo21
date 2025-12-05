package ibs.training.spring.security.ssdemo2.repository;

import ibs.training.spring.security.ssdemo2.model.User;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<@NonNull User, @NonNull Long> {

  @Query("select u from User u join fetch u.roles where u.login = :login ")
  Optional<User> fetchByLogin(@Param("login") String login);

}
