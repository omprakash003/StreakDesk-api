package com.om.streakdesk.Service;

import com.om.streakdesk.DTO.UserUpdateDTO;
import com.om.streakdesk.Entity.ActLogs;
import com.om.streakdesk.Entity.Activities;
import com.om.streakdesk.Entity.Users;
import com.om.streakdesk.Exceptions.ResourceExists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.om.streakdesk.Repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ActivityEntryService activityEntryService;
    public boolean saveUser(Users user){
        if(user.getUserName()!=null){
        String normalizedUsername = user.getUserName().trim();
            if(userRepository.existsByUserName(normalizedUsername)){
                throw new ResourceExists(user.getUserName()+" already exists choose another.");
            }
        }


        userRepository.save(user);
        return true;
    }
    public boolean updateDetails(UserUpdateDTO userDTO,Integer userId){
        Users user=userRepository.findById(userId).orElseThrow(
                ()->  new ResourceExists("User doesn't Exists")
        );

        String normalizedUsername = userDTO.getUserName().trim();
        if(userRepository.existsByUserNameAndUserIdNot(normalizedUsername,userId)){
            throw new ResourceExists(userDTO.getUserName()+" already exists choose another.");
        }
        if(userDTO.getUserName()!=null){
            user.setUserName(userDTO.getUserName());
        }
        if(userDTO.getPassword()!=null){
            user.setPassword(userDTO.getPassword());
        }
        userRepository.save(user);
        return true;

    }
    @Transactional
    public boolean deleteUser(Integer userId){
        Users user=userRepository.findById(userId).orElseThrow(
                ()->  new ResourceExists("User doesn't Exists")
        );
        List<Activities> activities=user.getActivitiesList();
        activityEntryService.deleteActivity(activities);
        userRepository.delete(user);
        return true;


    }
    public List<Activities>getActivity(Integer userId){
        Users user=userRepository.findById(userId).orElseThrow(
                ()->  new ResourceExists("User doesn't Exists")
        );
        return user.getActivitiesList();

    }
}
