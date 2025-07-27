package lk.acpt.demo_afsd.service;

import lk.acpt.demo_afsd.dto.AuthDto;

public interface AuthService {
    boolean register(AuthDto authDto);
    String login(AuthDto authDto);
}
