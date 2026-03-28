package com.misis.workstation_update_manager.repository;

import com.misis.workstation_update_manager.model.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClientRepository extends JpaRepository<Client, UUID> {

	boolean existsByIpAddress(String ipAddress);
}
