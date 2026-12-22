package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileHistService.java
 * @Description : 이체파일 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     권혁진         최초생성
 * @ 2014.10.19     조은비         CSR-2014-0505 신규 상품 대응
 * @ 2023.08.26     김성훈         CSR-2023-0707 차세대 전환 대응
 * @ 2024.12.09     장혜린         CSR-2024-0515 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApTransferFileHistService {

	/**
	 * 이체파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApTransferFileHist(ApTransferFileHistVO vo) throws Exception;

	/**
	 * 이체파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApTransferFileHist(ApTransferFileHistVO vo) throws Exception;

	/**
	 * 이체파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApTransferFileHist(ApTransferFileHistVO vo) throws Exception;

	/**
	 * 이체파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileHistVO
	 * @return 조회한 이체파일 변경이력
	 * @exception Exception
	 */
	ApTransferFileHistVO selectApTransferFileHist(ApTransferFileHistVO vo) throws Exception;

	/**
	 * 이체파일 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectApTransferFileHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이체파일 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 변경이력 총 갯수
	 * @exception
	 */
	int selectApTransferFileHistListTotCnt(CmmDefaultVO searchVO);

}
