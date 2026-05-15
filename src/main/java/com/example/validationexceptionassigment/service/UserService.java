package com.example.validationexceptionassigment.service;

import com.example.validationexceptionassigment.dto.SignupRequestDto;
import com.example.validationexceptionassigment.dto.UserResponseDto;
import com.example.validationexceptionassigment.entity.User;
import com.example.validationexceptionassigment.exception.custom.UserNotFoundException;
import com.example.validationexceptionassigment.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponseDto signup(SignupRequestDto requestDto) {
        User user = new User(
                requestDto.getEmail(),
                requestDto.getPassword(),
                requestDto.getNickname()
        );

        User savedUser = userRepository.save(user);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getNickname()
        );
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("회원이 존재하지 않습니다."));

        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getNickname()
        );
    }
}