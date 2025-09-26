package com.alpha.Banking_app.DTO;

public class ResponseStructure<T>{

	
	private int statucode;
	private String message;
	private T data;
	public int getStatucode() {
		return statucode;
	}
	public void setStatucode(int statucode) {
		this.statucode = statucode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	

}
