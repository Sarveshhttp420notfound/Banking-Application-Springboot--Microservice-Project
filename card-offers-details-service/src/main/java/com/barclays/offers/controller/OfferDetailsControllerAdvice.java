package com.barclays.offers.controller;

import com.barclays.offers.model.OffersResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import com.barclays.offers.enrollment.exception.OffersInvalidRequestDataException;
import com.barclays.offers.model.StatusBlock;
import com.barclays.offers.enrollment.exception.BusinessException ;
import com.barclays.offers.enrollment.exception.SystemException;
@ControllerAdvice 
public class OfferDetailsControllerAdvice {
	@ExceptionHandler(value=OffersInvalidRequestDataException.class)
	@ResponseBody
	public OffersResponse handleRequestInvalidException(OffersInvalidRequestDataException exception) {
		OffersResponse offersResponse=new OffersResponse();
		StatusBlock statusBlock=new StatusBlock();
		statusBlock.setRespCode(exception.getRespCode());
		statusBlock.setRespMsg(exception.getRespMsg());
		
		offersResponse.setStatusBlock(statusBlock);

		
		return offersResponse;
	}
	
	@ExceptionHandler(value=SystemException.class)
	@ResponseBody
	public OffersResponse handleRequestInvalidException(SystemException exception) {
		OffersResponse offersResponse=new OffersResponse();
		StatusBlock statusBlock=new StatusBlock();
		statusBlock.setRespCode(exception.getRespCode());
		statusBlock.setRespMsg(exception.getRespMsg());
		
		offersResponse.setStatusBlock(statusBlock);

		
		return offersResponse;
	}
	
	@ExceptionHandler(value=BusinessException.class)
	@ResponseBody
	public OffersResponse handleRequestInvalidException(BusinessException exception) {
		OffersResponse offersResponse=new OffersResponse();
		StatusBlock statusBlock=new StatusBlock();
		statusBlock.setRespCode(exception.getRespCode());
		statusBlock.setRespMsg(exception.getRespMsg());
		
		offersResponse.setStatusBlock(statusBlock);

		
		return offersResponse;
	}
	
	@ExceptionHandler(value=Exception.class)
	public OffersResponse handleRequestInvalidException(Exception exception) {
		OffersResponse offersResponse=new OffersResponse();
		StatusBlock statusBlock=new StatusBlock();
		statusBlock.setRespCode(" 8888");
		statusBlock.setRespMsg("unknow errror from service ");
		
		offersResponse.setStatusBlock(statusBlock);

		
		return offersResponse;
	}

}
