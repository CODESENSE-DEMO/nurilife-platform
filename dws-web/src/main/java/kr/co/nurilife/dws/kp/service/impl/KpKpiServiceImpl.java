package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiService;
import kr.co.nurilife.dws.kp.service.KpKpiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.kp.service.KpKpiFlow;
import kr.co.nurilife.dws.kp.service.KpKpiValidator;

/**
 * @Class Name : KpKpiServiceImpl.java
 * @Description : 핵심지표 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     김성훈         최초생성
 * @ 2019.03.23     박지영         CSR-2019-0472 화면 항목 변경
 * @ 2020.11.07     서준호         CSR-2020-0867 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpKpiService")
public class KpKpiServiceImpl extends EgovAbstractServiceImpl implements KpKpiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiServiceImpl.class);

	/** KpKpiMapper */
	@Resource(name = "kpKpiMapper")
	private KpKpiMapper kpKpiMapper;

	@Resource(name = "kpKpiProcMapper")
	private KpKpiProcMapper kpKpiProcMapper;

	/**
	 * 핵심지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpKpi(KpKpiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(KpKpiFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		KpKpiValidator.check(vo);
		kpKpiMapper.registKpKpi(vo);
		return vo.getKpiNo();
	}

	/**
	 * 핵심지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpKpi(KpKpiVO vo) throws Exception {
		KpKpiVO saved = lock(vo);
		if (!KpKpiFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(KpKpiFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		KpKpiValidator.check(vo);
		kpKpiMapper.modifyKpKpi(vo);
	}

	/**
	 * 핵심지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpKpi(KpKpiVO vo) throws Exception {
		KpKpiVO saved = lock(vo);
		if (!KpKpiFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + KpKpiFlow.RULE.stateName(saved.getStatCd()));
		}
		kpKpiMapper.removeKpKpi(vo);
	}

	/**
	 * 핵심지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiVO
	 * @return 조회한 핵심지표
	 * @exception Exception
	 */
	@Override
	public KpKpiVO retrieveKpKpi(KpKpiVO vo) throws Exception {
		KpKpiVO resultVO = kpKpiMapper.retrieveKpKpi(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 핵심지표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpKpiList(CmmDefaultVO searchVO) throws Exception {
		return kpKpiMapper.retrieveKpKpiList(searchVO);
	}

	/**
	 * 핵심지표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpKpiListCnt(CmmDefaultVO searchVO) {
		return kpKpiMapper.retrieveKpKpiListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private KpKpiVO lock(KpKpiVO vo) throws Exception {
		KpKpiVO saved = kpKpiProcMapper.selectForUpdate(vo.getKpiNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
