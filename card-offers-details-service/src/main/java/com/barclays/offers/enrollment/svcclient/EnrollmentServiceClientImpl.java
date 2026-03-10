package com.barclays.offers.enrollment.svcclient;


import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;

@Component
public class EnrollmentServiceClientImpl implements IEnrollmentServiceClient{

	@Override
	public EnrollmentResponse enrollment(EnrollmentRequest erollmentRequest) {
		// TODO Auto-generated method stub
		RestTemplate restTemplate=new RestTemplate();
		//restTemplate.exchange(url,method,requestEntity,reponseType,uriVariables);
		
		
		
		
		
		
		
		
		
		return null;
	}

}
