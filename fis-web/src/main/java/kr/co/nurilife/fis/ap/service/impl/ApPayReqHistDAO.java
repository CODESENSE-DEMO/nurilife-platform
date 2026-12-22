package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApPayReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApPayReqHistDAO.java
 * @Description : 지급요청 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2020.08.08     이정민         CSR-2020-0030 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apPayReqHistDAO")
public class ApPayReqHistDAO extends EgovAbstractMapper {

	/**
	 * 지급요청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqHistVO
	 * @exception Exception
	 */
	public void insertApPayReqHist(ApPayReqHistVO vo) throws Exception {
		insert("apPayReqHistDAO.insertApPayReqHist", vo);
	}

	/**
	 * 지급요청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqHistVO
	 * @exception Exception
	 */
	public void updateApPayReqHist(ApPayReqHistVO vo) throws Exception {
		update("apPayReqHistDAO.updateApPayReqHist", vo);
	}

	/**
	 * 지급요청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqHistVO
	 * @exception Exception
	 */
	public void deleteApPayReqHist(ApPayReqHistVO vo) throws Exception {
		delete("apPayReqHistDAO.deleteApPayReqHist", vo);
	}

	/**
	 * 지급요청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqHistVO
	 * @return 조회한 지급요청 변경이력
	 * @exception Exception
	 */
	public ApPayReqHistVO selectApPayReqHist(ApPayReqHistVO vo) throws Exception {
		return (ApPayReqHistVO) selectOne("apPayReqHistDAO.selectApPayReqHist", vo);
	}

	/**
	 * 지급요청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectApPayReqHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apPayReqHistDAO.selectApPayReqHistList", searchVO);
	}

	/**
	 * 지급요청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 변경이력 총 갯수
	 * @exception
	 */
	public int selectApPayReqHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apPayReqHistDAO.selectApPayReqHistListTotCnt", searchVO);
	}

}
