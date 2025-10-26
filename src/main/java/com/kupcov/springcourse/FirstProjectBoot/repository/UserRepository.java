package com.kupcov.springcourse.FirstProjectBoot.repository;

import com.kupcov.springcourse.FirstProjectBoot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
