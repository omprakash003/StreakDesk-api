package com.om.streakdesk.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserUpdateDTO {
    private String userName;
    private String password;
    private String name;
}
