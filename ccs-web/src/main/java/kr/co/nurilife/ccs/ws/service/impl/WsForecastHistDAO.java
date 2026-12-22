package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsForecastHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsForecastHistDAO.java
 * @Description : 콜예측 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     임재현         최초생성
 * @ 2016.01.13     임재현         CSR-2016-0399 차세대 전환 대응
 * @ 2018.05.09     이정민         CSR-2018-0609 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsForecastHistDAO")
public class WsForecastHistDAO extends EgovAbstractMapper {

	/**
	 * 콜예측 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastHistVO
	 * @exception Exception
	 */
	public void insertWsForecastHist(WsForecastHistVO vo) throws Exception {
		insert("wsForecastHistDAO.insertWsForecastHist", vo);
	}

	/**
	 * 콜예측 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastHistVO
	 * @exception Exception
	 */
	public void updateWsForecastHist(WsForecastHistVO vo) throws Exception {
		update("wsForecastHistDAO.updateWsForecastHist", vo);
	}

	/**
	 * 콜예측 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastHistVO
	 * @exception Exception
	 */
	public void deleteWsForecastHist(WsForecastHistVO vo) throws Exception {
		delete("wsForecastHistDAO.deleteWsForecastHist", vo);
	}

	/**
	 * 콜예측 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastHistVO
	 * @return 조회한 콜예측 변경이력
	 * @exception Exception
	 */
	public WsForecastHistVO selectWsForecastHist(WsForecastHistVO vo) throws Exception {
		return (WsForecastHistVO) selectOne("wsForecastHistDAO.selectWsForecastHist", vo);
	}

	/**
	 * 콜예측 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectWsForecastHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsForecastHistDAO.selectWsForecastHistList", searchVO);
	}

	/**
	 * 콜예측 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 변경이력 총 갯수
	 * @exception
	 */
	public int selectWsForecastHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsForecastHistDAO.selectWsForecastHistListTotCnt", searchVO);
	}

}
