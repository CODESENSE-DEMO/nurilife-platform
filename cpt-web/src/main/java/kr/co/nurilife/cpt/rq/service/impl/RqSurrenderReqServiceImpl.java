package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqFlow;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqValidator;

/**
 * @Class Name : RqSurrenderReqServiceImpl.java
 * @Description : 해약신청 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     강민호         최초생성
 * @ 2019.12.23     권혁진         CSR-2019-0528 화면 항목 변경
 * @ 2022.06.19     서준호         CSR-2022-0319 신규 상품 대응
 * @ 2022.08.07     오지은         CSR-2022-0784 화면 항목 변경
 * @ 2024.01.16     최동욱         CSR-2024-0363 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqSurrenderReqService")
public class RqSurrenderReqServiceImpl extends EgovAbstractServiceImpl implements RqSurrenderReqService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqServiceImpl.class);

	/** RqSurrenderReqMapper */
	@Resource(name = "rqSurrenderReqMapper")
	private RqSurrenderReqMapper rqSurrenderReqMapper;

	@Resource(name = "rqSurrenderReqProcMapper")
	private RqSurrenderReqProcMapper rqSurrenderReqProcMapper;

	/**
	 * 해약신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqSurrenderReq(RqSurrenderReqVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RqSurrenderReqFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RqSurrenderReqValidator.check(vo);
		rqSurrenderReqMapper.registRqSurrenderReq(vo);
		return vo.getSurrReqNo();
	}

	/**
	 * 해약신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqSurrenderReq(RqSurrenderReqVO vo) throws Exception {
		RqSurrenderReqVO saved = lock(vo);
		if (!RqSurrenderReqFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RqSurrenderReqFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RqSurrenderReqValidator.check(vo);
		rqSurrenderReqMapper.modifyRqSurrenderReq(vo);
	}

	/**
	 * 해약신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqSurrenderReq(RqSurrenderReqVO vo) throws Exception {
		RqSurrenderReqVO saved = lock(vo);
		if (!RqSurrenderReqFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RqSurrenderReqFlow.RULE.stateName(saved.getStatCd()));
		}
		rqSurrenderReqMapper.removeRqSurrenderReq(vo);
	}

	/**
	 * 해약신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqVO
	 * @return 조회한 해약신청
	 * @exception Exception
	 */
	@Override
	public RqSurrenderReqVO retrieveRqSurrenderReq(RqSurrenderReqVO vo) throws Exception {
		RqSurrenderReqVO resultVO = rqSurrenderReqMapper.retrieveRqSurrenderReq(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqSurrenderReqList(CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqMapper.retrieveRqSurrenderReqList(searchVO);
	}

	/**
	 * 해약신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqSurrenderReqListCnt(CmmDefaultVO searchVO) {
		return rqSurrenderReqMapper.retrieveRqSurrenderReqListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RqSurrenderReqVO lock(RqSurrenderReqVO vo) throws Exception {
		RqSurrenderReqVO saved = rqSurrenderReqProcMapper.selectForUpdate(vo.getSurrReqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
