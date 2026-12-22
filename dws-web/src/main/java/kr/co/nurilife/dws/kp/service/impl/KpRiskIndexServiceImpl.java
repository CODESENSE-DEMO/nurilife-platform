package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.kp.service.KpRiskIndexFlow;
import kr.co.nurilife.dws.kp.service.KpRiskIndexValidator;

/**
 * @Class Name : KpRiskIndexServiceImpl.java
 * @Description : 리스크지표 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     한승우         최초생성
 * @ 2018.12.15     정수진         CSR-2018-0604 신규 상품 대응
 * @ 2023.12.10     임재현         CSR-2023-0181 페이징 오류 수정
 * @ 2024.03.07     신미경         CSR-2024-0420 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpRiskIndexService")
public class KpRiskIndexServiceImpl extends EgovAbstractServiceImpl implements KpRiskIndexService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexServiceImpl.class);

	/** KpRiskIndexMapper */
	@Resource(name = "kpRiskIndexMapper")
	private KpRiskIndexMapper kpRiskIndexMapper;

	@Resource(name = "kpRiskIndexProcMapper")
	private KpRiskIndexProcMapper kpRiskIndexProcMapper;

	/**
	 * 리스크지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpRiskIndex(KpRiskIndexVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(KpRiskIndexFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		KpRiskIndexValidator.check(vo);
		kpRiskIndexMapper.registKpRiskIndex(vo);
		return vo.getRiskNo();
	}

	/**
	 * 리스크지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpRiskIndex(KpRiskIndexVO vo) throws Exception {
		KpRiskIndexVO saved = lock(vo);
		if (!KpRiskIndexFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(KpRiskIndexFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		KpRiskIndexValidator.check(vo);
		kpRiskIndexMapper.modifyKpRiskIndex(vo);
	}

	/**
	 * 리스크지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpRiskIndex(KpRiskIndexVO vo) throws Exception {
		KpRiskIndexVO saved = lock(vo);
		if (!KpRiskIndexFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + KpRiskIndexFlow.RULE.stateName(saved.getStatCd()));
		}
		kpRiskIndexMapper.removeKpRiskIndex(vo);
	}

	/**
	 * 리스크지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexVO
	 * @return 조회한 리스크지표
	 * @exception Exception
	 */
	@Override
	public KpRiskIndexVO retrieveKpRiskIndex(KpRiskIndexVO vo) throws Exception {
		KpRiskIndexVO resultVO = kpRiskIndexMapper.retrieveKpRiskIndex(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 리스크지표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpRiskIndexList(CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexMapper.retrieveKpRiskIndexList(searchVO);
	}

	/**
	 * 리스크지표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpRiskIndexListCnt(CmmDefaultVO searchVO) {
		return kpRiskIndexMapper.retrieveKpRiskIndexListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private KpRiskIndexVO lock(KpRiskIndexVO vo) throws Exception {
		KpRiskIndexVO saved = kpRiskIndexProcMapper.selectForUpdate(vo.getRiskNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
