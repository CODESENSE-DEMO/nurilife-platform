package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsForecastCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsForecastCrctDAO.java
 * @Description : 콜예측 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     임재현         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsForecastCrctDAO")
public class WsForecastCrctDAO extends EgovAbstractMapper {

	/**
	 * 콜예측 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastCrctVO
	 * @exception Exception
	 */
	public void insertWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		insert("wsForecastCrctDAO.insertWsForecastCrct", vo);
	}

	/**
	 * 콜예측 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastCrctVO
	 * @exception Exception
	 */
	public void updateWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		update("wsForecastCrctDAO.updateWsForecastCrct", vo);
	}

	/**
	 * 콜예측 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastCrctVO
	 * @exception Exception
	 */
	public void deleteWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		delete("wsForecastCrctDAO.deleteWsForecastCrct", vo);
	}

	/**
	 * 콜예측 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastCrctVO
	 * @return 조회한 콜예측 정정
	 * @exception Exception
	 */
	public WsForecastCrctVO selectWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		return (WsForecastCrctVO) selectOne("wsForecastCrctDAO.selectWsForecastCrct", vo);
	}

	/**
	 * 콜예측 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 정정 목록
	 * @exception Exception
	 */
	public List<?> selectWsForecastCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsForecastCrctDAO.selectWsForecastCrctList", searchVO);
	}

	/**
	 * 콜예측 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 정정 총 갯수
	 * @exception
	 */
	public int selectWsForecastCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsForecastCrctDAO.selectWsForecastCrctListTotCnt", searchVO);
	}

}
