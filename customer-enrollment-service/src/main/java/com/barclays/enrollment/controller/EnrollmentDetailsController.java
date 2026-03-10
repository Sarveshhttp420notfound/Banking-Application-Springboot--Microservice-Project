package com.barclays.enrollment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import org.springframework.web.bind.annotation.RequestMapping;

import com.barclays.enrollment.model.EnrollmentRequest;
import com.barclays.enrollment.model.EnrollmentResponse;
import com.barclays.enrollment.model.OffersRequest;
import com.barclays.enrollment.model.OffersResponse;
import com.barclays.enrollment.service.IOffersService;
import com.barclays.enrollment.validator.OfferDetailsValidator;
/**
 * 
 * @author dell
 *
 */
@RestController
@RequestMapping("/v1")
public class EnrollmentDetailsController {
   @Autowired
   OfferDetailsValidator offerDetailsValidator;
   
   
   
   @Autowired
   IOffersService offersService;
   
   @GetMapping("/enrollment")
  public  EnrollmentResponse enrollment(@RequestBody EnrollmentRequest EnrollmentRequest,
		   @RequestHeader(name= "clientId", required=false)String clientId,
		   @RequestHeader(name= "channelid", required=false) String channelid,
		   @RequestHeader(name= "msgTs", required=false) String msgTs,
		   @RequestHeader(name= "correlationId", required=false)String correlationId,
		   @RequestHeader(name= "authToken", required=false) String authToken) {
	   
	   EnrollmentResponse enrollmentResponse=new EnrollmentResponse();
	   enrollmentResponse.setRespCode("0");
	   enrollmentResponse.setRespMsg("success");
	   enrollmentResponse.setEnrollmentStatus("active");
	   
	   return enrollmentResponse;
   }
   }

