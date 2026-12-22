package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyCertIssueDaySumService.java
 * @Description : 증명서발급 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     황보람         최초생성
 * @ 2022.04.22     윤태식         CSR-2022-0029 차세대 전환 대응
 * @ 2023.03.23     박지영         CSR-2023-0364 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyCertIssueDaySumService {

	/**
	 * 증명서발급 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/**
	 * 증명서발급 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/**
	 * 증명서발급 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/**
	 * 증명서발급 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueDaySumVO
	 * @return 조회한 증명서발급 일집계
	 * @exception Exception
	 */
	MyCertIssueDaySumVO retrieveMyCertIssueDaySum(MyCertIssueDaySumVO vo) throws Exception;

	/**
	 * 증명서발급 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveMyCertIssueDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 증명서발급 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 일집계 총 갯수
	 * @exception
	 */
	int retrieveMyCertIssueDaySumListCnt(CmmDefaultVO searchVO);

}
