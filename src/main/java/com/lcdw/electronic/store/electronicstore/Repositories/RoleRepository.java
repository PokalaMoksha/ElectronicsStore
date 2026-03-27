package com.lcdw.electronic.store.electronicstore.Repositories;

import com.lcdw.electronic.store.electronicstore.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, String> {
    Role findByName(String name);
}
