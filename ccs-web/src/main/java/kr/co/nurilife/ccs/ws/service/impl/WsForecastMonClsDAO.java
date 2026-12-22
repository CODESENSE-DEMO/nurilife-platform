package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsForecastMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsForecastMonClsDAO.java
 * @Description : 콜예측 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     황보람         최초생성
 * @ 2023.03.12     조은비         CSR-2023-0328 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsForecastMonClsDAO")
public class WsForecastMonClsDAO extends EgovAbstractMapper {

	/**
	 * 콜예측 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastMonClsVO
	 * @exception Exception
	 */
	public void insertWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		insert("wsForecastMonClsDAO.insertWsForecastMonCls", vo);
	}

	/**
	 * 콜예측 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastMonClsVO
	 * @exception Exception
	 */
	public void updateWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		update("wsForecastMonClsDAO.updateWsForecastMonCls", vo);
	}

	/**
	 * 콜예측 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastMonClsVO
	 * @exception Exception
	 */
	public void deleteWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		delete("wsForecastMonClsDAO.deleteWsForecastMonCls", vo);
	}

	/**
	 * 콜예측 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastMonClsVO
	 * @return 조회한 콜예측 월마감
	 * @exception Exception
	 */
	public WsForecastMonClsVO selectWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		return (WsForecastMonClsVO) selectOne("wsForecastMonClsDAO.selectWsForecastMonCls", vo);
	}

	/**
	 * 콜예측 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectWsForecastMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsForecastMonClsDAO.selectWsForecastMonClsList", searchVO);
	}

	/**
	 * 콜예측 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 월마감 총 갯수
	 * @exception
	 */
	public int selectWsForecastMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsForecastMonClsDAO.selectWsForecastMonClsListTotCnt", searchVO);
	}

}
