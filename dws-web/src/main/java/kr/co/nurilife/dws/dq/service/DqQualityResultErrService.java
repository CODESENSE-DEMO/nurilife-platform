package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityResultErrService.java
 * @Description : 품질점검결과 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     임재현         최초생성
 * @ 2018.03.24     임재현         CSR-2018-0538 개인정보 마스킹 적용
 * @ 2020.06.03     서준호         CSR-2020-0493 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityResultErrService {

	/**
	 * 품질점검결과 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/**
	 * 품질점검결과 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/**
	 * 품질점검결과 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/**
	 * 품질점검결과 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultErrVO
	 * @return 조회한 품질점검결과 오류
	 * @exception Exception
	 */
	DqQualityResultErrVO retrieveDqQualityResultErr(DqQualityResultErrVO vo) throws Exception;

	/**
	 * 품질점검결과 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityResultErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질점검결과 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 오류 총 갯수
	 * @exception
	 */
	int retrieveDqQualityResultErrListCnt(CmmDefaultVO searchVO);

}
