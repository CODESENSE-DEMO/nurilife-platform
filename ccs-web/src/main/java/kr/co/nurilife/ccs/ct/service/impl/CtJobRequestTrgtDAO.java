package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtJobRequestTrgtDAO.java
 * @Description : 업무의뢰 처리대상에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     최동욱         최초생성
 * @ 2014.04.12     황보람         CSR-2014-0535 상품 개정 반영
 * @ 2014.08.24     오지은         CSR-2014-0124 컬럼 추가에 따른 수정
 * @ 2016.01.06     권혁진         CSR-2016-0182 신규 상품 대응
 * @ 2020.11.22     이정민         CSR-2020-0463 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctJobRequestTrgtDAO")
public class CtJobRequestTrgtDAO extends EgovAbstractMapper {

	/**
	 * 업무의뢰 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestTrgtVO
	 * @exception Exception
	 */
	public void insertCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		insert("ctJobRequestTrgtDAO.insertCtJobRequestTrgt", vo);
	}

	/**
	 * 업무의뢰 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestTrgtVO
	 * @exception Exception
	 */
	public void updateCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		update("ctJobRequestTrgtDAO.updateCtJobRequestTrgt", vo);
	}

	/**
	 * 업무의뢰 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestTrgtVO
	 * @exception Exception
	 */
	public void deleteCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		delete("ctJobRequestTrgtDAO.deleteCtJobRequestTrgt", vo);
	}

	/**
	 * 업무의뢰 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestTrgtVO
	 * @return 조회한 업무의뢰 처리대상
	 * @exception Exception
	 */
	public CtJobRequestTrgtVO selectCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		return (CtJobRequestTrgtVO) selectOne("ctJobRequestTrgtDAO.selectCtJobRequestTrgt", vo);
	}

	/**
	 * 업무의뢰 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectCtJobRequestTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctJobRequestTrgtDAO.selectCtJobRequestTrgtList", searchVO);
	}

	/**
	 * 업무의뢰 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 처리대상 총 갯수
	 * @exception
	 */
	public int selectCtJobRequestTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctJobRequestTrgtDAO.selectCtJobRequestTrgtListTotCnt", searchVO);
	}

}
