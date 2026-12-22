package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtJobRequestHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtJobRequestHistDAO.java
 * @Description : 업무의뢰 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     신미경         최초생성
 * @ 2014.09.02     한승우         CSR-2014-0468 상품 개정 반영
 * @ 2020.01.08     오지은         CSR-2020-0542 상품 개정 반영
 * @ 2024.11.06     임재현         CSR-2024-0002 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctJobRequestHistDAO")
public class CtJobRequestHistDAO extends EgovAbstractMapper {

	/**
	 * 업무의뢰 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestHistVO
	 * @exception Exception
	 */
	public void insertCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		insert("ctJobRequestHistDAO.insertCtJobRequestHist", vo);
	}

	/**
	 * 업무의뢰 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestHistVO
	 * @exception Exception
	 */
	public void updateCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		update("ctJobRequestHistDAO.updateCtJobRequestHist", vo);
	}

	/**
	 * 업무의뢰 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestHistVO
	 * @exception Exception
	 */
	public void deleteCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		delete("ctJobRequestHistDAO.deleteCtJobRequestHist", vo);
	}

	/**
	 * 업무의뢰 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestHistVO
	 * @return 조회한 업무의뢰 변경이력
	 * @exception Exception
	 */
	public CtJobRequestHistVO selectCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		return (CtJobRequestHistVO) selectOne("ctJobRequestHistDAO.selectCtJobRequestHist", vo);
	}

	/**
	 * 업무의뢰 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCtJobRequestHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctJobRequestHistDAO.selectCtJobRequestHistList", searchVO);
	}

	/**
	 * 업무의뢰 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 변경이력 총 갯수
	 * @exception
	 */
	public int selectCtJobRequestHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctJobRequestHistDAO.selectCtJobRequestHistListTotCnt", searchVO);
	}

}
