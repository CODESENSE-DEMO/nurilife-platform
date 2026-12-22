package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfCommissionDtlService.java
 * @Description : 모집수수료 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     김성훈         최초생성
 * @ 2017.07.12     한승우         CSR-2017-0795 조회조건 추가
 * @ 2020.04.13     신미경         CSR-2020-0072 운영 오류 수정
 * @ 2022.09.09     임재현         CSR-2022-0110 화면 항목 변경
 * @ 2023.08.27     황보람         CSR-2023-0207 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfCommissionDtlService {

	/**
	 * 모집수수료 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/**
	 * 모집수수료 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/**
	 * 모집수수료 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/**
	 * 모집수수료 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionDtlVO
	 * @return 조회한 모집수수료 상세
	 * @exception Exception
	 */
	PfCommissionDtlVO retrievePfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/**
	 * 모집수수료 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 상세 목록
	 * @exception Exception
	 */
	List<?> retrievePfCommissionDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 모집수수료 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 상세 총 갯수
	 * @exception
	 */
	int retrievePfCommissionDtlListCnt(CmmDefaultVO searchVO);

}
