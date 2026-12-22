package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApTransferFileReconService.java
 * @Description : 이체파일 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     한승우         최초생성
 * @ 2022.04.23     오지은         CSR-2022-0071 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApTransferFileReconService {

	/**
	 * 이체파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApTransferFileRecon(ApTransferFileReconVO vo) throws Exception;

	/**
	 * 이체파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApTransferFileRecon(ApTransferFileReconVO vo) throws Exception;

	/**
	 * 이체파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApTransferFileRecon(ApTransferFileReconVO vo) throws Exception;

	/**
	 * 이체파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileReconVO
	 * @return 조회한 이체파일 대사
	 * @exception Exception
	 */
	ApTransferFileReconVO selectApTransferFileRecon(ApTransferFileReconVO vo) throws Exception;

	/**
	 * 이체파일 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 대사 목록
	 * @exception Exception
	 */
	List<?> selectApTransferFileReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이체파일 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 대사 총 갯수
	 * @exception
	 */
	int selectApTransferFileReconListTotCnt(CmmDefaultVO searchVO);

}
