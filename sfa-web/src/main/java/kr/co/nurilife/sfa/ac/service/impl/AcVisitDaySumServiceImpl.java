package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitDaySumService;
import kr.co.nurilife.sfa.ac.service.AcVisitDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcVisitDaySumServiceImpl.java
 * @Description : 방문활동 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     오지은         최초생성
 * @ 2019.09.20     강민호         CSR-2019-0127 권한 체크 추가
 * @ 2021.01.25     김성훈         CSR-2021-0824 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acVisitDaySumService")
public class AcVisitDaySumServiceImpl extends EgovAbstractServiceImpl implements AcVisitDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitDaySumServiceImpl.class);

	/** AcVisitDaySumMapper */
	@Resource(name = "acVisitDaySumMapper")
	private AcVisitDaySumMapper acVisitDaySumMapper;

	/**
	 * 방문활동 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcVisitDaySum(AcVisitDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acVisitDaySumMapper.registAcVisitDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 방문활동 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcVisitDaySum(AcVisitDaySumVO vo) throws Exception {
		acVisitDaySumMapper.modifyAcVisitDaySum(vo);
	}

	/**
	 * 방문활동 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcVisitDaySum(AcVisitDaySumVO vo) throws Exception {
		acVisitDaySumMapper.removeAcVisitDaySum(vo);
	}

	/**
	 * 방문활동 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitDaySumVO
	 * @return 조회한 방문활동 일집계
	 * @exception Exception
	 */
	@Override
	public AcVisitDaySumVO retrieveAcVisitDaySum(AcVisitDaySumVO vo) throws Exception {
		AcVisitDaySumVO resultVO = acVisitDaySumMapper.retrieveAcVisitDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 방문활동 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcVisitDaySumList(CmmDefaultVO searchVO) throws Exception {
		return acVisitDaySumMapper.retrieveAcVisitDaySumList(searchVO);
	}

	/**
	 * 방문활동 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcVisitDaySumListCnt(CmmDefaultVO searchVO) {
		return acVisitDaySumMapper.retrieveAcVisitDaySumListCnt(searchVO);
	}

}
