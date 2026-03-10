package com.barclays.enrollment.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;

import com.barclays.enrollment.builder.OffersRequestBuilder;
import com.barclays.enrollment.builder.OffersResponseBuilder;
import com.barclays.enrollment.dao.IOffersDao;
import com.barclays.enrollment.model.CardVerifyRequest;
import com.barclays.enrollment.model.CardVerifyResponse;
import com.barclays.enrollment.model.EnrollmentRequest;
import com.barclays.enrollment.model.EnrollmentResponse;
import com.barclays.enrollment.model.OffersRequest;
import com.barclays.enrollment.model.OffersResponse;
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
