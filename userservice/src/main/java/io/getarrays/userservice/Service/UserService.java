package io.getarrays.userservice.Service;

import io.getarrays.userservice.Domain.Role;
import io.getarrays.userservice.Domain.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    Role saveRole(Role role);
    void addRoleToUser(String username, String roleName);
    User getUser(String username);
    List<User> getUsers();
}
