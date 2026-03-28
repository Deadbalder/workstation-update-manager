package com.misis.workstation_update_manager.exception;

import java.util.UUID;

public class ClientNotFoundException extends RuntimeException {
	public ClientNotFoundException(UUID clientId) {
		super("Client not found with Id: " + clientId);
	}
}
