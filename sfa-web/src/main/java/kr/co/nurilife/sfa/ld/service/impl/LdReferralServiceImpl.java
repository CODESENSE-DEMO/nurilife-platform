package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralService;
import kr.co.nurilife.sfa.ld.service.LdReferralVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ld.service.LdReferralFlow;
import kr.co.nurilife.sfa.ld.service.LdReferralValidator;

/**
 * @Class Name : LdReferralServiceImpl.java
 * @Description : 소개 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     서준호         최초생성
 * @ 2023.07.19     정수진         CSR-2023-0409 상품 개정 반영
 * @ 2024.06.23     박지영         CSR-2024-0699 권한 체크 추가
 * @ 2024.12.13     임재현         CSR-2024-0503 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldReferralService")
public class LdReferralServiceImpl extends EgovAbstractServiceImpl implements LdReferralService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralServiceImpl.class);

	/** LdReferralMapper */
	@Resource(name = "ldReferralMapper")
	private LdReferralMapper ldReferralMapper;

	@Resource(name = "ldReferralProcMapper")
	private LdReferralProcMapper ldReferralProcMapper;

	/**
	 * 소개을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdReferral(LdReferralVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(LdReferralFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		LdReferralValidator.check(vo);
		ldReferralMapper.registLdReferral(vo);
		return vo.getReferNo();
	}

	/**
	 * 소개을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdReferral(LdReferralVO vo) throws Exception {
		LdReferralVO saved = lock(vo);
		if (!LdReferralFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(LdReferralFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		LdReferralValidator.check(vo);
		ldReferralMapper.modifyLdReferral(vo);
	}

	/**
	 * 소개을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdReferral(LdReferralVO vo) throws Exception {
		LdReferralVO saved = lock(vo);
		if (!LdReferralFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + LdReferralFlow.RULE.stateName(saved.getStatCd()));
		}
		ldReferralMapper.removeLdReferral(vo);
	}

	/**
	 * 소개을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralVO
	 * @return 조회한 소개
	 * @exception Exception
	 */
	@Override
	public LdReferralVO retrieveLdReferral(LdReferralVO vo) throws Exception {
		LdReferralVO resultVO = ldReferralMapper.retrieveLdReferral(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 소개 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdReferralList(CmmDefaultVO searchVO) throws Exception {
		return ldReferralMapper.retrieveLdReferralList(searchVO);
	}

	/**
	 * 소개 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdReferralListCnt(CmmDefaultVO searchVO) {
		return ldReferralMapper.retrieveLdReferralListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private LdReferralVO lock(LdReferralVO vo) throws Exception {
		LdReferralVO saved = ldReferralProcMapper.selectForUpdate(vo.getReferNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
