package kr.co.sist.useDi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping("/day0120")
@Controller
public class MainController2 {
	
	//@Qualifier("serviceA")
	@Qualifier("serviceB")
	@Autowired(required= false)
	private Service service;
	
	@GetMapping("/addA")
	public String addCompanyA(MemberDTO mDTO, Model model) {
		model.addAttribute("msg", service.addMember(mDTO));
		System.out.println("/day0120/addA호출");
		
		
		return "/day0119/addResult";
	}//method
	@GetMapping("/addB")
	public String addCompanyB(MemberDTO mDTO, Model model) {
		
		return "/day0119/addResult";
	}//method
	
	@GetMapping("/searchA")
	public String searchCompanyA(Model model) {
		
		return "/day0119/searchResult";
	}//method
	
	@GetMapping("/searchB")
	public String searchCompanyB(Model model) {
		
		return "/day0119/searchResult";
	}//method
	
}//class
