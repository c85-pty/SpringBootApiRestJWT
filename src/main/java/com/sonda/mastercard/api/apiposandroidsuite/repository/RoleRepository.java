package com.sonda.mastercard.api.apiposandroidsuite.repository;

import com.sonda.mastercard.api.apiposandroidsuite.models.ERole;
import com.sonda.mastercard.api.apiposandroidsuite.models.Role;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
  Optional<Role> findByName(ERole name);
}
