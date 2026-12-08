package com.om.streakdesk.Repository;

import com.om.streakdesk.Entity.Activities;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepository extends JpaRepository<Activities,Integer> {
    @Query(value="Select count(*)>0 from sd_activities where LOWER(activity_name)= LOWER(:name) and user_id= :userId",nativeQuery = true)
    boolean existsByActivityName(@Param("name")String name,@Param("userId") Integer userId);
}
