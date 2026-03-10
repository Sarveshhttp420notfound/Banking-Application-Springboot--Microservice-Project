package com.barclays.offers.dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.ArrayList;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;
@Primary
@Component
public class MOffersDaoImpl implements IOffersDao{

	@Override
	public OffersDaoResponse getOffers(OffersDaoRequest daoRequest) {
		String dbRespCode="0";
		String dbRespMsg="success";
		
		OffersDaoResponse  offersDaoResponse=new OffersDaoResponse();
		
		List<OfferDetailsDao> offerDaoList=new ArrayList<OfferDetailsDao>();
		
		
		OfferDetailsDao offerDetailsDao=new OfferDetailsDao();
		
		offersDaoResponse.setOfferDaoList(offerDaoList);
		offersDaoResponse.setRespCode("0");
		offersDaoResponse.setRespMsg("success");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		// TODO Auto-generated method stub
		return offersDaoResponse;
	}

}
