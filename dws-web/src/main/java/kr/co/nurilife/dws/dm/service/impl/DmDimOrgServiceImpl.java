package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimOrgService;
import kr.co.nurilife.dws.dm.service.DmDimOrgVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.dm.service.DmDimOrgFlow;
import kr.co.nurilife.dws.dm.service.DmDimOrgValidator;

/**
 * @Class Name : DmDimOrgServiceImpl.java
 * @Description : 조직차원 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     서준호         최초생성
 * @ 2021.12.01     오지은         CSR-2021-0212 조회조건 추가
 * @ 2024.12.23     박지영         CSR-2024-0473 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimOrgService")
public class DmDimOrgServiceImpl extends EgovAbstractServiceImpl implements DmDimOrgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgServiceImpl.class);

	/** DmDimOrgMapper */
	@Resource(name = "dmDimOrgMapper")
	private DmDimOrgMapper dmDimOrgMapper;

	@Resource(name = "dmDimOrgProcMapper")
	private DmDimOrgProcMapper dmDimOrgProcMapper;

	/**
	 * 조직차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimOrg(DmDimOrgVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(DmDimOrgFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		DmDimOrgValidator.check(vo);
		dmDimOrgMapper.registDmDimOrg(vo);
		return vo.getOrgKey();
	}

	/**
	 * 조직차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimOrg(DmDimOrgVO vo) throws Exception {
		DmDimOrgVO saved = lock(vo);
		if (!DmDimOrgFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(DmDimOrgFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		DmDimOrgValidator.check(vo);
		dmDimOrgMapper.modifyDmDimOrg(vo);
	}

	/**
	 * 조직차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimOrg(DmDimOrgVO vo) throws Exception {
		DmDimOrgVO saved = lock(vo);
		if (!DmDimOrgFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + DmDimOrgFlow.RULE.stateName(saved.getStatCd()));
		}
		dmDimOrgMapper.removeDmDimOrg(vo);
	}

	/**
	 * 조직차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgVO
	 * @return 조회한 조직차원
	 * @exception Exception
	 */
	@Override
	public DmDimOrgVO retrieveDmDimOrg(DmDimOrgVO vo) throws Exception {
		DmDimOrgVO resultVO = dmDimOrgMapper.retrieveDmDimOrg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 조직차원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimOrgList(CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgMapper.retrieveDmDimOrgList(searchVO);
	}

	/**
	 * 조직차원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimOrgListCnt(CmmDefaultVO searchVO) {
		return dmDimOrgMapper.retrieveDmDimOrgListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private DmDimOrgVO lock(DmDimOrgVO vo) throws Exception {
		DmDimOrgVO saved = dmDimOrgProcMapper.selectForUpdate(vo.getOrgKey());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
