package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyContInfoChgNotiService.java
 * @Description : 계약정보변경 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     윤태식         최초생성
 * @ 2020.01.03     김성훈         CSR-2020-0453 개인정보 마스킹 적용
 * @ 2020.07.19     오지은         CSR-2020-0193 차세대 전환 대응
 * @ 2020.11.22     정수진         CSR-2020-0514 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyContInfoChgNotiService {

	/**
	 * 계약정보변경 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/**
	 * 계약정보변경 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/**
	 * 계약정보변경 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/**
	 * 계약정보변경 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgNotiVO
	 * @return 조회한 계약정보변경 통지
	 * @exception Exception
	 */
	MyContInfoChgNotiVO retrieveMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/**
	 * 계약정보변경 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveMyContInfoChgNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약정보변경 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 통지 총 갯수
	 * @exception
	 */
	int retrieveMyContInfoChgNotiListCnt(CmmDefaultVO searchVO);

}
