package klu.Spring_Boot_MVC_Annotations;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/controller")
public class User_Controller {
  @GetMapping("/hi")
  //@ResponseBody
  
  public String display() {
    
    return "hi controller";
  }
  @GetMapping("/d1")
  //@ResponseBody
  
  public String display1() {
    
    return "controller from display1 method ";
  }
                 //first method
@GetMapping("/d2")
  public String display2() {
  
    return "controller from display2 method"; 
  }

@GetMapping("d3")
public String display3() {
  
  return "controller from display3 method";
}
               //method 2
@GetMapping(value="/d4")
public String display4() {
  
  return "controller from display4 method";
}
                  //method 3
@GetMapping(path="/d5")
public String display5() {
  
  return "controller from display5 method";
}
                    // integers
@GetMapping("d6")
public int display6() {
  
  return 10;
}
  
//with parameter name @RequestParam
@GetMapping("/d9")
//id is stored in temp uid and return the uid(http://localhost:8080/controller/d9?id=12)
public int display9(@RequestParam("id") int uid) {
	return uid;
	
}

@GetMapping("/d11")
	public int display11(@RequestParam("id") int a,@RequestParam("j") int b) {
		return a+b;
}


@GetMapping("/d12")
public int display12(@RequestParam("i") int a,@RequestParam("j") int b) {
	return a-b;
}




//witout parameter name @PathVariable
	@GetMapping("/d10/{id}")
	//id is stored in temp uid and return the uid(http://localhost:8080/controller/d10/100)
	public int display10(@PathVariable("id") int uid1) {
		return uid1;
	}
}