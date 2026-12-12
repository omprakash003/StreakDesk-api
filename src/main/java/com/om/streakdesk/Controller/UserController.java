package com.om.streakdesk.Controller;

import com.om.streakdesk.DTO.UserDTO;
import com.om.streakdesk.DTO.UserUpdateDTO;
import com.om.streakdesk.Entity.Activities;
import com.om.streakdesk.Entity.Users;
import com.om.streakdesk.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
@CrossOrigin(origins = {"http://localhost:5173"})
public class UserController {
    @Autowired
    private UserService  userService;
    @PostMapping("/register")
    public ResponseEntity<String> saveUser(@RequestBody Users user){
        if(userService.saveUser(user)){
            return new ResponseEntity<>("Successful Registration",HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Unsuccessful",HttpStatus.NOT_ACCEPTABLE);

    }
    @PutMapping("/update/{userId}")
    public ResponseEntity<String>updateUser( @RequestBody UserUpdateDTO userUpdateDTO,@PathVariable Integer userId){
        if(userService.updateDetails(userUpdateDTO,userId)){
            return new ResponseEntity<>("Details updated Successfully",HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<>("Details updation failed",HttpStatus.NOT_ACCEPTABLE);

    }
    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<String>deleteUser(@PathVariable Integer userId){
        if(userService.deleteUser(userId)){
            return new ResponseEntity<>("Your records have been deleted",HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<>("Deletion failed",HttpStatus.NOT_ACCEPTABLE);

    }
    @GetMapping("/get-activities/{userId}")
    public ResponseEntity<List<Activities>>getActivities(@PathVariable Integer userId){
        return new ResponseEntity<>(userService.getActivity(userId),HttpStatus.OK);

    }
    @GetMapping("/get/{username}")
    public ResponseEntity<UserDTO> getUserDetails(@PathVariable String username){
        return new ResponseEntity<>(userService.getUser(username),HttpStatus.FOUND);

    }


}
