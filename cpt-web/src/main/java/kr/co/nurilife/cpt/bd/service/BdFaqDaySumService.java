package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdFaqDaySumService.java
 * @Description : 자주묻는질문 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     임재현         최초생성
 * @ 2019.03.08     장혜린         CSR-2019-0069 상품 개정 반영
 * @ 2020.07.20     임재현         CSR-2020-0388 신규 상품 대응
 * @ 2021.03.25     조은비         CSR-2021-0208 검색조건 기본값 변경
 * @ 2024.09.16     윤태식         CSR-2024-0036 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdFaqDaySumService {

	/**
	 * 자주묻는질문 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/**
	 * 자주묻는질문 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/**
	 * 자주묻는질문 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/**
	 * 자주묻는질문 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqDaySumVO
	 * @return 조회한 자주묻는질문 일집계
	 * @exception Exception
	 */
	BdFaqDaySumVO retrieveBdFaqDaySum(BdFaqDaySumVO vo) throws Exception;

	/**
	 * 자주묻는질문 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveBdFaqDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자주묻는질문 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 일집계 총 갯수
	 * @exception
	 */
	int retrieveBdFaqDaySumListCnt(CmmDefaultVO searchVO);

}
