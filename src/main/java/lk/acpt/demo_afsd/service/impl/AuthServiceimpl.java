package lk.acpt.demo_afsd.service.impl;

import lk.acpt.demo_afsd.dto.AuthDto;
import lk.acpt.demo_afsd.entity.User;
import lk.acpt.demo_afsd.repo.UserRepository;
import lk.acpt.demo_afsd.service.AuthService;
import lk.acpt.demo_afsd.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceimpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean register(AuthDto authDto) {
        Optional<User> existingUser = userRepository.findByName(authDto.getName());
        if (existingUser.isPresent()) {
            return false; // User already exists
        }

        User user = new User();
        user.setName(authDto.getName());
        user.setPassword(authDto.getPassword()); // store plain text (⚠ not secure)

        userRepository.save(user);
        return true;
    }

    @Override
    public String login(AuthDto authDto) {
        Optional<User> userOpt = userRepository.findByName(authDto.getName());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (authDto.getPassword().equals(user.getPassword())) {
                return jwtUtil.generateToken(user.getName());
            }
        }
        return "";
    }
}
