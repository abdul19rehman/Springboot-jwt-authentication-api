package io.getarrays.userservice.Repositories;

import io.getarrays.userservice.Domain.Role;
import io.getarrays.userservice.Domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo  extends JpaRepository<Role, Integer> {
    Role findByName(String name);
}