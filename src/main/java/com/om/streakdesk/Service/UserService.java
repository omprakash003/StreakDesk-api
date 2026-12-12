package com.om.streakdesk.Service;

import com.om.streakdesk.DTO.UserDTO;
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
    private boolean ValidUsername(String username){
        if(username.length()>15){
            return false;
        }
        return username != null && username.matches("^[a-zA-Z]+$");
    }
    public boolean saveUser(Users user){
        if(user.getUserName()!=null){
        String normalizedUsername = user.getUserName().trim().toLowerCase();
            if(userRepository.existsByUserName(normalizedUsername) ){
                throw new ResourceExists(user.getUserName()+" already exists choose another.");
            }
            if(!ValidUsername(normalizedUsername)){
                throw  new ResourceExists("Invalid user name format");
            }
            user.setUserName(normalizedUsername);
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
    public UserDTO getUser(String username){
        Users user=userRepository.findByUserName(username.toLowerCase()).orElseThrow(
                ()->new ResourceExists("No user found")
        );
        UserDTO userDTO=new UserDTO(user);
        return userDTO;
    }
}
