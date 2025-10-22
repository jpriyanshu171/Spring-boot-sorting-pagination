package com.crud.pagination;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

        Page<UserEntity> getAllUsers(Pageable pageable);
        UserEntity createUser(UserEntity user);
        UserEntity updateUser(Long id, UserEntity user);
        void deleteUser(Long id);
}
