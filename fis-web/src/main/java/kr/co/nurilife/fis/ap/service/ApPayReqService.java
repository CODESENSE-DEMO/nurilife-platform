package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApPayReqService.java
 * @Description : 지급요청 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     권혁진         최초생성
 * @ 2020.02.20     황보람         CSR-2020-0382 예외처리 보완
 * @ 2022.12.01     김성훈         CSR-2022-0849 불필요 로그 정리
 * @ 2023.08.10     신미경         CSR-2023-0291 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApPayReqService {

	/**
	 * 지급요청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApPayReq(ApPayReqVO vo) throws Exception;

	/**
	 * 지급요청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApPayReq(ApPayReqVO vo) throws Exception;

	/**
	 * 지급요청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApPayReq(ApPayReqVO vo) throws Exception;

	/**
	 * 지급요청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqVO
	 * @return 조회한 지급요청
	 * @exception Exception
	 */
	ApPayReqVO selectApPayReq(ApPayReqVO vo) throws Exception;

	/**
	 * 지급요청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 목록
	 * @exception Exception
	 */
	List<?> selectApPayReqList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지급요청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 총 갯수
	 * @exception
	 */
	int selectApPayReqListTotCnt(CmmDefaultVO searchVO);

}
