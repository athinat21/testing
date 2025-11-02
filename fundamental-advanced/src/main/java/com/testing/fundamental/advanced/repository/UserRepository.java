package com.testing.fundamental.advanced.repository;

import com.testing.fundamental.advanced.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    //metode per te gjetur perdoruesin sipas emailit
    User findByEmail(String email);
}
