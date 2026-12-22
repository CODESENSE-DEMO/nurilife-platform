package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsForecastDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsForecastDaySumDAO.java
 * @Description : 콜예측 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     조은비         최초생성
 * @ 2019.07.23     최동욱         CSR-2019-0141 컬럼 추가에 따른 수정
 * @ 2021.08.17     장혜린         CSR-2021-0612 불필요 로그 정리
 * @ 2021.10.16     윤태식         CSR-2021-0796 권한 체크 추가
 * @ 2022.10.15     한승우         CSR-2022-0231 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsForecastDaySumDAO")
public class WsForecastDaySumDAO extends EgovAbstractMapper {

	/**
	 * 콜예측 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastDaySumVO
	 * @exception Exception
	 */
	public void insertWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		insert("wsForecastDaySumDAO.insertWsForecastDaySum", vo);
	}

	/**
	 * 콜예측 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastDaySumVO
	 * @exception Exception
	 */
	public void updateWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		update("wsForecastDaySumDAO.updateWsForecastDaySum", vo);
	}

	/**
	 * 콜예측 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastDaySumVO
	 * @exception Exception
	 */
	public void deleteWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		delete("wsForecastDaySumDAO.deleteWsForecastDaySum", vo);
	}

	/**
	 * 콜예측 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastDaySumVO
	 * @return 조회한 콜예측 일집계
	 * @exception Exception
	 */
	public WsForecastDaySumVO selectWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		return (WsForecastDaySumVO) selectOne("wsForecastDaySumDAO.selectWsForecastDaySum", vo);
	}

	/**
	 * 콜예측 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectWsForecastDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsForecastDaySumDAO.selectWsForecastDaySumList", searchVO);
	}

	/**
	 * 콜예측 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 일집계 총 갯수
	 * @exception
	 */
	public int selectWsForecastDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsForecastDaySumDAO.selectWsForecastDaySumListTotCnt", searchVO);
	}

}
