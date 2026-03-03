package klu.Spring_DI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {

	
	
	@Value("klu")
	String street;
	@Value("vij")
	String city;
	
	//default constructor
		public Address() {
			
		}
		
		

	public Address(String street, String city) {
		super();
		this.street = street;
		this.city = city;
	}



	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}



	@Override
	public String toString() {
		return "Address [street=" + street + ", city=" + city + "]";
	}
	
	
	
	
}
