package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvFundDaySumService.java
 * @Description : 수익증권 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     윤태식         최초생성
 * @ 2013.03.27     김성훈         CSR-2013-0116 페이징 오류 수정
 * @ 2017.04.11     정수진         CSR-2017-0100 성능 개선(인덱스 힌트 추가)
 * @ 2019.11.07     서준호         CSR-2019-0072 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvFundDaySumService {

	/**
	 * 수익증권 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvFundDaySum(IvFundDaySumVO vo) throws Exception;

	/**
	 * 수익증권 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvFundDaySum(IvFundDaySumVO vo) throws Exception;

	/**
	 * 수익증권 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvFundDaySum(IvFundDaySumVO vo) throws Exception;

	/**
	 * 수익증권 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundDaySumVO
	 * @return 조회한 수익증권 일집계
	 * @exception Exception
	 */
	IvFundDaySumVO selectIvFundDaySum(IvFundDaySumVO vo) throws Exception;

	/**
	 * 수익증권 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 일집계 목록
	 * @exception Exception
	 */
	List<?> selectIvFundDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수익증권 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 일집계 총 갯수
	 * @exception
	 */
	int selectIvFundDaySumListTotCnt(CmmDefaultVO searchVO);

}
