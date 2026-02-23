package kr.co.sist.useDi;

import java.io.UnsupportedEncodingException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;

@org.springframework.stereotype.Service("serviceA")
public class ACompanyService implements Service {

	//외부 파일 의존성 주입 : .properties의 값을 가져오기.
		@Value("${user.upload-dir}")
		private String uploadDir;
		@Value("${prog.version}")
		private String version;
		@Value("${prog.date}")
		private String date;
		@Value("${prog.dev}")
		private String devName;

	
	
	@Qualifier("oracleDAO")
	@Autowired
	private DAO dao;
	
	/**
	 * 생성자 의존성 주입 - 서비스가 돌아가려면 DAO가 필수라는 걸 기술
	 * @param dao
	 */
	/*
	 * public ACompanyService(DAO dao) { this.dao = dao; }
	 */
	
	@Override
	public boolean addMember(MemberDTO mDTO) {
		int cnt=dao. insertMember (mDTO);

		System.out.println(uploadDir);
		System.out.println(version);
		System.out.println(date);
		try {
			System.out.println(new String(devName.getBytes("8859_1"),"UTF-8"));
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return cnt == 1;
	}

	@Override
	public List<MemberDTO> searchAllMember() {
		return dao.selectAllMember();
	}

}
