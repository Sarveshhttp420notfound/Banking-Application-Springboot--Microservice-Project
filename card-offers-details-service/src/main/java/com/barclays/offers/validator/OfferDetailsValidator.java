package com.barclays.offers.validator;
import org.springframework.stereotype.Component;

import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.enrollment.exception.OffersInvalidRequestDataException;

@Component
public class OfferDetailsValidator {

	public void validateRequest(OffersRequest offersRequest) throws OffersInvalidRequestDataException {
		if(offersRequest.getClientId()==null||" ".equals(offersRequest.getClientId())) {
			throw new OffersInvalidRequestDataException("offsvc001","Client id invalid");
		}
		
		if(offersRequest.getChannelId()==null||" ".equals(offersRequest.getClientId())) {
			throw new OffersInvalidRequestDataException("offsvc002","Channel id invalid");
		}
		
		if(offersRequest.getCardNum()==null||" ".equals(offersRequest.getCardNum())||offersRequest.getCardNum().length()<16) {
			throw new OffersInvalidRequestDataException("offsvc003","Cardnumber invalid");
		}
		
	}

}
