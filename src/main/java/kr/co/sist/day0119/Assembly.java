package kr.co.sist.day0119;

/**
 * 사용할 객체들의 생성 및 의존성 주입하는 일.
 */
public class Assembly {
	public Service getBeans(String selectCompany) {
		Service service =null;
		OracleDAOImpl oDAO = new OracleDAOImpl();
		MySqlDAOImpl mDAO = new MySqlDAOImpl();
		
		if("A".equals(selectCompany)) {
			service = new ACompanyService(oDAO);
		}//end if
		if("B".equals(selectCompany)) {
			//여기서 service를 다른 걸로 지정해주면 다른 서비스를 쓸 수 있다.
			service = new BCompanyService(mDAO);
			
		}//end if
		
		return service;
	}//method
	
	
}//class
