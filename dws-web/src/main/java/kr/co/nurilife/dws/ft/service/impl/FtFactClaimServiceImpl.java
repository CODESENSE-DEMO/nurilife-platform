package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimService;
import kr.co.nurilife.dws.ft.service.FtFactClaimVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.ft.service.FtFactClaimFlow;
import kr.co.nurilife.dws.ft.service.FtFactClaimValidator;

/**
 * @Class Name : FtFactClaimServiceImpl.java
 * @Description : 보험금팩트 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     이정민         최초생성
 * @ 2021.01.22     오지은         CSR-2021-0601 정렬순서 변경
 * @ 2024.06.08     최동욱         CSR-2024-0290 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactClaimService")
public class FtFactClaimServiceImpl extends EgovAbstractServiceImpl implements FtFactClaimService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimServiceImpl.class);

	/** FtFactClaimMapper */
	@Resource(name = "ftFactClaimMapper")
	private FtFactClaimMapper ftFactClaimMapper;

	@Resource(name = "ftFactClaimProcMapper")
	private FtFactClaimProcMapper ftFactClaimProcMapper;

	/**
	 * 보험금팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactClaim(FtFactClaimVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(FtFactClaimFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		FtFactClaimValidator.check(vo);
		ftFactClaimMapper.registFtFactClaim(vo);
		return vo.getFactClaimNo();
	}

	/**
	 * 보험금팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactClaim(FtFactClaimVO vo) throws Exception {
		FtFactClaimVO saved = lock(vo);
		if (!FtFactClaimFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(FtFactClaimFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		FtFactClaimValidator.check(vo);
		ftFactClaimMapper.modifyFtFactClaim(vo);
	}

	/**
	 * 보험금팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactClaim(FtFactClaimVO vo) throws Exception {
		FtFactClaimVO saved = lock(vo);
		if (!FtFactClaimFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + FtFactClaimFlow.RULE.stateName(saved.getStatCd()));
		}
		ftFactClaimMapper.removeFtFactClaim(vo);
	}

	/**
	 * 보험금팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimVO
	 * @return 조회한 보험금팩트
	 * @exception Exception
	 */
	@Override
	public FtFactClaimVO retrieveFtFactClaim(FtFactClaimVO vo) throws Exception {
		FtFactClaimVO resultVO = ftFactClaimMapper.retrieveFtFactClaim(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactClaimList(CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimMapper.retrieveFtFactClaimList(searchVO);
	}

	/**
	 * 보험금팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactClaimListCnt(CmmDefaultVO searchVO) {
		return ftFactClaimMapper.retrieveFtFactClaimListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private FtFactClaimVO lock(FtFactClaimVO vo) throws Exception {
		FtFactClaimVO saved = ftFactClaimProcMapper.selectForUpdate(vo.getFactClaimNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
