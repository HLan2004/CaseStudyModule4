package org.example.cinemamanagement.service;

import org.example.cinemamanagement.model.Dto.UserDTO;
import org.example.cinemamanagement.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {

    List<UserDTO> findAll();

    UserDTO findById(Long id);

    User findByUsername(String username);

    boolean add(User user);

    void delete(Long id);

    UserDTO toDTO(User user);
}
