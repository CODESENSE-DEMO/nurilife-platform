package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingErrService.java
 * @Description : 녹취 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     서준호         최초생성
 * @ 2024.09.22     정수진         CSR-2024-0242 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaRecordingErrService {

	/**
	 * 녹취 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaRecordingErr(QaRecordingErrVO vo) throws Exception;

	/**
	 * 녹취 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaRecordingErr(QaRecordingErrVO vo) throws Exception;

	/**
	 * 녹취 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaRecordingErr(QaRecordingErrVO vo) throws Exception;

	/**
	 * 녹취 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingErrVO
	 * @return 조회한 녹취 오류
	 * @exception Exception
	 */
	QaRecordingErrVO selectQaRecordingErr(QaRecordingErrVO vo) throws Exception;

	/**
	 * 녹취 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 오류 목록
	 * @exception Exception
	 */
	List<?> selectQaRecordingErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 녹취 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 오류 총 갯수
	 * @exception
	 */
	int selectQaRecordingErrListTotCnt(CmmDefaultVO searchVO);

}
