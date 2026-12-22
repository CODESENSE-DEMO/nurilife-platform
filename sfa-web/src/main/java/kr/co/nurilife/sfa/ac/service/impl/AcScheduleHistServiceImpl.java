package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleHistService;
import kr.co.nurilife.sfa.ac.service.AcScheduleHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcScheduleHistServiceImpl.java
 * @Description : 영업일정 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     오지은         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acScheduleHistService")
public class AcScheduleHistServiceImpl extends EgovAbstractServiceImpl implements AcScheduleHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleHistServiceImpl.class);

	/** AcScheduleHistMapper */
	@Resource(name = "acScheduleHistMapper")
	private AcScheduleHistMapper acScheduleHistMapper;

	/**
	 * 영업일정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcScheduleHist(AcScheduleHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acScheduleHistMapper.registAcScheduleHist(vo);
		return vo.getScheduleNo();
	}

	/**
	 * 영업일정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcScheduleHist(AcScheduleHistVO vo) throws Exception {
		acScheduleHistMapper.modifyAcScheduleHist(vo);
	}

	/**
	 * 영업일정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcScheduleHist(AcScheduleHistVO vo) throws Exception {
		acScheduleHistMapper.removeAcScheduleHist(vo);
	}

	/**
	 * 영업일정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleHistVO
	 * @return 조회한 영업일정 변경이력
	 * @exception Exception
	 */
	@Override
	public AcScheduleHistVO retrieveAcScheduleHist(AcScheduleHistVO vo) throws Exception {
		AcScheduleHistVO resultVO = acScheduleHistMapper.retrieveAcScheduleHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업일정 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcScheduleHistList(CmmDefaultVO searchVO) throws Exception {
		return acScheduleHistMapper.retrieveAcScheduleHistList(searchVO);
	}

	/**
	 * 영업일정 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcScheduleHistListCnt(CmmDefaultVO searchVO) {
		return acScheduleHistMapper.retrieveAcScheduleHistListCnt(searchVO);
	}

}
