package com.misis.workstation_update_manager.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientStatusScheduler {

	private final ClientService clientService;

	@Scheduled(fixedRate = 30000) // каждые 30 сек
	public void checkClients() {
		clientService.updateOfflineStatuses();
	}
}
