package kr.co.nurilife.nbs.cmm.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CmmFileService.java
 * @Description : 첨부파일 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.21     최동욱         최초생성
 * @ 2018.03.06     조은비         CSR-2018-0689 권한 체크 추가
 * @ 2018.10.02     김성훈         CSR-2018-0595 정렬순서 변경
 * @ 2020.07.17     서준호         CSR-2020-0891 화면 항목 변경
 * @ 2024.11.02     강민호         CSR-2024-0652 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmmFileService {

	/**
	 * 첨부파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmFileVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCmmFile(CmmFileVO vo) throws Exception;

	/**
	 * 첨부파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmFileVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCmmFile(CmmFileVO vo) throws Exception;

	/**
	 * 첨부파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmFileVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCmmFile(CmmFileVO vo) throws Exception;

	/**
	 * 첨부파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmFileVO
	 * @return 조회한 첨부파일
	 * @exception Exception
	 */
	CmmFileVO selectCmmFile(CmmFileVO vo) throws Exception;

	/**
	 * 첨부파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 첨부파일 목록
	 * @exception Exception
	 */
	List<?> selectCmmFileList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 첨부파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 첨부파일 총 갯수
	 * @exception
	 */
	int selectCmmFileListTotCnt(CmmDefaultVO searchVO);

}
