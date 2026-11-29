package com.devnet.jacoobstudio.request;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
   public String fullname;
    public  String email;
    public String phone_number;
    public int age;
    public String password;
}
