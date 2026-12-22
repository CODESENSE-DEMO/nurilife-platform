package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityResultNotiService.java
 * @Description : 품질점검결과 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     정수진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityResultNotiService {

	/**
	 * 품질점검결과 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityResultNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/**
	 * 품질점검결과 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityResultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/**
	 * 품질점검결과 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityResultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/**
	 * 품질점검결과 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityResultNotiVO
	 * @return 조회한 품질점검결과 통지
	 * @exception Exception
	 */
	DqQualityResultNotiVO retrieveDqQualityResultNoti(DqQualityResultNotiVO vo) throws Exception;

	/**
	 * 품질점검결과 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityResultNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질점검결과 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질점검결과 통지 총 갯수
	 * @exception
	 */
	int retrieveDqQualityResultNotiListCnt(CmmDefaultVO searchVO);

}
