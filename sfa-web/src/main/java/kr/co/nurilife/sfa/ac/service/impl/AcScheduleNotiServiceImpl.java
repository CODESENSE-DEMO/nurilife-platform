package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleNotiService;
import kr.co.nurilife.sfa.ac.service.AcScheduleNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcScheduleNotiServiceImpl.java
 * @Description : 영업일정 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     박지영         최초생성
 * @ 2022.02.12     한승우         CSR-2022-0613 컬럼 추가에 따른 수정
 * @ 2022.08.02     정수진         CSR-2022-0289 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acScheduleNotiService")
public class AcScheduleNotiServiceImpl extends EgovAbstractServiceImpl implements AcScheduleNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleNotiServiceImpl.class);

	/** AcScheduleNotiMapper */
	@Resource(name = "acScheduleNotiMapper")
	private AcScheduleNotiMapper acScheduleNotiMapper;

	/**
	 * 영업일정 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcScheduleNoti(AcScheduleNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acScheduleNotiMapper.registAcScheduleNoti(vo);
		return vo.getScheduleNo();
	}

	/**
	 * 영업일정 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcScheduleNoti(AcScheduleNotiVO vo) throws Exception {
		acScheduleNotiMapper.modifyAcScheduleNoti(vo);
	}

	/**
	 * 영업일정 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcScheduleNoti(AcScheduleNotiVO vo) throws Exception {
		acScheduleNotiMapper.removeAcScheduleNoti(vo);
	}

	/**
	 * 영업일정 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleNotiVO
	 * @return 조회한 영업일정 통지
	 * @exception Exception
	 */
	@Override
	public AcScheduleNotiVO retrieveAcScheduleNoti(AcScheduleNotiVO vo) throws Exception {
		AcScheduleNotiVO resultVO = acScheduleNotiMapper.retrieveAcScheduleNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업일정 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcScheduleNotiList(CmmDefaultVO searchVO) throws Exception {
		return acScheduleNotiMapper.retrieveAcScheduleNotiList(searchVO);
	}

	/**
	 * 영업일정 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcScheduleNotiListCnt(CmmDefaultVO searchVO) {
		return acScheduleNotiMapper.retrieveAcScheduleNotiListCnt(searchVO);
	}

}
