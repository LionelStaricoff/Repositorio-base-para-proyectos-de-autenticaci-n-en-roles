package com.mecatron.repositories;

import com.mecatron.entities.UserEntity;
import com.mecatron.security.UserDetailsImpl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {

    @Query("SELECT NEW com.mecatron.security.UserDetailsImpl(u) FROM UserEntity u WHERE u.email = :email")
    UserDetailsImpl findByEmail(@Param("email") String email);

}
