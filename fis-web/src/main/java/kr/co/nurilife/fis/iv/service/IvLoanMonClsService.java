package kr.co.nurilife.fis.iv.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : IvLoanMonClsService.java
 * @Description : 대출자산 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     최동욱         최초생성
 * @ 2015.11.22     박지영         CSR-2015-0264 불필요 로그 정리
 * @ 2016.04.13     조은비         CSR-2016-0844 운영 오류 수정
 * @ 2017.09.17     정수진         CSR-2017-0601 예외처리 보완
 * @ 2018.01.04     최동욱         CSR-2018-0691 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface IvLoanMonClsService {

	/**
	 * 대출자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertIvLoanMonCls(IvLoanMonClsVO vo) throws Exception;

	/**
	 * 대출자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateIvLoanMonCls(IvLoanMonClsVO vo) throws Exception;

	/**
	 * 대출자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteIvLoanMonCls(IvLoanMonClsVO vo) throws Exception;

	/**
	 * 대출자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanMonClsVO
	 * @return 조회한 대출자산 월마감
	 * @exception Exception
	 */
	IvLoanMonClsVO selectIvLoanMonCls(IvLoanMonClsVO vo) throws Exception;

	/**
	 * 대출자산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 월마감 목록
	 * @exception Exception
	 */
	List<?> selectIvLoanMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 대출자산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 월마감 총 갯수
	 * @exception
	 */
	int selectIvLoanMonClsListTotCnt(CmmDefaultVO searchVO);

}
