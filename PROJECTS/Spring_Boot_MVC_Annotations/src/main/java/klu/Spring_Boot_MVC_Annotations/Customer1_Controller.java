package klu.Spring_Boot_MVC_Annotations;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class Customer1_Controller {
  //to store the customer data tempary database under list
  
  List<Customer1>
  
  //Customers  to create new customer list
  
  Customers=new ArrayList<Customer1>();
  
  
  //post mapping is used to create or update urls
  @PostMapping("/addcustomer")
  //cust fetching the values
  
  public String getCustomer(@RequestBody Customer1 cust) {
    
  Customers.add(cust);
  
    
    return "customer add successfully" ;
  }
  
  	@GetMapping("/displaycustomer")
  public List<Customer1> viewcustomer(){
	  return Customers;
	  
  }
  
}