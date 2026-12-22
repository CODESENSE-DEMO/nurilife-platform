package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissService;
import kr.co.nurilife.sfa.rm.service.RmDismissVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.rm.service.RmDismissFlow;
import kr.co.nurilife.sfa.rm.service.RmDismissValidator;

/**
 * @Class Name : RmDismissServiceImpl.java
 * @Description : 해촉 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmDismissService")
public class RmDismissServiceImpl extends EgovAbstractServiceImpl implements RmDismissService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissServiceImpl.class);

	/** RmDismissMapper */
	@Resource(name = "rmDismissMapper")
	private RmDismissMapper rmDismissMapper;

	@Resource(name = "rmDismissProcMapper")
	private RmDismissProcMapper rmDismissProcMapper;

	/**
	 * 해촉을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmDismiss(RmDismissVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RmDismissFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RmDismissValidator.check(vo);
		rmDismissMapper.registRmDismiss(vo);
		return vo.getDismissNo();
	}

	/**
	 * 해촉을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmDismiss(RmDismissVO vo) throws Exception {
		RmDismissVO saved = lock(vo);
		if (!RmDismissFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RmDismissFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RmDismissValidator.check(vo);
		rmDismissMapper.modifyRmDismiss(vo);
	}

	/**
	 * 해촉을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmDismiss(RmDismissVO vo) throws Exception {
		RmDismissVO saved = lock(vo);
		if (!RmDismissFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RmDismissFlow.RULE.stateName(saved.getStatCd()));
		}
		rmDismissMapper.removeRmDismiss(vo);
	}

	/**
	 * 해촉을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissVO
	 * @return 조회한 해촉
	 * @exception Exception
	 */
	@Override
	public RmDismissVO retrieveRmDismiss(RmDismissVO vo) throws Exception {
		RmDismissVO resultVO = rmDismissMapper.retrieveRmDismiss(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해촉 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmDismissList(CmmDefaultVO searchVO) throws Exception {
		return rmDismissMapper.retrieveRmDismissList(searchVO);
	}

	/**
	 * 해촉 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmDismissListCnt(CmmDefaultVO searchVO) {
		return rmDismissMapper.retrieveRmDismissListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RmDismissVO lock(RmDismissVO vo) throws Exception {
		RmDismissVO saved = rmDismissProcMapper.selectForUpdate(vo.getDismissNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
