package kr.co.sist.useDi;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Repository;

@Repository("oracleDAO")
public class OracleDAOImpl implements DAO{

	@Override
	public int insertMember(MemberDTO mDTO) {
		int cnt = new Random().nextInt(2); //0,1로 성공 실패 상황 가정.
		System.out.println("Oracle DBMS insert 수행 "+(cnt==0 ? "실패 " : "성공 ") + mDTO);
		
		return cnt;
	}

	@Override
	public List<MemberDTO> selectAllMember() {
		List<MemberDTO> list = new ArrayList<MemberDTO>();
		
		list.add(new MemberDTO(1,"민병조"));
		list.add(new MemberDTO(2,"이현아"));
		list.add(new MemberDTO(3,"임성우"));
		list.add(new MemberDTO(4,"조나용"));
		
		
		
		return list;
	}

}
