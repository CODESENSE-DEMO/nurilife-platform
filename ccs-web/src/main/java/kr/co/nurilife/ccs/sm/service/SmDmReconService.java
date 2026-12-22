package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmDmReconService.java
 * @Description : 우편발송 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     권혁진         최초생성
 * @ 2021.06.09     박지영         CSR-2021-0706 페이징 오류 수정
 * @ 2021.10.17     장혜린         CSR-2021-0894 예외처리 보완
 * @ 2023.10.25     조은비         CSR-2023-0677 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmDmReconService {

	/**
	 * 우편발송 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmDmRecon(SmDmReconVO vo) throws Exception;

	/**
	 * 우편발송 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmDmRecon(SmDmReconVO vo) throws Exception;

	/**
	 * 우편발송 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmDmRecon(SmDmReconVO vo) throws Exception;

	/**
	 * 우편발송 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmReconVO
	 * @return 조회한 우편발송 대사
	 * @exception Exception
	 */
	SmDmReconVO selectSmDmRecon(SmDmReconVO vo) throws Exception;

	/**
	 * 우편발송 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 대사 목록
	 * @exception Exception
	 */
	List<?> selectSmDmReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 우편발송 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 대사 총 갯수
	 * @exception
	 */
	int selectSmDmReconListTotCnt(CmmDefaultVO searchVO);

}
