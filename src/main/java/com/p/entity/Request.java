package com.p.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "exitRequest")
@Data
@Builder
public class Request extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Reason is required")
	@Size(min = 5, max = 100, message = "Reason must be between 5 to 100 characters")
	@Column(name = "reason")
	private String reason;

	@NotBlank(message = "Request type is required")
	@Column(name = "request_type")
	private String requestType;

	@NotBlank(message = "Title is required")
	@Size(min = 3, max = 100)
	@Column(name = "title")
	private String title;

	@Size(max = 200, message = "Description can be max 200 characters")
	@Column(name = "description")
	private String description;

	@NotBlank(message = "Status is required")
	@Column(name = "status")
	private String status;    
	
	
	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;
	

}
