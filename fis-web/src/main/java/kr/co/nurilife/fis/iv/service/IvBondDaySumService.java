package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvBondDaySumService.java
 * @Description : 채권투자 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     조은비         최초생성
 * @ 2013.01.15     한승우         CSR-2013-0525 권한 체크 추가
 * @ 2016.03.28     서준호         CSR-2016-0020 개인정보 마스킹 적용
 * @ 2018.03.16     황보람         CSR-2018-0234 차세대 전환 대응
 * @ 2024.09.10     조은비         CSR-2024-0060 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvBondDaySumService {

	/**
	 * 채권투자 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvBondDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvBondDaySum(IvBondDaySumVO vo) throws Exception;

	/**
	 * 채권투자 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvBondDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvBondDaySum(IvBondDaySumVO vo) throws Exception;

	/**
	 * 채권투자 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvBondDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvBondDaySum(IvBondDaySumVO vo) throws Exception;

	/**
	 * 채권투자 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvBondDaySumVO
	 * @return 조회한 채권투자 일집계
	 * @exception Exception
	 */
	IvBondDaySumVO selectIvBondDaySum(IvBondDaySumVO vo) throws Exception;

	/**
	 * 채권투자 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 일집계 목록
	 * @exception Exception
	 */
	List<?> selectIvBondDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 채권투자 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 채권투자 일집계 총 갯수
	 * @exception
	 */
	int selectIvBondDaySumListTotCnt(CmmDefaultVO searchVO);

}
