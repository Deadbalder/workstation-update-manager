package com.misis.workstation_update_manager.mapper;

import com.misis.workstation_update_manager.dto.ClientRegisterRequest;
import com.misis.workstation_update_manager.dto.ClientResponse;
import com.misis.workstation_update_manager.model.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {

	ClientResponse toDto(Client client);

	Client toEntity(ClientRegisterRequest request);
}
