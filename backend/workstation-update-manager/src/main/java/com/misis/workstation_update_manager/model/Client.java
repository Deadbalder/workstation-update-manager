package com.misis.workstation_update_manager.model;

import com.misis.workstation_update_manager.model.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

	@Id
	@GeneratedValue
	@UuidGenerator
	private UUID id;

	private String name;

	private String ipAddress;

	@Enumerated(EnumType.STRING)
	private Status status;

	private LocalDateTime lastSeen;

	private String os;
}
