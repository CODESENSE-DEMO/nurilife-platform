package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaRecordingHistService.java
 * @Description : 녹취 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     임재현         최초생성
 * @ 2014.07.02     권혁진         CSR-2014-0716 화면 항목 변경
 * @ 2016.09.28     정수진         CSR-2016-0616 신규 상품 대응
 * @ 2018.06.21     임재현         CSR-2018-0710 컬럼 추가에 따른 수정
 * @ 2021.03.17     강민호         CSR-2021-0555 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaRecordingHistService {

	/**
	 * 녹취 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaRecordingHist(QaRecordingHistVO vo) throws Exception;

	/**
	 * 녹취 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaRecordingHist(QaRecordingHistVO vo) throws Exception;

	/**
	 * 녹취 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaRecordingHist(QaRecordingHistVO vo) throws Exception;

	/**
	 * 녹취 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingHistVO
	 * @return 조회한 녹취 변경이력
	 * @exception Exception
	 */
	QaRecordingHistVO selectQaRecordingHist(QaRecordingHistVO vo) throws Exception;

	/**
	 * 녹취 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectQaRecordingHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 녹취 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 변경이력 총 갯수
	 * @exception
	 */
	int selectQaRecordingHistListTotCnt(CmmDefaultVO searchVO);

}
