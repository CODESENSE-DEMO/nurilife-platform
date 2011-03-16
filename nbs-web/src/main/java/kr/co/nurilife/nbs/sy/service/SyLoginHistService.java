package kr.co.nurilife.nbs.sy.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyLoginHistService.java
 * @Description : 접속이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     박지영         최초생성
 * @ 2013.01.01     최동욱         CSR-2013-0540 성능 개선(인덱스 힌트 추가)
 * @ 2016.09.15     윤태식         CSR-2016-0681 차세대 전환 대응
 * @ 2024.01.01     권혁진         CSR-2024-0791 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SyLoginHistService {

	/**
	 * 접속이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyLoginHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSyLoginHist(SyLoginHistVO vo) throws Exception;

	/**
	 * 접속이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyLoginHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSyLoginHist(SyLoginHistVO vo) throws Exception;

	/**
	 * 접속이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyLoginHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSyLoginHist(SyLoginHistVO vo) throws Exception;

	/**
	 * 접속이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyLoginHistVO
	 * @return 조회한 접속이력
	 * @exception Exception
	 */
	SyLoginHistVO selectSyLoginHist(SyLoginHistVO vo) throws Exception;

	/**
	 * 접속이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 접속이력 목록
	 * @exception Exception
	 */
	List<?> selectSyLoginHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 접속이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 접속이력 총 갯수
	 * @exception
	 */
	int selectSyLoginHistListTotCnt(CmmDefaultVO searchVO);

}
