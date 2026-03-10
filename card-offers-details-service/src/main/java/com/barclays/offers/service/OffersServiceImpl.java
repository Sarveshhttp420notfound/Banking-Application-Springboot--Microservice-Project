package com.barclays.offers.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

import com.barclays.offers.builder.OffersRequestBuilder;
import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.dao.IOffersDao;
import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.verify.svcClient.ICardVerifyServiceClient;
import  com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.CardVerifyRequest ;
import com.barclays.offers.model.CardVerifyResponse;
@Component
public class OffersServiceImpl implements IOffersService {
	
	@Autowired 
	IEnrollmentServiceClient enrollmentServiceClient;
	@Autowired 
	ICardVerifyServiceClient cardVerifySvcClient;
	@Autowired
	IOffersDao offersDao;
	@Autowired
	OffersRequestBuilder requestBuilder;
     @Autowired
     OffersResponseBuilder responseBuilder;
	@Override
	public OffersResponse getOffers(OffersRequest offersRequest) {
		//1.Get the Request from controller
		//2. Prepare the  enrollmentserviceClient request .i.e. convert offersRequest to EnrollmentServiceRequest
		
		
		EnrollmentRequest enrollmentRequest=requestBuilder.buildEnrollmentRequest(offersRequest);
		
		//3. Call EnrollmentServiceClient by sending enrollmentRequest object and get the EnrollmentResponse
		EnrollmentResponse enrollmentResp=enrollmentServiceClient.enrollment(enrollmentRequest);
		//4.apply the business logic on enrollmentResp
		
		//5.prepare the cardVerify request object. i.e. convert offersRequest to CardVerifyRequest
		
	      CardVerifyRequest cardVerifyReq=requestBuilder.buildCardVerifyReq(offersRequest);	
		
		//6. Call cardverify service client by sending cardverifyreq and get the cardverify Response
		
	      CardVerifyResponse cardverifyResp =cardVerifySvcClient.verifyCard(cardVerifyReq);
		
	      //7. Apply businee logic on cardverify response
	      
	      //8.prepaare the reuest for dao object .convert offersrequest to daorequest
	      
	  OffersDaoRequest daoReq=    requestBuilder.buildDaoRequest(offersRequest);
	      
	      //call dao by sending offersDaoReq and get the daoresp
	  
	 OffersDaoResponse daoResp=offersDao.getOffers(daoReq);
	  
	  //10. Apply businesslogic in DaoResponse
	  
	  //11. prepare the OffersResponse
	  OffersResponse offersResp =responseBuilder.buildOffersResp(daoResp,cardverifyResp,enrollmentResp);
	  
	  
	  
	  
	  
	  
	  
	  
	     
		return offersResp;
	}
}
// TODO Auto-generated method stub
/*
 * EnrollmentRequest enrollmentRequest=new EnrollmentRequest();
 * 
 * EnrollmentResponse
 * enrollmentResp=enrollmentServiceClient.enrollment(enrollmentRequest);
 * 
 * CardVerifyRequest cardVerifyReq =new CardVerifyRequest (); CardVerifyResponse
 * cardVerifyRes=cardVerifySvcClient.verifyCard(cardVerifyReq);
 */