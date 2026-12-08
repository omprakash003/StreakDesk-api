package com.om.streakdesk.Repository;

import com.om.streakdesk.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users,Integer>{
    Optional<Users> findByUserName(String userName);
    boolean existsByUserName(String userName);
    boolean existsByUserNameAndUserIdNot(String userName, Integer userId);
}
