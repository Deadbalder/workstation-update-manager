package com.misis.workstation_update_manager.controller;

import com.misis.workstation_update_manager.dto.ClientRegisterRequest;
import com.misis.workstation_update_manager.dto.ClientResponse;
import com.misis.workstation_update_manager.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

	private final ClientService clientService;

	@PostMapping("/register")
	public ClientResponse register(@Valid @RequestBody ClientRegisterRequest request) {
		return clientService.register(request);
	}

	@GetMapping
	public Page<ClientResponse> getAll(@PageableDefault(size = 10, sort = "id") Pageable pageable) {
		return clientService.getAll(pageable);
	}

	@PostMapping("/{clientId}/heartbeat")
	public ResponseEntity<Void> heartbeat(@PathVariable UUID clientId) {
		clientService.updateHeartbeat(clientId);
		return ResponseEntity.ok().build();
	}
}
