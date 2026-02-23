package kr.co.sist.day0119;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import temp.Test;


@Controller
public class MainController {
	@Autowired
	private Test test;
	
	@GetMapping("/") // "/"로 들어온 요청은 index.html로 연결한다.
	public String useLoosely() {
		System.out.println("========"+test.getText());
		
		return "index";
	}//method
	
	@GetMapping("/addA")
	public String addCompanyA(MemberDTO mDTO, Model model) {
		Assembly ass = new Assembly();
		Service service = ass.getBeans("A");
		model.addAttribute("msg", service. addMember (mDTO) ? "성공":"실패");
		
		return "/day0119/addResult";
	}//method
	@GetMapping("/addB")
	public String addCompanyB(MemberDTO mDTO, Model model) {
		Assembly ass = new Assembly();
		Service service = ass.getBeans("B");
		model.addAttribute("msg", service. addMember (mDTO) ? "성공":"실패");
		
		return "/day0119/addResult";
	}//method
	
	@GetMapping("/searchA")
	public String searchCompanyA(Model model) {
		Assembly ass = new Assembly();
		Service service = ass.getBeans("A");
		model.addAttribute("data", service.searchAllMember());
		
		return "/day0119/searchResult";
	}//method
	
	@GetMapping("/searchB")
	public String searchCompanyB(Model model) {
		Assembly ass = new Assembly();
		Service service = ass.getBeans("B");
		model.addAttribute("data", service.searchAllMember());
		
		return "/day0119/searchResult";
	}//method
	
}//class
