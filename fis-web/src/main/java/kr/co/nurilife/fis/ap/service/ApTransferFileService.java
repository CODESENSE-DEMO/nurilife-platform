package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileService.java
 * @Description : 이체파일 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     임재현         최초생성
 * @ 2023.09.19     황보람         CSR-2023-0409 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApTransferFileService {

	/**
	 * 이체파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApTransferFile(ApTransferFileVO vo) throws Exception;

	/**
	 * 이체파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApTransferFile(ApTransferFileVO vo) throws Exception;

	/**
	 * 이체파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApTransferFile(ApTransferFileVO vo) throws Exception;

	/**
	 * 이체파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileVO
	 * @return 조회한 이체파일
	 * @exception Exception
	 */
	ApTransferFileVO selectApTransferFile(ApTransferFileVO vo) throws Exception;

	/**
	 * 이체파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 목록
	 * @exception Exception
	 */
	List<?> selectApTransferFileList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이체파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 총 갯수
	 * @exception
	 */
	int selectApTransferFileListTotCnt(CmmDefaultVO searchVO);

}
