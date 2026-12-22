package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationErrService;
import kr.co.nurilife.cpt.rq.service.RqReservationErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqReservationErrServiceImpl.java
 * @Description : 상담예약 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     임재현         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqReservationErrService")
public class RqReservationErrServiceImpl extends EgovAbstractServiceImpl implements RqReservationErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationErrServiceImpl.class);

	/** RqReservationErrMapper */
	@Resource(name = "rqReservationErrMapper")
	private RqReservationErrMapper rqReservationErrMapper;

	/**
	 * 상담예약 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqReservationErr(RqReservationErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqReservationErrMapper.registRqReservationErr(vo);
		return vo.getReserveNo();
	}

	/**
	 * 상담예약 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqReservationErr(RqReservationErrVO vo) throws Exception {
		rqReservationErrMapper.modifyRqReservationErr(vo);
	}

	/**
	 * 상담예약 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqReservationErr(RqReservationErrVO vo) throws Exception {
		rqReservationErrMapper.removeRqReservationErr(vo);
	}

	/**
	 * 상담예약 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationErrVO
	 * @return 조회한 상담예약 오류
	 * @exception Exception
	 */
	@Override
	public RqReservationErrVO retrieveRqReservationErr(RqReservationErrVO vo) throws Exception {
		RqReservationErrVO resultVO = rqReservationErrMapper.retrieveRqReservationErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담예약 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqReservationErrList(CmmDefaultVO searchVO) throws Exception {
		return rqReservationErrMapper.retrieveRqReservationErrList(searchVO);
	}

	/**
	 * 상담예약 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqReservationErrListCnt(CmmDefaultVO searchVO) {
		return rqReservationErrMapper.retrieveRqReservationErrListCnt(searchVO);
	}

}
