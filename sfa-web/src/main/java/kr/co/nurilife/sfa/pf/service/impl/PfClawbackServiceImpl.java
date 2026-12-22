package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackService;
import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.pf.service.PfClawbackFlow;
import kr.co.nurilife.sfa.pf.service.PfClawbackValidator;

/**
 * @Class Name : PfClawbackServiceImpl.java
 * @Description : 환수 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     최동욱         최초생성
 * @ 2017.06.07     최동욱         CSR-2017-0716 불필요 로그 정리
 * @ 2018.08.09     조은비         CSR-2018-0053 개인정보 마스킹 적용
 * @ 2020.10.08     강민호         CSR-2020-0789 신규 상품 대응
 * @ 2023.07.13     임재현         CSR-2023-0020 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfClawbackService")
public class PfClawbackServiceImpl extends EgovAbstractServiceImpl implements PfClawbackService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackServiceImpl.class);

	/** PfClawbackMapper */
	@Resource(name = "pfClawbackMapper")
	private PfClawbackMapper pfClawbackMapper;

	@Resource(name = "pfClawbackProcMapper")
	private PfClawbackProcMapper pfClawbackProcMapper;

	/**
	 * 환수을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfClawback(PfClawbackVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PfClawbackFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PfClawbackValidator.check(vo);
		pfClawbackMapper.registPfClawback(vo);
		return vo.getClawbackNo();
	}

	/**
	 * 환수을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfClawback(PfClawbackVO vo) throws Exception {
		PfClawbackVO saved = lock(vo);
		if (!PfClawbackFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PfClawbackFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PfClawbackValidator.check(vo);
		pfClawbackMapper.modifyPfClawback(vo);
	}

	/**
	 * 환수을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfClawback(PfClawbackVO vo) throws Exception {
		PfClawbackVO saved = lock(vo);
		if (!PfClawbackFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PfClawbackFlow.RULE.stateName(saved.getStatCd()));
		}
		pfClawbackMapper.removePfClawback(vo);
	}

	/**
	 * 환수을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackVO
	 * @return 조회한 환수
	 * @exception Exception
	 */
	@Override
	public PfClawbackVO retrievePfClawback(PfClawbackVO vo) throws Exception {
		PfClawbackVO resultVO = pfClawbackMapper.retrievePfClawback(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환수 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfClawbackList(CmmDefaultVO searchVO) throws Exception {
		return pfClawbackMapper.retrievePfClawbackList(searchVO);
	}

	/**
	 * 환수 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfClawbackListCnt(CmmDefaultVO searchVO) {
		return pfClawbackMapper.retrievePfClawbackListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PfClawbackVO lock(PfClawbackVO vo) throws Exception {
		PfClawbackVO saved = pfClawbackProcMapper.selectForUpdate(vo.getClawbackNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
