package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationNotiService;
import kr.co.nurilife.cpt.rq.service.RqReservationNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqReservationNotiServiceImpl.java
 * @Description : 상담예약 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     최동욱         최초생성
 * @ 2022.10.06     임재현         CSR-2022-0447 컬럼 추가에 따른 수정
 * @ 2024.04.03     이정민         CSR-2024-0181 조회조건 추가
 * @ 2024.12.03     장혜린         CSR-2024-0844 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqReservationNotiService")
public class RqReservationNotiServiceImpl extends EgovAbstractServiceImpl implements RqReservationNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationNotiServiceImpl.class);

	/** RqReservationNotiMapper */
	@Resource(name = "rqReservationNotiMapper")
	private RqReservationNotiMapper rqReservationNotiMapper;

	/**
	 * 상담예약 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqReservationNoti(RqReservationNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqReservationNotiMapper.registRqReservationNoti(vo);
		return vo.getReserveNo();
	}

	/**
	 * 상담예약 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqReservationNoti(RqReservationNotiVO vo) throws Exception {
		rqReservationNotiMapper.modifyRqReservationNoti(vo);
	}

	/**
	 * 상담예약 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqReservationNoti(RqReservationNotiVO vo) throws Exception {
		rqReservationNotiMapper.removeRqReservationNoti(vo);
	}

	/**
	 * 상담예약 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationNotiVO
	 * @return 조회한 상담예약 통지
	 * @exception Exception
	 */
	@Override
	public RqReservationNotiVO retrieveRqReservationNoti(RqReservationNotiVO vo) throws Exception {
		RqReservationNotiVO resultVO = rqReservationNotiMapper.retrieveRqReservationNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담예약 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqReservationNotiList(CmmDefaultVO searchVO) throws Exception {
		return rqReservationNotiMapper.retrieveRqReservationNotiList(searchVO);
	}

	/**
	 * 상담예약 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqReservationNotiListCnt(CmmDefaultVO searchVO) {
		return rqReservationNotiMapper.retrieveRqReservationNotiListCnt(searchVO);
	}

}
