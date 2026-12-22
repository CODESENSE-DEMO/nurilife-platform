package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StSourceFileErrService.java
 * @Description : 원천파일 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     강민호         최초생성
 * @ 2019.04.11     김성훈         CSR-2019-0224 불필요 로그 정리
 * @ 2020.07.01     서준호         CSR-2020-0713 화면 항목 변경
 * @ 2022.09.15     서준호         CSR-2022-0267 차세대 전환 대응
 * @ 2023.02.02     서준호         CSR-2023-0085 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StSourceFileErrService {

	/**
	 * 원천파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/**
	 * 원천파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/**
	 * 원천파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/**
	 * 원천파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileErrVO
	 * @return 조회한 원천파일 오류
	 * @exception Exception
	 */
	StSourceFileErrVO retrieveStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/**
	 * 원천파일 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveStSourceFileErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천파일 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 오류 총 갯수
	 * @exception
	 */
	int retrieveStSourceFileErrListCnt(CmmDefaultVO searchVO);

}
