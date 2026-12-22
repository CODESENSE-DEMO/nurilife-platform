package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractMonClsService.java
 * @Description : 계약팩트 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     조은비         최초생성
 * @ 2022.05.24     장혜린         CSR-2022-0393 신규 상품 대응
 * @ 2024.08.16     최동욱         CSR-2024-0058 검색조건 기본값 변경
 * @ 2024.12.03     조은비         CSR-2024-0032 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactContractMonClsService {

	/**
	 * 계약팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/**
	 * 계약팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/**
	 * 계약팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/**
	 * 계약팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractMonClsVO
	 * @return 조회한 계약팩트 월마감
	 * @exception Exception
	 */
	FtFactContractMonClsVO retrieveFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception;

	/**
	 * 계약팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactContractMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 월마감 총 갯수
	 * @exception
	 */
	int retrieveFtFactContractMonClsListCnt(CmmDefaultVO searchVO);

}
