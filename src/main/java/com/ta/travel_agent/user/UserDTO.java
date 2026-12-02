package com.ta.travel_agent.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private String u_id;
    private String u_name;
    private String u_password;
    private String u_img;
    private String u_phone;
    private String u_mail;
}
