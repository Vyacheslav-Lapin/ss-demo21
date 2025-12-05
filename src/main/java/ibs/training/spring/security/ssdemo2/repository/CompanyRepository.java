package ibs.training.spring.security.ssdemo2.repository;

import ibs.training.spring.security.ssdemo2.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
