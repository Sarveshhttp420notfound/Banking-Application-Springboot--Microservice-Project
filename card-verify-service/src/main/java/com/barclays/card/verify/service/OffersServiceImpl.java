package com.barclays.card.verify.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

import com.barclays.card.verify.builder.OffersRequestBuilder;
import com.barclays.card.verify.builder.OffersResponseBuilder;
import com.barclays.card.verify.dao.IOffersDao;
import com.barclays.card.verify.model.CardVerifyRequest;
import com.barclays.card.verify.model.CardVerifyResponse;
import com.barclays.card.verify.model.EnrollmentRequest;
import com.barclays.card.verify.model.EnrollmentResponse;
import com.barclays.card.verify.model.OffersRequest;
import com.barclays.card.verify.model.OffersResponse;
//import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
@Component
public class OffersServiceImpl implements IOffersService {
	
	//@Autowired 
	//IEnrollmentServiceClient enrollmentServiceClient;
	//@Autowired 
	//ICardVerifyServiceClient cardVerifySvcClient;
	@Autowired
	IOffersDao offersDao;
	@Autowired
	OffersRequestBuilder offersRequestBuilder;
     @Autowired
     OffersResponseBuilder offersResponseBuilder;
	@Override
	public OffersResponse getOffers(OffersRequest offersRequest) {
		// TODO Auto-generated method stub
		EnrollmentRequest enrollmentRequest=new EnrollmentRequest();
		
		//EnrollmentResponse enrollmentResp=enrollmentServiceClient.enrollment(enrollmentRequest);
		
		CardVerifyRequest cardVerifyReq =new CardVerifyRequest ();
		//CardVerifyResponse cardVerifyRes=cardVerifySvcClient.verifyCard(cardVerifyReq);
		return null;
	}
}
