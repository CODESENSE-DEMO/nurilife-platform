package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApPayReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApPayReqAprvDAO.java
 * @Description : 지급요청 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     임재현         최초생성
 * @ 2014.05.09     조은비         CSR-2014-0495 불필요 로그 정리
 * @ 2016.05.07     윤태식         CSR-2016-0008 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apPayReqAprvDAO")
public class ApPayReqAprvDAO extends EgovAbstractMapper {

	/**
	 * 지급요청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqAprvVO
	 * @exception Exception
	 */
	public void insertApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		insert("apPayReqAprvDAO.insertApPayReqAprv", vo);
	}

	/**
	 * 지급요청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqAprvVO
	 * @exception Exception
	 */
	public void updateApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		update("apPayReqAprvDAO.updateApPayReqAprv", vo);
	}

	/**
	 * 지급요청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqAprvVO
	 * @exception Exception
	 */
	public void deleteApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		delete("apPayReqAprvDAO.deleteApPayReqAprv", vo);
	}

	/**
	 * 지급요청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqAprvVO
	 * @return 조회한 지급요청 결재
	 * @exception Exception
	 */
	public ApPayReqAprvVO selectApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		return (ApPayReqAprvVO) selectOne("apPayReqAprvDAO.selectApPayReqAprv", vo);
	}

	/**
	 * 지급요청 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 결재 목록
	 * @exception Exception
	 */
	public List<?> selectApPayReqAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apPayReqAprvDAO.selectApPayReqAprvList", searchVO);
	}

	/**
	 * 지급요청 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 결재 총 갯수
	 * @exception
	 */
	public int selectApPayReqAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apPayReqAprvDAO.selectApPayReqAprvListTotCnt", searchVO);
	}

}
