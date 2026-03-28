package com.misis.workstation_update_manager.service;

import com.misis.workstation_update_manager.dto.ClientRegisterRequest;
import com.misis.workstation_update_manager.dto.ClientResponse;
import com.misis.workstation_update_manager.exception.ClientNotFoundException;
import com.misis.workstation_update_manager.mapper.ClientMapper;
import com.misis.workstation_update_manager.model.Client;
import com.misis.workstation_update_manager.model.enums.Status;
import com.misis.workstation_update_manager.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientService {

	private final ClientRepository clientRepository;
	private final ClientMapper clientMapper;

	public ClientResponse register(ClientRegisterRequest request) {

		if (clientRepository.existsByIpAddress(request.getIpAddress())) {
			throw new RuntimeException("Client with this IP already exists");
		}

		Client newClient = clientMapper.toEntity(request);
		newClient.setStatus(Status.ONLINE);
		newClient.setLastSeen(LocalDateTime.now());

		Client savedClient = clientRepository.save(newClient);

		return clientMapper.toDto(savedClient);
	}

	public Page<ClientResponse> getAll(Pageable pageable) {
		return clientRepository.findAll(pageable).map(clientMapper::toDto);
	}

	public void updateHeartbeat(UUID clientId) {
		Client client = clientRepository.findById(clientId)
				.orElseThrow(() -> new ClientNotFoundException(clientId));

		client.setLastSeen(LocalDateTime.now());
		client.setStatus(Status.ONLINE);

		clientRepository.save(client);
	}

	public void updateOfflineStatuses() {
		List<Client> clients = clientRepository.findAll();

		for (Client client : clients) {
			if (client.getLastSeen() != null &&
					client.getLastSeen().isBefore(LocalDateTime.now().minusMinutes(1))) {

				client.setStatus(Status.OFFLINE);
			}
		}

		clientRepository.saveAll(clients);
	}
}
