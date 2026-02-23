package kr.co.sist.useDi;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Repository;

@Repository("mysqlDAO")
public class MySqlDAOImpl implements DAO{

	@Override
	public int insertMember(MemberDTO mDTO) {
		int cnt = new Random().nextInt(2); //0,1로 성공 실패 상황 가정.
		System.out.println("MySql DBMS insert 수행 "+(cnt==0 ? "실패 " : "성공 ") + mDTO);
		
		return cnt;
	}

	@Override
	public List<MemberDTO> selectAllMember() {
		List<MemberDTO> list = new ArrayList<MemberDTO>();
		
		list.add(new MemberDTO(1,"아비게일"));
		list.add(new MemberDTO(2,"바냐"));
		list.add(new MemberDTO(3,"에스텔"));
		list.add(new MemberDTO(4,"아야"));
		
		
		
		return list;
	}

}
