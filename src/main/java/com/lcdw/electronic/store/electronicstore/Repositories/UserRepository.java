package com.lcdw.electronic.store.electronicstore.Repositories;

import com.lcdw.electronic.store.electronicstore.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,String> {

    User findByEmail(String email);
    User findByEmailAndPassword(String email,String password);
    List<User> findByNameContaining(String keywords);
}
