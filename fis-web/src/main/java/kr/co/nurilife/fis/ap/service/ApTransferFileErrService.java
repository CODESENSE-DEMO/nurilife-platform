package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileErrService.java
 * @Description : 이체파일 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2023.04.26     황보람         CSR-2023-0486 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApTransferFileErrService {

	/**
	 * 이체파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApTransferFileErr(ApTransferFileErrVO vo) throws Exception;

	/**
	 * 이체파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApTransferFileErr(ApTransferFileErrVO vo) throws Exception;

	/**
	 * 이체파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApTransferFileErr(ApTransferFileErrVO vo) throws Exception;

	/**
	 * 이체파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileErrVO
	 * @return 조회한 이체파일 오류
	 * @exception Exception
	 */
	ApTransferFileErrVO selectApTransferFileErr(ApTransferFileErrVO vo) throws Exception;

	/**
	 * 이체파일 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 오류 목록
	 * @exception Exception
	 */
	List<?> selectApTransferFileErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이체파일 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 오류 총 갯수
	 * @exception
	 */
	int selectApTransferFileErrListTotCnt(CmmDefaultVO searchVO);

}
