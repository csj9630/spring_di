package kr.co.sist.day0119;

import java.util.List;

/**
 * 구현해야 할 DB 업무의 목록을 정의하는 인터페이스.
 */
public interface DAO {
	public int insertMember(MemberDTO mDTO);
	public List<MemberDTO> selectAllMember();
	
	
	
}//interface
