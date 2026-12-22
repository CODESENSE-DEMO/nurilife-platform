package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqClaimReqService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.rq.service.RqClaimReqFlow;
import kr.co.nurilife.cpt.rq.service.RqClaimReqValidator;

/**
 * @Class Name : RqClaimReqServiceImpl.java
 * @Description : 보험금청구 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     박지영         최초생성
 * @ 2020.07.19     한승우         CSR-2020-0306 개인정보 마스킹 적용
 * @ 2021.05.26     김성훈         CSR-2021-0452 검색조건 기본값 변경
 * @ 2021.06.25     신미경         CSR-2021-0341 컬럼 추가에 따른 수정
 * @ 2022.02.02     임재현         CSR-2022-0652 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqClaimReqService")
public class RqClaimReqServiceImpl extends EgovAbstractServiceImpl implements RqClaimReqService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqServiceImpl.class);

	/** RqClaimReqMapper */
	@Resource(name = "rqClaimReqMapper")
	private RqClaimReqMapper rqClaimReqMapper;

	@Resource(name = "rqClaimReqProcMapper")
	private RqClaimReqProcMapper rqClaimReqProcMapper;

	/**
	 * 보험금청구을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqClaimReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqClaimReq(RqClaimReqVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RqClaimReqFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RqClaimReqValidator.check(vo);
		rqClaimReqMapper.registRqClaimReq(vo);
		return vo.getClaimReqNo();
	}

	/**
	 * 보험금청구을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqClaimReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqClaimReq(RqClaimReqVO vo) throws Exception {
		RqClaimReqVO saved = lock(vo);
		if (!RqClaimReqFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RqClaimReqFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RqClaimReqValidator.check(vo);
		rqClaimReqMapper.modifyRqClaimReq(vo);
	}

	/**
	 * 보험금청구을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqClaimReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqClaimReq(RqClaimReqVO vo) throws Exception {
		RqClaimReqVO saved = lock(vo);
		if (!RqClaimReqFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RqClaimReqFlow.RULE.stateName(saved.getStatCd()));
		}
		rqClaimReqMapper.removeRqClaimReq(vo);
	}

	/**
	 * 보험금청구을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqVO
	 * @return 조회한 보험금청구
	 * @exception Exception
	 */
	@Override
	public RqClaimReqVO retrieveRqClaimReq(RqClaimReqVO vo) throws Exception {
		RqClaimReqVO resultVO = rqClaimReqMapper.retrieveRqClaimReq(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금청구 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqClaimReqList(CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqMapper.retrieveRqClaimReqList(searchVO);
	}

	/**
	 * 보험금청구 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqClaimReqListCnt(CmmDefaultVO searchVO) {
		return rqClaimReqMapper.retrieveRqClaimReqListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RqClaimReqVO lock(RqClaimReqVO vo) throws Exception {
		RqClaimReqVO saved = rqClaimReqProcMapper.selectForUpdate(vo.getClaimReqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
