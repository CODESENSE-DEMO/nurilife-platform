package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactPremiumMonClsService.java
 * @Description : 수입보험료팩트 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     이정민         최초생성
 * @ 2018.04.26     박지영         CSR-2018-0625 예외처리 보완
 * @ 2020.09.26     한승우         CSR-2020-0277 성능 개선(인덱스 힌트 추가)
 * @ 2023.01.28     최동욱         CSR-2023-0226 화면 항목 변경
 * @ 2024.06.02     서준호         CSR-2024-0314 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactPremiumMonClsService {

	/**
	 * 수입보험료팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/**
	 * 수입보험료팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/**
	 * 수입보험료팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/**
	 * 수입보험료팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumMonClsVO
	 * @return 조회한 수입보험료팩트 월마감
	 * @exception Exception
	 */
	FtFactPremiumMonClsVO retrieveFtFactPremiumMonCls(FtFactPremiumMonClsVO vo) throws Exception;

	/**
	 * 수입보험료팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactPremiumMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수입보험료팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 월마감 총 갯수
	 * @exception
	 */
	int retrieveFtFactPremiumMonClsListCnt(CmmDefaultVO searchVO);

}
