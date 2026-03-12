package com.example.rolebaseapp.repository;


import com.example.rolebaseapp.model.Role;
import com.example.rolebaseapp.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends MongoRepository<User, String> {


    Optional<User> findByEmail(String email);


    boolean existsByEmail(String email);


    List<User> findByRole(Role role);


    long countByRole(Role role);
}
