package co.duvan.example.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import co.duvan.example.model.*;
import co.duvan.example.repository.userRepository;

@RestController
@RequestMapping("/app")
public class TestController {

  @Autowired
  private userRepository repository;

  @GetMapping
  public ResponseEntity<User> valueExample() {

    User user = new User();
    user.setName("Duván");
    user.setEdad(23);
    user.setNumDoc("hola hola hola hola");

    User userDb = repository.save(user);

    return ResponseEntity.status(HttpStatus.OK).body(userDb);
  }

  @PostMapping
  public ResponseEntity<User> getUser(@RequestBody User user) {
    return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(user));
  }

  @GetMapping("/{id}")
  public ResponseEntity<User> getById(@PathVariable Long id) {

    Optional<User> userOptional = repository.findById(id);

    if (userOptional.isPresent()) {
      return ResponseEntity.status(HttpStatus.OK).body(userOptional.get());
    }

    return ResponseEntity.notFound().build();

  }

}
