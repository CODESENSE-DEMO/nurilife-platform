package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsForecastVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsForecastDAO.java
 * @Description : 콜예측에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     윤태식         최초생성
 * @ 2016.04.19     조은비         CSR-2016-0354 개인정보 마스킹 적용
 * @ 2016.07.23     윤태식         CSR-2016-0717 차세대 전환 대응
 * @ 2018.05.08     임재현         CSR-2018-0174 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsForecastDAO")
public class WsForecastDAO extends EgovAbstractMapper {

	/**
	 * 콜예측을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastVO
	 * @exception Exception
	 */
	public void insertWsForecast(WsForecastVO vo) throws Exception {
		insert("wsForecastDAO.insertWsForecast", vo);
	}

	/**
	 * 콜예측을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastVO
	 * @exception Exception
	 */
	public void updateWsForecast(WsForecastVO vo) throws Exception {
		update("wsForecastDAO.updateWsForecast", vo);
	}

	/**
	 * 콜예측을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastVO
	 * @exception Exception
	 */
	public void deleteWsForecast(WsForecastVO vo) throws Exception {
		delete("wsForecastDAO.deleteWsForecast", vo);
	}

	/**
	 * 콜예측을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastVO
	 * @return 조회한 콜예측
	 * @exception Exception
	 */
	public WsForecastVO selectWsForecast(WsForecastVO vo) throws Exception {
		return (WsForecastVO) selectOne("wsForecastDAO.selectWsForecast", vo);
	}

	/**
	 * 콜예측 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 목록
	 * @exception Exception
	 */
	public List<?> selectWsForecastList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsForecastDAO.selectWsForecastList", searchVO);
	}

	/**
	 * 콜예측 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 총 갯수
	 * @exception
	 */
	public int selectWsForecastListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsForecastDAO.selectWsForecastListTotCnt", searchVO);
	}

}
