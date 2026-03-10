package com.barclays.offers.builder;
import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyResponse;
import com.barclays.offers.model.EnrollmentResponse;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.OffersResponse;
import java.util.List;
import com.barclays.offers.model.OfferDetails;
import java.util.ArrayList;

//Description: prepare theOffersResponse with the help of daoResp
@Component
public class OffersResponseBuilder {

	public OffersResponse buildOffersResp(OffersDaoResponse daoResp, CardVerifyResponse cardverifyResp,
			EnrollmentResponse enrollmentResp) {
		OffersResponse offersResponse=new OffersResponse();
		List<OfferDetails> offersList=new ArrayList<OfferDetails>();
		for(OfferDetailsDao offerDaoDtls:daoResp.getOfferDaoList()) {
			 OfferDetails offerDetails=new OfferDetails();
			 offerDetails.setDate(offerDetails.getDate());
			 offerDetails.setDesc(offerDetails.getDesc());
			 offerDetails.setDate(offerDetails.getImageUrl());
			 offerDetails.setDate(offerDetails.getName());
			 offerDetails.setDate(offerDetails.getOfferId());
			 offerDetails.setDate(offerDetails.getStatus());
			 offersList.add(offerDetails);
		}
		
		offersResponse.setOffers(offersList);
		
		return offersResponse;
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	

}
