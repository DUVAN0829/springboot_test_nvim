package co.duvan.example.repository;

import org.springframework.data.repository.CrudRepository;
import co.duvan.example.model.User;

public interface userRepository extends CrudRepository<User, Long> {

}
