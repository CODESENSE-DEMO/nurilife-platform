package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferService;
import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.rm.service.RmContTransferFlow;
import kr.co.nurilife.sfa.rm.service.RmContTransferValidator;

/**
 * @Class Name : RmContTransferServiceImpl.java
 * @Description : 계약이관 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     오지은         최초생성
 * @ 2017.01.11     임재현         CSR-2017-0429 차세대 전환 대응
 * @ 2021.04.22     권혁진         CSR-2021-0769 컬럼 추가에 따른 수정
 * @ 2022.08.26     강민호         CSR-2022-0835 검색조건 기본값 변경
 * @ 2024.05.27     정수진         CSR-2024-0522 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmContTransferService")
public class RmContTransferServiceImpl extends EgovAbstractServiceImpl implements RmContTransferService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferServiceImpl.class);

	/** RmContTransferMapper */
	@Resource(name = "rmContTransferMapper")
	private RmContTransferMapper rmContTransferMapper;

	@Resource(name = "rmContTransferProcMapper")
	private RmContTransferProcMapper rmContTransferProcMapper;

	/**
	 * 계약이관을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmContTransfer(RmContTransferVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RmContTransferFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RmContTransferValidator.check(vo);
		rmContTransferMapper.registRmContTransfer(vo);
		return vo.getContTransferNo();
	}

	/**
	 * 계약이관을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmContTransfer(RmContTransferVO vo) throws Exception {
		RmContTransferVO saved = lock(vo);
		if (!RmContTransferFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RmContTransferFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RmContTransferValidator.check(vo);
		rmContTransferMapper.modifyRmContTransfer(vo);
	}

	/**
	 * 계약이관을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmContTransfer(RmContTransferVO vo) throws Exception {
		RmContTransferVO saved = lock(vo);
		if (!RmContTransferFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RmContTransferFlow.RULE.stateName(saved.getStatCd()));
		}
		rmContTransferMapper.removeRmContTransfer(vo);
	}

	/**
	 * 계약이관을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferVO
	 * @return 조회한 계약이관
	 * @exception Exception
	 */
	@Override
	public RmContTransferVO retrieveRmContTransfer(RmContTransferVO vo) throws Exception {
		RmContTransferVO resultVO = rmContTransferMapper.retrieveRmContTransfer(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약이관 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmContTransferList(CmmDefaultVO searchVO) throws Exception {
		return rmContTransferMapper.retrieveRmContTransferList(searchVO);
	}

	/**
	 * 계약이관 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmContTransferListCnt(CmmDefaultVO searchVO) {
		return rmContTransferMapper.retrieveRmContTransferListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RmContTransferVO lock(RmContTransferVO vo) throws Exception {
		RmContTransferVO saved = rmContTransferProcMapper.selectForUpdate(vo.getContTransferNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
