package com.misis.workstation_update_manager.dto;

import com.misis.workstation_update_manager.model.enums.Status;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class ClientResponse {

	private UUID id;
	private String name;
	private String ipAddress;
	private Status status;
	private LocalDateTime lastSeen;
	private String os;
}
