package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApTransferFileVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApTransferFileDAO.java
 * @Description : 이체파일에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apTransferFileDAO")
public class ApTransferFileDAO extends EgovAbstractMapper {

	/**
	 * 이체파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileVO
	 * @exception Exception
	 */
	public void insertApTransferFile(ApTransferFileVO vo) throws Exception {
		insert("apTransferFileDAO.insertApTransferFile", vo);
	}

	/**
	 * 이체파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileVO
	 * @exception Exception
	 */
	public void updateApTransferFile(ApTransferFileVO vo) throws Exception {
		update("apTransferFileDAO.updateApTransferFile", vo);
	}

	/**
	 * 이체파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileVO
	 * @exception Exception
	 */
	public void deleteApTransferFile(ApTransferFileVO vo) throws Exception {
		delete("apTransferFileDAO.deleteApTransferFile", vo);
	}

	/**
	 * 이체파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileVO
	 * @return 조회한 이체파일
	 * @exception Exception
	 */
	public ApTransferFileVO selectApTransferFile(ApTransferFileVO vo) throws Exception {
		return (ApTransferFileVO) selectOne("apTransferFileDAO.selectApTransferFile", vo);
	}

	/**
	 * 이체파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 목록
	 * @exception Exception
	 */
	public List<?> selectApTransferFileList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apTransferFileDAO.selectApTransferFileList", searchVO);
	}

	/**
	 * 이체파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 총 갯수
	 * @exception
	 */
	public int selectApTransferFileListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apTransferFileDAO.selectApTransferFileListTotCnt", searchVO);
	}

}
