package sv.gob.bcr.onec.sie.repository;

import sv.gob.bcr.onec.sie.entity.Greeting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GreetingRepository extends JpaRepository<Greeting, Long> { }
