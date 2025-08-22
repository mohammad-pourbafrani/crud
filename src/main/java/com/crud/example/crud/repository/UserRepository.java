package com.crud.example.crud.repository;

import com.crud.example.crud.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

    //find users by like name without upper or lower case
    List<UserEntity> findByNameContainingIgnoreCase(String name);

    // Find users whose email contains a certain string
    List<UserEntity> findByEmailContainingIgnoreCase(String email);



}