package kr.co.sist.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import lombok.Getter;
import lombok.Setter;

@Scope("prototype")
//@Scope("Singletone")
@Setter
@Getter
@Service
public class ScopeService {
	private String name,addr; //서비스 객체가 하나로 만들어지고, 상태를 가지게 된다.
	//원래 정보 저장은 DB에만 되어야 하는데 객체에 저장되면 상태를 가진다고 말하며 웹은 기본 무상태다.
	//상태를 가지면 이전 접속자의 입력 값을 다음 접속자가 사용하게 된다(싱글톤이니까)
	
	public String msg() {
		return getName()+"/"+getAddr()+ "/ 화요일";
	}
}
