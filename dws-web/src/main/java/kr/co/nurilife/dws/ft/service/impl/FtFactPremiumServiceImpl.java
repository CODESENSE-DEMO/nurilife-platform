package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.ft.service.FtFactPremiumFlow;
import kr.co.nurilife.dws.ft.service.FtFactPremiumValidator;

/**
 * @Class Name : FtFactPremiumServiceImpl.java
 * @Description : 수입보험료팩트 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     황보람         최초생성
 * @ 2020.09.17     오지은         CSR-2020-0178 성능 개선(인덱스 힌트 추가)
 * @ 2021.06.14     강민호         CSR-2021-0288 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactPremiumService")
public class FtFactPremiumServiceImpl extends EgovAbstractServiceImpl implements FtFactPremiumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumServiceImpl.class);

	/** FtFactPremiumMapper */
	@Resource(name = "ftFactPremiumMapper")
	private FtFactPremiumMapper ftFactPremiumMapper;

	@Resource(name = "ftFactPremiumProcMapper")
	private FtFactPremiumProcMapper ftFactPremiumProcMapper;

	/**
	 * 수입보험료팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactPremium(FtFactPremiumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(FtFactPremiumFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		FtFactPremiumValidator.check(vo);
		ftFactPremiumMapper.registFtFactPremium(vo);
		return vo.getFactPremNo();
	}

	/**
	 * 수입보험료팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactPremium(FtFactPremiumVO vo) throws Exception {
		FtFactPremiumVO saved = lock(vo);
		if (!FtFactPremiumFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(FtFactPremiumFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		FtFactPremiumValidator.check(vo);
		ftFactPremiumMapper.modifyFtFactPremium(vo);
	}

	/**
	 * 수입보험료팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactPremium(FtFactPremiumVO vo) throws Exception {
		FtFactPremiumVO saved = lock(vo);
		if (!FtFactPremiumFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + FtFactPremiumFlow.RULE.stateName(saved.getStatCd()));
		}
		ftFactPremiumMapper.removeFtFactPremium(vo);
	}

	/**
	 * 수입보험료팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumVO
	 * @return 조회한 수입보험료팩트
	 * @exception Exception
	 */
	@Override
	public FtFactPremiumVO retrieveFtFactPremium(FtFactPremiumVO vo) throws Exception {
		FtFactPremiumVO resultVO = ftFactPremiumMapper.retrieveFtFactPremium(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수입보험료팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactPremiumList(CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumMapper.retrieveFtFactPremiumList(searchVO);
	}

	/**
	 * 수입보험료팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactPremiumListCnt(CmmDefaultVO searchVO) {
		return ftFactPremiumMapper.retrieveFtFactPremiumListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private FtFactPremiumVO lock(FtFactPremiumVO vo) throws Exception {
		FtFactPremiumVO saved = ftFactPremiumProcMapper.selectForUpdate(vo.getFactPremNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
