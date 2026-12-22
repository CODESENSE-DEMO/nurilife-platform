package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApTransferFileHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApTransferFileHistDAO.java
 * @Description : 이체파일 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     황보람         최초생성
 * @ 2020.09.09     황보람         CSR-2020-0702 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apTransferFileHistDAO")
public class ApTransferFileHistDAO extends EgovAbstractMapper {

	/**
	 * 이체파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileHistVO
	 * @exception Exception
	 */
	public void insertApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		insert("apTransferFileHistDAO.insertApTransferFileHist", vo);
	}

	/**
	 * 이체파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileHistVO
	 * @exception Exception
	 */
	public void updateApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		update("apTransferFileHistDAO.updateApTransferFileHist", vo);
	}

	/**
	 * 이체파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileHistVO
	 * @exception Exception
	 */
	public void deleteApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		delete("apTransferFileHistDAO.deleteApTransferFileHist", vo);
	}

	/**
	 * 이체파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileHistVO
	 * @return 조회한 이체파일 변경이력
	 * @exception Exception
	 */
	public ApTransferFileHistVO selectApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		return (ApTransferFileHistVO) selectOne("apTransferFileHistDAO.selectApTransferFileHist", vo);
	}

	/**
	 * 이체파일 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectApTransferFileHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apTransferFileHistDAO.selectApTransferFileHistList", searchVO);
	}

	/**
	 * 이체파일 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 변경이력 총 갯수
	 * @exception
	 */
	public int selectApTransferFileHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apTransferFileHistDAO.selectApTransferFileHistListTotCnt", searchVO);
	}

}
