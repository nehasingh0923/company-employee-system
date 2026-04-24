package com.p.Contants;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
public class ResponseEntityObject<T> {
	
	private Boolean status;
	private String message;
	private T object;
	
	public ResponseEntityObject(Boolean status, String message) {
		super();
		this.status = status;
		this.message = message;
	}
	
	
	
	
	
	

}
