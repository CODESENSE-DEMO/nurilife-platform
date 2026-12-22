package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApPayReqNotiService.java
 * @Description : 지급요청 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     황보람         최초생성
 * @ 2018.12.14     강민호         CSR-2018-0266 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApPayReqNotiService {

	/**
	 * 지급요청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApPayReqNoti(ApPayReqNotiVO vo) throws Exception;

	/**
	 * 지급요청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApPayReqNoti(ApPayReqNotiVO vo) throws Exception;

	/**
	 * 지급요청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApPayReqNoti(ApPayReqNotiVO vo) throws Exception;

	/**
	 * 지급요청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqNotiVO
	 * @return 조회한 지급요청 통지
	 * @exception Exception
	 */
	ApPayReqNotiVO selectApPayReqNoti(ApPayReqNotiVO vo) throws Exception;

	/**
	 * 지급요청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 통지 목록
	 * @exception Exception
	 */
	List<?> selectApPayReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지급요청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 통지 총 갯수
	 * @exception
	 */
	int selectApPayReqNotiListTotCnt(CmmDefaultVO searchVO);

}
