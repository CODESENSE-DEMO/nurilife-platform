package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingTrgtService.java
 * @Description : 녹취 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     윤태식         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaRecordingTrgtService {

	/**
	 * 녹취 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception;

	/**
	 * 녹취 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception;

	/**
	 * 녹취 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception;

	/**
	 * 녹취 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingTrgtVO
	 * @return 조회한 녹취 처리대상
	 * @exception Exception
	 */
	QaRecordingTrgtVO selectQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception;

	/**
	 * 녹취 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectQaRecordingTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 녹취 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 처리대상 총 갯수
	 * @exception
	 */
	int selectQaRecordingTrgtListTotCnt(CmmDefaultVO searchVO);

}
