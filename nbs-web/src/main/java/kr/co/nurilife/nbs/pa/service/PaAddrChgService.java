package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaAddrChgService.java
 * @Description : 주소변경 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     윤태식         최초생성
 * @ 2022.11.17     오지은         CSR-2022-0054 조회조건 추가
 * @ 2023.01.12     정수진         CSR-2023-0474 컬럼 추가에 따른 수정
 * @ 2023.02.04     김성훈         CSR-2023-0226 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaAddrChgService {

	/**
	 * 주소변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaAddrChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaAddrChg(PaAddrChgVO vo) throws Exception;

	/**
	 * 주소변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaAddrChgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaAddrChg(PaAddrChgVO vo) throws Exception;

	/**
	 * 주소변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaAddrChgVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaAddrChg(PaAddrChgVO vo) throws Exception;

	/**
	 * 주소변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaAddrChgVO
	 * @return 조회한 주소변경
	 * @exception Exception
	 */
	PaAddrChgVO retrievePaAddrChg(PaAddrChgVO vo) throws Exception;

	/**
	 * 주소변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주소변경 목록
	 * @exception Exception
	 */
	List<?> retrievePaAddrChgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 주소변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 주소변경 총 갯수
	 * @exception
	 */
	int retrievePaAddrChgListCnt(CmmDefaultVO searchVO);

}
