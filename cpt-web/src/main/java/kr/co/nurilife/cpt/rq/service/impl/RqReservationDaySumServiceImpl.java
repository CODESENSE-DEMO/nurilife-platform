package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationDaySumService;
import kr.co.nurilife.cpt.rq.service.RqReservationDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqReservationDaySumServiceImpl.java
 * @Description : 상담예약 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     신미경         최초생성
 * @ 2020.11.06     정수진         CSR-2020-0471 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqReservationDaySumService")
public class RqReservationDaySumServiceImpl extends EgovAbstractServiceImpl implements RqReservationDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationDaySumServiceImpl.class);

	/** RqReservationDaySumMapper */
	@Resource(name = "rqReservationDaySumMapper")
	private RqReservationDaySumMapper rqReservationDaySumMapper;

	/**
	 * 상담예약 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqReservationDaySum(RqReservationDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqReservationDaySumMapper.registRqReservationDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 상담예약 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqReservationDaySum(RqReservationDaySumVO vo) throws Exception {
		rqReservationDaySumMapper.modifyRqReservationDaySum(vo);
	}

	/**
	 * 상담예약 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqReservationDaySum(RqReservationDaySumVO vo) throws Exception {
		rqReservationDaySumMapper.removeRqReservationDaySum(vo);
	}

	/**
	 * 상담예약 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationDaySumVO
	 * @return 조회한 상담예약 일집계
	 * @exception Exception
	 */
	@Override
	public RqReservationDaySumVO retrieveRqReservationDaySum(RqReservationDaySumVO vo) throws Exception {
		RqReservationDaySumVO resultVO = rqReservationDaySumMapper.retrieveRqReservationDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담예약 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqReservationDaySumList(CmmDefaultVO searchVO) throws Exception {
		return rqReservationDaySumMapper.retrieveRqReservationDaySumList(searchVO);
	}

	/**
	 * 상담예약 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqReservationDaySumListCnt(CmmDefaultVO searchVO) {
		return rqReservationDaySumMapper.retrieveRqReservationDaySumListCnt(searchVO);
	}

}
