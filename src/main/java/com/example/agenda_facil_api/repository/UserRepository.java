package com.example.agenda_facil_api.repository;

import com.example.agenda_facil_api.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {

}
