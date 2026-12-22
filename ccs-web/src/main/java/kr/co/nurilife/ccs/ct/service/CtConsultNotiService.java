package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtConsultNotiService.java
 * @Description : 상담이력 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     서준호         최초생성
 * @ 2015.12.07     윤태식         CSR-2015-0220 컬럼 추가에 따른 수정
 * @ 2017.05.18     서준호         CSR-2017-0590 개인정보 마스킹 적용
 * @ 2020.11.26     임재현         CSR-2020-0210 예외처리 보완
 * @ 2020.11.27     장혜린         CSR-2020-0382 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtConsultNotiService {

	/**
	 * 상담이력 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtConsultNoti(CtConsultNotiVO vo) throws Exception;

	/**
	 * 상담이력 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtConsultNoti(CtConsultNotiVO vo) throws Exception;

	/**
	 * 상담이력 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtConsultNoti(CtConsultNotiVO vo) throws Exception;

	/**
	 * 상담이력 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultNotiVO
	 * @return 조회한 상담이력 통지
	 * @exception Exception
	 */
	CtConsultNotiVO selectCtConsultNoti(CtConsultNotiVO vo) throws Exception;

	/**
	 * 상담이력 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 통지 목록
	 * @exception Exception
	 */
	List<?> selectCtConsultNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담이력 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 통지 총 갯수
	 * @exception
	 */
	int selectCtConsultNotiListTotCnt(CmmDefaultVO searchVO);

}
