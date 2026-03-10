package com.barclays.offers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import org.springframework.web.bind.annotation.RequestMapping;

import com.barclays.offers.enrollment.exception.OffersInvalidRequestDataException;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.service.IOffersService;
import com.barclays.offers.validator.OfferDetailsValidator;
/**
 * 
 * @author dell
 *
 */
@RestController
@RequestMapping("/v1")
public class OfferDetailsController {
   @Autowired
   OfferDetailsValidator offerDetailsValidator;
   
   
   
   @Autowired
   IOffersService offersService;
   
   @GetMapping("/offers/{cardnumber}")
  public  OffersResponse getOffers(@PathVariable("cardnumber")String cardNum,
		   @RequestHeader(name= "clientId", required=false)String clientId,
		   @RequestHeader(name= "channelid", required=false) String channelid,
		   @RequestHeader(name= "msgTs", required=false) String msgTs,
		   @RequestHeader(name= "correlationId", required=false)String correlationId,
		   @RequestHeader(name= "authToken", required=false) String authToken) throws OffersInvalidRequestDataException {
	   
	   OffersRequest offersRequest=new OffersRequest();
	   offersRequest.setCardNum(cardNum);
	   offersRequest.setChannelId(channelid);
	   offersRequest.setClientId(clientId);
	   offersRequest.setCorrelationId(correlationId);
	   offersRequest.setMsgTs(msgTs);
	   offersRequest.setAuthToken(authToken);
	   
	   offerDetailsValidator.validateRequest(offersRequest);
	   
	   OffersResponse offerResponse=offersService.getOffers(offersRequest);
	   
	   
	   return offerResponse;
   }
   }

