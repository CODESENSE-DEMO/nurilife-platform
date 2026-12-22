package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqService;
import kr.co.nurilife.fis.ap.service.ApPayReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.ap.service.ApPayReqFlow;
import kr.co.nurilife.fis.ap.service.ApPayReqValidator;

/**
 * @Class Name : ApPayReqServiceImpl.java
 * @Description : 지급요청 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     이정민         최초생성
 * @ 2013.02.02     한승우         CSR-2013-0076 차세대 전환 대응
 * @ 2013.08.26     윤태식         CSR-2013-0586 성능 개선(인덱스 힌트 추가)
 * @ 2016.03.01     박지영         CSR-2016-0688 정렬순서 변경
 * @ 2021.02.13     박지영         CSR-2021-0253 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apPayReqService")
public class ApPayReqServiceImpl extends EgovAbstractServiceImpl implements ApPayReqService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqServiceImpl.class);

	/** ApPayReqDAO */
	@Resource(name = "apPayReqDAO")
	private ApPayReqDAO apPayReqDAO;

	@Resource(name = "apPayReqProcMapper")
	private ApPayReqProcMapper apPayReqProcMapper;

	/**
	 * 지급요청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApPayReq(ApPayReqVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ApPayReqFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ApPayReqValidator.check(vo);
		apPayReqDAO.insertApPayReq(vo);
		return vo.getPayReqNo();
	}

	/**
	 * 지급요청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApPayReq(ApPayReqVO vo) throws Exception {
		ApPayReqVO saved = lock(vo);
		if (!ApPayReqFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ApPayReqFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ApPayReqValidator.check(vo);
		apPayReqDAO.updateApPayReq(vo);
	}

	/**
	 * 지급요청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApPayReq(ApPayReqVO vo) throws Exception {
		ApPayReqVO saved = lock(vo);
		if (!ApPayReqFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ApPayReqFlow.RULE.stateName(saved.getStatCd()));
		}
		apPayReqDAO.deleteApPayReq(vo);
	}

	/**
	 * 지급요청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqVO
	 * @return 조회한 지급요청
	 * @exception Exception
	 */
	@Override
	public ApPayReqVO selectApPayReq(ApPayReqVO vo) throws Exception {
		ApPayReqVO resultVO = apPayReqDAO.selectApPayReq(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지급요청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApPayReqList(CmmDefaultVO searchVO) throws Exception {
		return apPayReqDAO.selectApPayReqList(searchVO);
	}

	/**
	 * 지급요청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 총 갯수
	 * @exception
	 */
	@Override
	public int selectApPayReqListTotCnt(CmmDefaultVO searchVO) {
		return apPayReqDAO.selectApPayReqListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ApPayReqVO lock(ApPayReqVO vo) throws Exception {
		ApPayReqVO saved = apPayReqProcMapper.selectForUpdate(vo.getPayReqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
