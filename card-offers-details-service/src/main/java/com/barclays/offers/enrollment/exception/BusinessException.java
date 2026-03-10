package com.barclays.offers.enrollment.exception;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class BusinessException extends Exception{
	
	private static final long serialVersionUID = 8623520524180856406L;
	private String respCode;
	private String respMsg;
	
	
	
	
	public BusinessException(String respCode, String respMsg) {
		//super();
		this.respCode = respCode;
		this.respMsg = respMsg;
	}
	
	

}
