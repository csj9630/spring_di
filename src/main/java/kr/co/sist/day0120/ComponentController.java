package kr.co.sist.day0120;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Controller : 웹 어플리케이션 컨텍스트라는 스프링 컨테이너에서 url을 받는 컨트롤러로 인식을 해야한다.
 * 이 클래스를 웹 요청을 처리하는 bean으로 인식하게 하는 에노테이션
 */
@RequestMapping("/day0120")
@Controller
public class ComponentController {
	
	@Autowired
	private Service service;
	
	@Autowired
	private ServiceField sf; //field 의존성 주입
	
	
	private ServiceConstructor sc;
	@Autowired // 생성자 의존성 주입인 경우 AutoWired를 생략할 수 있다.
	public ComponentController(ServiceConstructor sc) {//생성자 의존성 주입
		this.sc =sc;
	}//constructor

	
	private ServiceSetter ss;
	
	@Autowired //setter 의존성 주입
	public void setSs(ServiceSetter ss) {
		this.ss = ss;
	}


	@GetMapping("/useDi")
	public String useService(Model model) {
		
		System.out.println(sf + " / "+sf.useDAO());//field 의존성 주입
		System.out.println(sc + " / "+sc.useDAO());//생성자 의존성 주입
		System.out.println(ss + " / "+ss.useDAO());//setter 의존성 주입
		
		
		model.addAttribute("msg",service.useDAO());
		
		return "/day0120/resultDi";
	}//method

}//class
