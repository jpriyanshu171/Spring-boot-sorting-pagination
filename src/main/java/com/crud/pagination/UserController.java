package com.crud.pagination;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

        @Autowired
        private UserService userService;

        @GetMapping
        public Page<UserEntity> getAllUsers(@RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int records,
                                            @RequestParam(defaultValue = "id") String sortBy,
                                            @RequestParam(defaultValue = "true") boolean ascending) {
                Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
                Pageable pageable = PageRequest.of(page, records, sort);

                return userService.getAllUsers(pageable);
        }

        @PostMapping
        public UserEntity createUser(@RequestBody UserEntity user) {
                return userService.createUser(user);
        }

        @PutMapping("/{id}")
        public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
                return userService.updateUser(id, user);
        }

        @DeleteMapping("/{id}")
        public void deleteUser(@PathVariable Long id) {
                userService.deleteUser(id);
        }
}
