package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleErrService;
import kr.co.nurilife.sfa.ac.service.AcScheduleErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcScheduleErrServiceImpl.java
 * @Description : 영업일정 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     이정민         최초생성
 * @ 2017.04.12     박지영         CSR-2017-0386 화면 항목 변경
 * @ 2019.03.09     황보람         CSR-2019-0326 화면 항목 변경
 * @ 2020.08.11     서준호         CSR-2020-0500 성능 개선(인덱스 힌트 추가)
 * @ 2020.09.06     서준호         CSR-2020-0401 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acScheduleErrService")
public class AcScheduleErrServiceImpl extends EgovAbstractServiceImpl implements AcScheduleErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleErrServiceImpl.class);

	/** AcScheduleErrMapper */
	@Resource(name = "acScheduleErrMapper")
	private AcScheduleErrMapper acScheduleErrMapper;

	/**
	 * 영업일정 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcScheduleErr(AcScheduleErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acScheduleErrMapper.registAcScheduleErr(vo);
		return vo.getScheduleNo();
	}

	/**
	 * 영업일정 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcScheduleErr(AcScheduleErrVO vo) throws Exception {
		acScheduleErrMapper.modifyAcScheduleErr(vo);
	}

	/**
	 * 영업일정 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcScheduleErr(AcScheduleErrVO vo) throws Exception {
		acScheduleErrMapper.removeAcScheduleErr(vo);
	}

	/**
	 * 영업일정 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleErrVO
	 * @return 조회한 영업일정 오류
	 * @exception Exception
	 */
	@Override
	public AcScheduleErrVO retrieveAcScheduleErr(AcScheduleErrVO vo) throws Exception {
		AcScheduleErrVO resultVO = acScheduleErrMapper.retrieveAcScheduleErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업일정 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcScheduleErrList(CmmDefaultVO searchVO) throws Exception {
		return acScheduleErrMapper.retrieveAcScheduleErrList(searchVO);
	}

	/**
	 * 영업일정 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcScheduleErrListCnt(CmmDefaultVO searchVO) {
		return acScheduleErrMapper.retrieveAcScheduleErrListCnt(searchVO);
	}

}
