package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsForecastCrctService;
import kr.co.nurilife.ccs.ws.service.WsForecastCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsForecastCrctServiceImpl.java
 * @Description : 콜예측 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     최동욱         최초생성
 * @ 2017.05.18     장혜린         CSR-2017-0276 불필요 로그 정리
 * @ 2020.03.09     임재현         CSR-2020-0686 페이징 오류 수정
 * @ 2021.04.20     임재현         CSR-2021-0741 정렬순서 변경
 * @ 2024.01.24     최동욱         CSR-2024-0127 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsForecastCrctService")
public class WsForecastCrctServiceImpl extends EgovAbstractServiceImpl implements WsForecastCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastCrctServiceImpl.class);

	/** WsForecastCrctDAO */
	@Resource(name = "wsForecastCrctDAO")
	private WsForecastCrctDAO wsForecastCrctDAO;

	/**
	 * 콜예측 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsForecastCrctDAO.insertWsForecastCrct(vo);
		return vo.getForecastNo();
	}

	/**
	 * 콜예측 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		wsForecastCrctDAO.updateWsForecastCrct(vo);
	}

	/**
	 * 콜예측 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		wsForecastCrctDAO.deleteWsForecastCrct(vo);
	}

	/**
	 * 콜예측 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastCrctVO
	 * @return 조회한 콜예측 정정
	 * @exception Exception
	 */
	@Override
	public WsForecastCrctVO selectWsForecastCrct(WsForecastCrctVO vo) throws Exception {
		WsForecastCrctVO resultVO = wsForecastCrctDAO.selectWsForecastCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜예측 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsForecastCrctList(CmmDefaultVO searchVO) throws Exception {
		return wsForecastCrctDAO.selectWsForecastCrctList(searchVO);
	}

	/**
	 * 콜예측 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsForecastCrctListTotCnt(CmmDefaultVO searchVO) {
		return wsForecastCrctDAO.selectWsForecastCrctListTotCnt(searchVO);
	}

}
