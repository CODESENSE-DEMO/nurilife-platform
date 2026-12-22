package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StSourceFileService.java
 * @Description : 원천파일 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     임재현         최초생성
 * @ 2019.04.11     최동욱         CSR-2019-0822 상품 개정 반영
 * @ 2023.09.28     이정민         CSR-2023-0656 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StSourceFileService {

	/**
	 * 원천파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStSourceFile(StSourceFileVO vo) throws Exception;

	/**
	 * 원천파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStSourceFile(StSourceFileVO vo) throws Exception;

	/**
	 * 원천파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStSourceFile(StSourceFileVO vo) throws Exception;

	/**
	 * 원천파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileVO
	 * @return 조회한 원천파일
	 * @exception Exception
	 */
	StSourceFileVO retrieveStSourceFile(StSourceFileVO vo) throws Exception;

	/**
	 * 원천파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 목록
	 * @exception Exception
	 */
	List<?> retrieveStSourceFileList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 총 갯수
	 * @exception
	 */
	int retrieveStSourceFileListCnt(CmmDefaultVO searchVO);

}
