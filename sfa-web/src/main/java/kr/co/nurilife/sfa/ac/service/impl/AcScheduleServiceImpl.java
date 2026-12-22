package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleService;
import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ac.service.AcScheduleFlow;
import kr.co.nurilife.sfa.ac.service.AcScheduleValidator;

/**
 * @Class Name : AcScheduleServiceImpl.java
 * @Description : 영업일정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     김성훈         최초생성
 * @ 2019.09.17     오지은         CSR-2019-0289 상품 개정 반영
 * @ 2020.08.13     정수진         CSR-2020-0571 금감원 지적사항 반영
 * @ 2023.11.18     김성훈         CSR-2023-0545 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acScheduleService")
public class AcScheduleServiceImpl extends EgovAbstractServiceImpl implements AcScheduleService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleServiceImpl.class);

	/** AcScheduleMapper */
	@Resource(name = "acScheduleMapper")
	private AcScheduleMapper acScheduleMapper;

	@Resource(name = "acScheduleProcMapper")
	private AcScheduleProcMapper acScheduleProcMapper;

	/**
	 * 영업일정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcScheduleVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcSchedule(AcScheduleVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(AcScheduleFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		AcScheduleValidator.check(vo);
		acScheduleMapper.registAcSchedule(vo);
		return vo.getScheduleNo();
	}

	/**
	 * 영업일정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcScheduleVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcSchedule(AcScheduleVO vo) throws Exception {
		AcScheduleVO saved = lock(vo);
		if (!AcScheduleFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(AcScheduleFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		AcScheduleValidator.check(vo);
		acScheduleMapper.modifyAcSchedule(vo);
	}

	/**
	 * 영업일정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcScheduleVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcSchedule(AcScheduleVO vo) throws Exception {
		AcScheduleVO saved = lock(vo);
		if (!AcScheduleFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + AcScheduleFlow.RULE.stateName(saved.getStatCd()));
		}
		acScheduleMapper.removeAcSchedule(vo);
	}

	/**
	 * 영업일정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcScheduleVO
	 * @return 조회한 영업일정
	 * @exception Exception
	 */
	@Override
	public AcScheduleVO retrieveAcSchedule(AcScheduleVO vo) throws Exception {
		AcScheduleVO resultVO = acScheduleMapper.retrieveAcSchedule(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업일정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcScheduleList(CmmDefaultVO searchVO) throws Exception {
		return acScheduleMapper.retrieveAcScheduleList(searchVO);
	}

	/**
	 * 영업일정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업일정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcScheduleListCnt(CmmDefaultVO searchVO) {
		return acScheduleMapper.retrieveAcScheduleListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private AcScheduleVO lock(AcScheduleVO vo) throws Exception {
		AcScheduleVO saved = acScheduleProcMapper.selectForUpdate(vo.getScheduleNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
