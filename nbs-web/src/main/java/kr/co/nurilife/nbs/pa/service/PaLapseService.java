package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaLapseService.java
 * @Description : 실효 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     최동욱         최초생성
 * @ 2018.02.10     임재현         CSR-2018-0399 운영 오류 수정
 * @ 2023.10.04     권혁진         CSR-2023-0614 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaLapseService {

	/**
	 * 실효을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaLapseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaLapse(PaLapseVO vo) throws Exception;

	/**
	 * 실효을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaLapseVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaLapse(PaLapseVO vo) throws Exception;

	/**
	 * 실효을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaLapseVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaLapse(PaLapseVO vo) throws Exception;

	/**
	 * 실효을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLapseVO
	 * @return 조회한 실효
	 * @exception Exception
	 */
	PaLapseVO retrievePaLapse(PaLapseVO vo) throws Exception;

	/**
	 * 실효 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 실효 목록
	 * @exception Exception
	 */
	List<?> retrievePaLapseList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 실효 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 실효 총 갯수
	 * @exception
	 */
	int retrievePaLapseListCnt(CmmDefaultVO searchVO);

}
