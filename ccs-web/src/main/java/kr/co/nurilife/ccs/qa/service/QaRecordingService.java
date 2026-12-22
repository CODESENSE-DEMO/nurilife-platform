package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingService.java
 * @Description : 녹취 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     윤태식         최초생성
 * @ 2017.03.06     박지영         CSR-2017-0867 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaRecordingService {

	/**
	 * 녹취을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaRecording(QaRecordingVO vo) throws Exception;

	/**
	 * 녹취을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaRecording(QaRecordingVO vo) throws Exception;

	/**
	 * 녹취을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaRecording(QaRecordingVO vo) throws Exception;

	/**
	 * 녹취을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingVO
	 * @return 조회한 녹취
	 * @exception Exception
	 */
	QaRecordingVO selectQaRecording(QaRecordingVO vo) throws Exception;

	/**
	 * 녹취 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 목록
	 * @exception Exception
	 */
	List<?> selectQaRecordingList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 녹취 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 총 갯수
	 * @exception
	 */
	int selectQaRecordingListTotCnt(CmmDefaultVO searchVO);

}
