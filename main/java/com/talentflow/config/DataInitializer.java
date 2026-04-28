package com.talentflow.config;

import com.talentflow.entity.Role;
import com.talentflow.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initRoles(RoleRepository roleRepository){

        return args -> {

            if(roleRepository.findByRoleName("USER").isEmpty()){
                roleRepository.save(new Role("USER"));
            }

            if(roleRepository.findByRoleName("ADMIN").isEmpty()){
                roleRepository.save(new Role("ADMIN"));
            }

            if(roleRepository.findByRoleName("RECRUITER").isEmpty()){
                roleRepository.save(new Role("RECRUITER"));
            }

            if(roleRepository.findByRoleName("PROJECT_MANAGER").isEmpty()){
                roleRepository.save(new Role("PROJECT_MANAGER"));
            }

        };
    }
}