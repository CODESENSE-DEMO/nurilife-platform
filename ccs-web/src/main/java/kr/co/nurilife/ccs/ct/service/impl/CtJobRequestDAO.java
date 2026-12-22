package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtJobRequestDAO.java
 * @Description : 업무의뢰에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     윤태식         최초생성
 * @ 2019.09.18     김성훈         CSR-2019-0706 조회조건 추가
 * @ 2022.10.10     윤태식         CSR-2022-0808 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctJobRequestDAO")
public class CtJobRequestDAO extends EgovAbstractMapper {

	/**
	 * 업무의뢰을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestVO
	 * @exception Exception
	 */
	public void insertCtJobRequest(CtJobRequestVO vo) throws Exception {
		insert("ctJobRequestDAO.insertCtJobRequest", vo);
	}

	/**
	 * 업무의뢰을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestVO
	 * @exception Exception
	 */
	public void updateCtJobRequest(CtJobRequestVO vo) throws Exception {
		update("ctJobRequestDAO.updateCtJobRequest", vo);
	}

	/**
	 * 업무의뢰을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestVO
	 * @exception Exception
	 */
	public void deleteCtJobRequest(CtJobRequestVO vo) throws Exception {
		delete("ctJobRequestDAO.deleteCtJobRequest", vo);
	}

	/**
	 * 업무의뢰을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestVO
	 * @return 조회한 업무의뢰
	 * @exception Exception
	 */
	public CtJobRequestVO selectCtJobRequest(CtJobRequestVO vo) throws Exception {
		return (CtJobRequestVO) selectOne("ctJobRequestDAO.selectCtJobRequest", vo);
	}

	/**
	 * 업무의뢰 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 목록
	 * @exception Exception
	 */
	public List<?> selectCtJobRequestList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctJobRequestDAO.selectCtJobRequestList", searchVO);
	}

	/**
	 * 업무의뢰 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 총 갯수
	 * @exception
	 */
	public int selectCtJobRequestListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctJobRequestDAO.selectCtJobRequestListTotCnt", searchVO);
	}

}
