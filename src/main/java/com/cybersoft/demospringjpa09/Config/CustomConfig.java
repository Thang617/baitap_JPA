package com.cybersoft.demospringjpa09.Config;


import com.cybersoft.demospringjpa09.entity.Role;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomConfig {

    @Value("${role.value}")
    private String roleName;

    @Bean
    public Role adminRole() {
        Role role = new Role();

        role.setName(roleName);
        return role;
    }
}
