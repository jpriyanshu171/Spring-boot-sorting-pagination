package com.crud.pagination;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

        @Autowired
        private UserRepository userRepository;

        @Override
        public Page<UserEntity> getAllUsers(Pageable pageable) {
                return userRepository.findAll(pageable);
        }

        public UserEntity createUser(UserEntity user){
                return userRepository.save(user);
        }

        public UserEntity updateUser(Long id, UserEntity user){
                user.setId(id);
                return userRepository.save(user);
        }

        public void deleteUser(Long id){
                userRepository.deleteById(id);
        }
}
