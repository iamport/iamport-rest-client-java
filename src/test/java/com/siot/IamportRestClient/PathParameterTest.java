package com.siot.IamportRestClient;

import org.junit.Test;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class PathParameterTest {
	private final Iamport api = new Retrofit.Builder()
			.baseUrl("https://example.test/")
			.addConverterFactory(GsonConverterFactory.create())
			.build().create(Iamport.class);

	@Test
	public void preservesPaymentIdAsOneSegment() {
		assertEquals("/payments/order.1%2F2%25/balance",
				api.balance_by_imp_uid("test", "order.1/2%").request().url().encodedPath());
	}

	@Test
	public void rejectsDotSegmentsDuringRequestConstruction() {
		for (String id : new String[] {".", ".."}) {
			try {
				api.balance_by_imp_uid("test", id).request();
				fail("Expected invalid path segment");
			} catch (IllegalArgumentException expected) {
				// Rejected before dispatch.
			}
		}
	}
}
