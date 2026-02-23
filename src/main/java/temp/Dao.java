package temp;

import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

//@Component //Spring Container가 bean으로 인식하여 객체화를 singleton(싱글톤)으로 수행하는 에노테이션 - 클래스명이 유일해야함

@Component("daoB") //클래스명이 중복될 때 식별을 위해 사용.
public class Dao {
	public String selectMsg() {
		return "내일의 온도는 -2	0도입니다.";
	}
}//class
