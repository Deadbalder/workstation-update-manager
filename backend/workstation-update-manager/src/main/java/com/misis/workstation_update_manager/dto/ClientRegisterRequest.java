package com.misis.workstation_update_manager.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClientRegisterRequest {

	@NotBlank
	private String name;

	@NotBlank
	private String ipAddress;

	private String os;
}
