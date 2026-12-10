package com.hendisantika.springbootcustomer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Created by IntelliJ IDEA.
 * Project : springboot-customer
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Date: 16/04/20
 * Time: 06.03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JwtRequest {
    private String username;
    @ToString.Exclude
    private String password;
}
