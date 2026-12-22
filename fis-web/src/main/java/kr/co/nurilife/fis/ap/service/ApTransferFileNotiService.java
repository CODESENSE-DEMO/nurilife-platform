package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileNotiService.java
 * @Description : 이체파일 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     임재현         최초생성
 * @ 2019.04.17     김성훈         CSR-2019-0775 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApTransferFileNotiService {

	/**
	 * 이체파일 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception;

	/**
	 * 이체파일 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception;

	/**
	 * 이체파일 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception;

	/**
	 * 이체파일 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileNotiVO
	 * @return 조회한 이체파일 통지
	 * @exception Exception
	 */
	ApTransferFileNotiVO selectApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception;

	/**
	 * 이체파일 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 통지 목록
	 * @exception Exception
	 */
	List<?> selectApTransferFileNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이체파일 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 통지 총 갯수
	 * @exception
	 */
	int selectApTransferFileNotiListTotCnt(CmmDefaultVO searchVO);

}
