 package com.barclays.offers.builder;

import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersRequest;

@Component
public class OffersRequestBuilder {

	public EnrollmentRequest buildEnrollmentRequest(OffersRequest offersRequest) {
		// TODO : prepare the EnrollmentRequest with the help of offersrequest
		EnrollmentRequest enrollmentReq=new EnrollmentRequest();
		enrollmentReq.setCardNumber(offersRequest.getCorrelationId());
		offersRequest.setCorrelationId(offersRequest.getCorrelationId());
		//EnrollmentRequest enrollmentReq=new EnrollmentRequest();
		
		return enrollmentReq;
	}

	public CardVerifyRequest buildCardVerifyReq(OffersRequest offersRequest) {
		// TODO Auto-generated method stub
		return null;
	}

	public OffersDaoRequest buildDaoRequest(OffersRequest offersRequest) {
		// TODO Auto-generated method stub
		OffersDaoRequest offersDaoRequest=new OffersDaoRequest();
		offersDaoRequest.setCardNum(offersRequest.getCardNum());
		offersDaoRequest.setClientId(offersRequest.getClientId());
		offersDaoRequest.setChannelId(offersRequest.getChannelId());
		return null;
	}

}
