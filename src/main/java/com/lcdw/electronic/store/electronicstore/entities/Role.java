package com.lcdw.electronic.store.electronicstore.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
    @Table(name = "roles")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Role {

        @Id
        private String roleId;

        private String name; // ROLE_ADMIN, ROLE_BUYER, ROLE_SELLER
    }

