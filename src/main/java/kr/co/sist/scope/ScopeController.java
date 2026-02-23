package kr.co.sist.scope;

import java.io.UnsupportedEncodingException;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/day0120")
@Controller
public class ScopeController {
	
	//.properties의 값을 가져오기.
	@Value("${user.upload-dir}")
	private String uploadDir;
	@Value("${prog.version}")
	private String version;
	@Value("${prog.date}")
	private String date;
	@Value("${prog.dev}")
	private String devName;

	
	
	

	@Autowired
	//private ScopeService ss;
	private ObjectProvider<ScopeService> scopeServiceProvider;
	
	@GetMapping("/useScope")
	public String useScope(Model model, String name, String addr) {
		//지연된 조회 : 객체가 필요한 순간에 객체를 생성하고 꺼내온다.
		ScopeService  ss = scopeServiceProvider.getObject(); 

		System.out.println(uploadDir);
		System.out.println(version);
		System.out.println(date);
		try {
			System.out.println(new String(devName.getBytes("8859_1"),"UTF-8"));
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		System.out.println("--------ScopeService 객체의 주소--------- : "+ss);
		
		ss.setName(name); //이름은 반드시 입력
		
		if(addr != null && !"".equals(addr)) { // 주소는 선택 입력
			ss.setAddr(addr);			
		}
		System.out.println("--------"+ss.getName() + " / "+ ss.getAddr()+ "---------");
		
		model.addAttribute("msg", ss.msg());
		return "/day0120/resultDi";
	}
}
