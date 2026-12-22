package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryErrService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpRegulatoryErrServiceImpl.java
 * @Description : 감독보고 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     강민호         최초생성
 * @ 2023.10.09     신미경         CSR-2023-0120 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpRegulatoryErrService")
public class RpRegulatoryErrServiceImpl extends EgovAbstractServiceImpl implements RpRegulatoryErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryErrServiceImpl.class);

	/** RpRegulatoryErrMapper */
	@Resource(name = "rpRegulatoryErrMapper")
	private RpRegulatoryErrMapper rpRegulatoryErrMapper;

	/**
	 * 감독보고 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpRegulatoryErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpRegulatoryErrMapper.registRpRegulatoryErr(vo);
		return vo.getRegReportNo();
	}

	/**
	 * 감독보고 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpRegulatoryErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception {
		rpRegulatoryErrMapper.modifyRpRegulatoryErr(vo);
	}

	/**
	 * 감독보고 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpRegulatoryErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception {
		rpRegulatoryErrMapper.removeRpRegulatoryErr(vo);
	}

	/**
	 * 감독보고 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryErrVO
	 * @return 조회한 감독보고 오류
	 * @exception Exception
	 */
	@Override
	public RpRegulatoryErrVO retrieveRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception {
		RpRegulatoryErrVO resultVO = rpRegulatoryErrMapper.retrieveRpRegulatoryErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 감독보고 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpRegulatoryErrList(CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryErrMapper.retrieveRpRegulatoryErrList(searchVO);
	}

	/**
	 * 감독보고 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감독보고 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpRegulatoryErrListCnt(CmmDefaultVO searchVO) {
		return rpRegulatoryErrMapper.retrieveRpRegulatoryErrListCnt(searchVO);
	}

}
