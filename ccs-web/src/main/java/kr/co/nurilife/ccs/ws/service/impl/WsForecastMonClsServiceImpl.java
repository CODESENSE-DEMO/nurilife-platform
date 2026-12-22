package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsForecastMonClsService;
import kr.co.nurilife.ccs.ws.service.WsForecastMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsForecastMonClsServiceImpl.java
 * @Description : 콜예측 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     최동욱         최초생성
 * @ 2014.11.20     강민호         CSR-2014-0070 컬럼 추가에 따른 수정
 * @ 2018.10.07     임재현         CSR-2018-0001 예외처리 보완
 * @ 2021.11.04     박지영         CSR-2021-0345 조회조건 추가
 * @ 2023.09.27     임재현         CSR-2023-0366 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsForecastMonClsService")
public class WsForecastMonClsServiceImpl extends EgovAbstractServiceImpl implements WsForecastMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastMonClsServiceImpl.class);

	/** WsForecastMonClsDAO */
	@Resource(name = "wsForecastMonClsDAO")
	private WsForecastMonClsDAO wsForecastMonClsDAO;

	/**
	 * 콜예측 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsForecastMonClsDAO.insertWsForecastMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 콜예측 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		wsForecastMonClsDAO.updateWsForecastMonCls(vo);
	}

	/**
	 * 콜예측 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		wsForecastMonClsDAO.deleteWsForecastMonCls(vo);
	}

	/**
	 * 콜예측 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastMonClsVO
	 * @return 조회한 콜예측 월마감
	 * @exception Exception
	 */
	@Override
	public WsForecastMonClsVO selectWsForecastMonCls(WsForecastMonClsVO vo) throws Exception {
		WsForecastMonClsVO resultVO = wsForecastMonClsDAO.selectWsForecastMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜예측 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsForecastMonClsList(CmmDefaultVO searchVO) throws Exception {
		return wsForecastMonClsDAO.selectWsForecastMonClsList(searchVO);
	}

	/**
	 * 콜예측 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsForecastMonClsListTotCnt(CmmDefaultVO searchVO) {
		return wsForecastMonClsDAO.selectWsForecastMonClsListTotCnt(searchVO);
	}

}
