package com.barclays.offers.model;

import lombok.Data;

@Data
public class OfferDetailsDao {
	private String offerId;
	private String name;
	private String imageUrl;
	private String desc;
	private String date;
	private String status;
}
