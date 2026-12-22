package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationHistService;
import kr.co.nurilife.cpt.rq.service.RqReservationHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqReservationHistServiceImpl.java
 * @Description : 상담예약 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqReservationHistService")
public class RqReservationHistServiceImpl extends EgovAbstractServiceImpl implements RqReservationHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationHistServiceImpl.class);

	/** RqReservationHistMapper */
	@Resource(name = "rqReservationHistMapper")
	private RqReservationHistMapper rqReservationHistMapper;

	/**
	 * 상담예약 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqReservationHist(RqReservationHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqReservationHistMapper.registRqReservationHist(vo);
		return vo.getReserveNo();
	}

	/**
	 * 상담예약 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqReservationHist(RqReservationHistVO vo) throws Exception {
		rqReservationHistMapper.modifyRqReservationHist(vo);
	}

	/**
	 * 상담예약 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqReservationHist(RqReservationHistVO vo) throws Exception {
		rqReservationHistMapper.removeRqReservationHist(vo);
	}

	/**
	 * 상담예약 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationHistVO
	 * @return 조회한 상담예약 변경이력
	 * @exception Exception
	 */
	@Override
	public RqReservationHistVO retrieveRqReservationHist(RqReservationHistVO vo) throws Exception {
		RqReservationHistVO resultVO = rqReservationHistMapper.retrieveRqReservationHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담예약 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqReservationHistList(CmmDefaultVO searchVO) throws Exception {
		return rqReservationHistMapper.retrieveRqReservationHistList(searchVO);
	}

	/**
	 * 상담예약 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqReservationHistListCnt(CmmDefaultVO searchVO) {
		return rqReservationHistMapper.retrieveRqReservationHistListCnt(searchVO);
	}

}
