package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingAtchService.java
 * @Description : 녹취 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     윤태식         최초생성
 * @ 2017.01.08     최동욱         CSR-2017-0538 검색조건 기본값 변경
 * @ 2020.12.03     황보람         CSR-2020-0243 컬럼 추가에 따른 수정
 * @ 2022.08.07     서준호         CSR-2022-0011 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaRecordingAtchService {

	/**
	 * 녹취 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaRecordingAtch(QaRecordingAtchVO vo) throws Exception;

	/**
	 * 녹취 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaRecordingAtch(QaRecordingAtchVO vo) throws Exception;

	/**
	 * 녹취 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaRecordingAtch(QaRecordingAtchVO vo) throws Exception;

	/**
	 * 녹취 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingAtchVO
	 * @return 조회한 녹취 첨부
	 * @exception Exception
	 */
	QaRecordingAtchVO selectQaRecordingAtch(QaRecordingAtchVO vo) throws Exception;

	/**
	 * 녹취 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 첨부 목록
	 * @exception Exception
	 */
	List<?> selectQaRecordingAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 녹취 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 첨부 총 갯수
	 * @exception
	 */
	int selectQaRecordingAtchListTotCnt(CmmDefaultVO searchVO);

}
