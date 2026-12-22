package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdLeadNotiService.java
 * @Description : 가망고객 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     신미경         최초생성
 * @ 2017.11.01     신미경         CSR-2017-0882 페이징 오류 수정
 * @ 2018.09.13     임재현         CSR-2018-0875 화면 항목 변경
 * @ 2019.02.27     정수진         CSR-2019-0596 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdLeadNotiService {

	/**
	 * 가망고객 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/**
	 * 가망고객 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/**
	 * 가망고객 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/**
	 * 가망고객 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadNotiVO
	 * @return 조회한 가망고객 통지
	 * @exception Exception
	 */
	LdLeadNotiVO retrieveLdLeadNoti(LdLeadNotiVO vo) throws Exception;

	/**
	 * 가망고객 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveLdLeadNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가망고객 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 통지 총 갯수
	 * @exception
	 */
	int retrieveLdLeadNotiListCnt(CmmDefaultVO searchVO);

}
