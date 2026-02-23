package kr.co.sist.useDi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

@org.springframework.stereotype.Service("serviceB")
public class BCompanyService implements Service {
	
	@Qualifier("mysqlDAO")
	@Autowired
	private DAO dao;
	
	/**
	 * 생성자 의존성 주입 - 서비스가 돌아가려면 DAO가 필수라는 걸 기술
	 * @param dao
	 */
	/*
	 * public BCompanyService(DAO dao) { this.dao = dao; }
	 */
	
	@Override
	public boolean addMember(MemberDTO mDTO) {
		int cnt=dao.insertMember(mDTO);
		
		return cnt == 1;
	}

	@Override
	public List<MemberDTO> searchAllMember() {
		List<MemberDTO> list=dao.selectAllMember();
		for( MemberDTO mDTO : list ) {
			mDTO.setName (mDTO.getName ()+"님");
		}//end for
		
		return list;
	}//method
	
}
