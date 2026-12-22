package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcVisitDaySumService.java
 * @Description : 방문활동 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     오지은         최초생성
 * @ 2016.03.06     한승우         CSR-2016-0208 불필요 로그 정리
 * @ 2022.05.01     정수진         CSR-2022-0211 신규 상품 대응
 * @ 2022.05.01     황보람         CSR-2022-0646 금감원 지적사항 반영
 * @ 2024.10.01     최동욱         CSR-2024-0007 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcVisitDaySumService {

	/**
	 * 방문활동 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/**
	 * 방문활동 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/**
	 * 방문활동 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/**
	 * 방문활동 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitDaySumVO
	 * @return 조회한 방문활동 일집계
	 * @exception Exception
	 */
	AcVisitDaySumVO retrieveAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/**
	 * 방문활동 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveAcVisitDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 방문활동 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 일집계 총 갯수
	 * @exception
	 */
	int retrieveAcVisitDaySumListCnt(CmmDefaultVO searchVO);

}
