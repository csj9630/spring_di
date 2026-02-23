package kr.co.sist.day0120;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * 
 */
@Component //Spring Container가 bean으로 인식하여 객체화를 singleton(싱글톤)으로 수행하는 에노테이션
@org.springframework.stereotype.Service //서비스 클래스라는 걸 명시 : 클래스명이 같아서 이렇게 나온다.
public class ServiceConstructor {
	
	public String useDAO() {
		return "생성자 의존성 주입";

	}//method
}//class
