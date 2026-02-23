package kr.co.sist.useDi;

import java.util.List;

public interface Service {
	public boolean addMember(MemberDTO mDTO);
	public List<MemberDTO> searchAllMember();
}
