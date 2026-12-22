package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionDaySumService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpSubscriptionDaySumServiceImpl.java
 * @Description : 보고서구독 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     이정민         최초생성
 * @ 2020.06.09     정수진         CSR-2020-0829 권한 체크 추가
 * @ 2024.04.05     최동욱         CSR-2024-0386 컬럼 추가에 따른 수정
 * @ 2024.09.03     조은비         CSR-2024-0255 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpSubscriptionDaySumService")
public class RpSubscriptionDaySumServiceImpl extends EgovAbstractServiceImpl implements RpSubscriptionDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionDaySumServiceImpl.class);

	/** RpSubscriptionDaySumMapper */
	@Resource(name = "rpSubscriptionDaySumMapper")
	private RpSubscriptionDaySumMapper rpSubscriptionDaySumMapper;

	/**
	 * 보고서구독 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpSubscriptionDaySumMapper.registRpSubscriptionDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 보고서구독 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception {
		rpSubscriptionDaySumMapper.modifyRpSubscriptionDaySum(vo);
	}

	/**
	 * 보고서구독 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception {
		rpSubscriptionDaySumMapper.removeRpSubscriptionDaySum(vo);
	}

	/**
	 * 보고서구독 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return 조회한 보고서구독 일집계
	 * @exception Exception
	 */
	@Override
	public RpSubscriptionDaySumVO retrieveRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception {
		RpSubscriptionDaySumVO resultVO = rpSubscriptionDaySumMapper.retrieveRpSubscriptionDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보고서구독 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpSubscriptionDaySumList(CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionDaySumMapper.retrieveRpSubscriptionDaySumList(searchVO);
	}

	/**
	 * 보고서구독 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpSubscriptionDaySumListCnt(CmmDefaultVO searchVO) {
		return rpSubscriptionDaySumMapper.retrieveRpSubscriptionDaySumListCnt(searchVO);
	}

}
