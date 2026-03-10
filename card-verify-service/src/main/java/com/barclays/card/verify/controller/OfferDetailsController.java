package com.barclays.card.verify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import org.springframework.web.bind.annotation.RequestMapping;

import com.barclays.card.verify.model.OffersRequest;
import com.barclays.card.verify.model.OffersResponse;
import com.barclays.card.verify.service.IOffersService;
import com.barclays.card.verify.validator.OfferDetailsValidator;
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
   
   @GetMapping("/Offers/{cardnumber}")
  public  OffersResponse getOffers(@PathVariable("cardnumber")String cardNum,
		   @RequestHeader(name= "clientId", required=false)String clientId,
		   @RequestHeader(name= "channelid", required=false) String channelid,
		   @RequestHeader(name= "msgTs", required=false) String msgTs,
		   @RequestHeader(name= "correlationId", required=false)String correlationId,
		   @RequestHeader(name= "authToken", required=false) String authToken) {
	   
	   OffersRequest offersRequest=new OffersRequest();
	   offerDetailsValidator.validateRequest(offersRequest);
	   
	   OffersResponse offerResponse=offersService.getOffers(offersRequest);
	   
	   
	   return null;
   }
   }

