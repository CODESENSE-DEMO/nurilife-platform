package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfCommissionMonClsService.java
 * @Description : 모집수수료 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     장혜린         최초생성
 * @ 2022.08.16     조은비         CSR-2022-0591 검색조건 기본값 변경
 * @ 2022.10.19     강민호         CSR-2022-0550 불필요 로그 정리
 * @ 2023.08.10     황보람         CSR-2023-0235 검색조건 기본값 변경
 * @ 2024.03.16     장혜린         CSR-2024-0210 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfCommissionMonClsService {

	/**
	 * 모집수수료 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/**
	 * 모집수수료 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/**
	 * 모집수수료 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/**
	 * 모집수수료 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionMonClsVO
	 * @return 조회한 모집수수료 월마감
	 * @exception Exception
	 */
	PfCommissionMonClsVO retrievePfCommissionMonCls(PfCommissionMonClsVO vo) throws Exception;

	/**
	 * 모집수수료 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 월마감 목록
	 * @exception Exception
	 */
	List<?> retrievePfCommissionMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 모집수수료 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 월마감 총 갯수
	 * @exception
	 */
	int retrievePfCommissionMonClsListCnt(CmmDefaultVO searchVO);

}
