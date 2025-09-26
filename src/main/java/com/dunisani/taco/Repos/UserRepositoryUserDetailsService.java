package com.dunisani.taco.Repos;

import com.dunisani.taco.models.User;
import com.dunisani.taco.services.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserRepositoryUserDetailsService  implements UserDetailsService {
    private UserRepository userRepository;
    @Override
    public UserDetails loadByUsername(String username) throws UsernameNotFoundException {

        User user= userRepository.findByUsername(username);
        if(user!=null){
            return user;
        }
        throw  new UsernameNotFoundException("User '"+username+ "' not found");
    }
}
