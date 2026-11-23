package com.alansilva.isp_equipment_manager.service;

import com.alansilva.isp_equipment_manager.dtos.Request.UserRequestDto;
import com.alansilva.isp_equipment_manager.dtos.Response.UserResponseDto;
import com.alansilva.isp_equipment_manager.dtos.UserUpdateDto;
import com.alansilva.isp_equipment_manager.entity.User;
import com.alansilva.isp_equipment_manager.exceptions.UserNotFoundException;
import com.alansilva.isp_equipment_manager.repository.UserRepository;
import io.swagger.v3.oas.models.media.PasswordSchema;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDto createUser(UserRequestDto userRequestDto) {

        User newUser = User.builder()
                .name(userRequestDto.name())
                .email(userRequestDto.email())
                .password(passwordEncoder.encode(userRequestDto.password()))
                .build();

        User savedUser = userRepository.save(newUser);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDto(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                ))
                .toList();
    }

    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new
                UserNotFoundException("Usuário com id: " + id + " não encontrado."));

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public UserResponseDto updateUser(Long id, UserUpdateDto userUpdateDto) {
        User updateUser = userRepository.findById(id).orElseThrow(() -> new
                UserNotFoundException("Usuário com o id:" + id + " não encontrado."));

        if (userUpdateDto.name() != null) {
            updateUser.setName(userUpdateDto.name());
        }

        if (userUpdateDto.email() != null) {
            updateUser.setEmail(userUpdateDto.email());
        }

        if (userUpdateDto.password() != null) {
            updateUser.setPassword(passwordEncoder.encode(userUpdateDto.password()));
        }

        User savedUser = userRepository.save(updateUser);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new
                UserNotFoundException("Usuário com o id: " + id + " não encontrado."));

        userRepository.delete(user);
    }
}
