package com.om.streakdesk.DTO;

import com.om.streakdesk.Entity.Users;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserDTO {
    private Integer userId;
    private String userName;
    private String name;
    public UserDTO(Users user){
        this.userId=user.getUserId();
        this.userName=user.getUserName();
        this.name=user.getName();
    }
}
