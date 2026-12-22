package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportHistService;
import kr.co.nurilife.dws.rp.service.RpReportHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpReportHistServiceImpl.java
 * @Description : 정형보고서 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     오지은         최초생성
 * @ 2019.11.08     신미경         CSR-2019-0597 상품 개정 반영
 * @ 2020.07.16     신미경         CSR-2020-0705 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpReportHistService")
public class RpReportHistServiceImpl extends EgovAbstractServiceImpl implements RpReportHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportHistServiceImpl.class);

	/** RpReportHistMapper */
	@Resource(name = "rpReportHistMapper")
	private RpReportHistMapper rpReportHistMapper;

	/**
	 * 정형보고서 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpReportHist(RpReportHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpReportHistMapper.registRpReportHist(vo);
		return vo.getReportNo();
	}

	/**
	 * 정형보고서 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpReportHist(RpReportHistVO vo) throws Exception {
		rpReportHistMapper.modifyRpReportHist(vo);
	}

	/**
	 * 정형보고서 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpReportHist(RpReportHistVO vo) throws Exception {
		rpReportHistMapper.removeRpReportHist(vo);
	}

	/**
	 * 정형보고서 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportHistVO
	 * @return 조회한 정형보고서 변경이력
	 * @exception Exception
	 */
	@Override
	public RpReportHistVO retrieveRpReportHist(RpReportHistVO vo) throws Exception {
		RpReportHistVO resultVO = rpReportHistMapper.retrieveRpReportHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 정형보고서 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpReportHistList(CmmDefaultVO searchVO) throws Exception {
		return rpReportHistMapper.retrieveRpReportHistList(searchVO);
	}

	/**
	 * 정형보고서 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpReportHistListCnt(CmmDefaultVO searchVO) {
		return rpReportHistMapper.retrieveRpReportHistListCnt(searchVO);
	}

}
