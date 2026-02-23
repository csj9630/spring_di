package kr.co.sist.day0120;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * 
 */
@Component //Spring Container가 bean으로 인식하여 객체화를 singleton(싱글톤)으로 수행하는 에노테이션
@org.springframework.stereotype.Service //서비스 클래스라는 걸 명시 : 클래스명이 같아서 이렇게 나온다.
public class Service {
	
	@Autowired //생성자를 정의해주고, Dao 객체를 현재 클래스에서 필수로 만들어지도록 의존성 주입해준다.
	@Qualifier("daoA") //클래스명이 중복될 때 daoA로 한정받아서 쓰겠다는 에노테이션.
	private Dao dao;

//	private Service(Dao dao) {
//		this.dao = dao;
//	}
	
	public String useDAO() {
		return dao.selectMsg();
	}//method
}//class
