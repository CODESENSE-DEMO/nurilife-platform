package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionFlow;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionValidator;

/**
 * @Class Name : VcVocOpinionServiceImpl.java
 * @Description : 고객의소리 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     정수진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcVocOpinionService")
public class VcVocOpinionServiceImpl extends EgovAbstractServiceImpl implements VcVocOpinionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionServiceImpl.class);

	/** VcVocOpinionDAO */
	@Resource(name = "vcVocOpinionDAO")
	private VcVocOpinionDAO vcVocOpinionDAO;

	@Resource(name = "vcVocOpinionProcMapper")
	private VcVocOpinionProcMapper vcVocOpinionProcMapper;

	/**
	 * 고객의소리을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(VcVocOpinionFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		VcVocOpinionValidator.check(vo);
		vcVocOpinionDAO.insertVcVocOpinion(vo);
		return vo.getVocNo();
	}

	/**
	 * 고객의소리을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		VcVocOpinionVO saved = lock(vo);
		if (!VcVocOpinionFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(VcVocOpinionFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		VcVocOpinionValidator.check(vo);
		vcVocOpinionDAO.updateVcVocOpinion(vo);
	}

	/**
	 * 고객의소리을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		VcVocOpinionVO saved = lock(vo);
		if (!VcVocOpinionFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + VcVocOpinionFlow.RULE.stateName(saved.getStatCd()));
		}
		vcVocOpinionDAO.deleteVcVocOpinion(vo);
	}

	/**
	 * 고객의소리을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionVO
	 * @return 조회한 고객의소리
	 * @exception Exception
	 */
	@Override
	public VcVocOpinionVO selectVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		VcVocOpinionVO resultVO = vcVocOpinionDAO.selectVcVocOpinion(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객의소리 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcVocOpinionList(CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionDAO.selectVcVocOpinionList(searchVO);
	}

	/**
	 * 고객의소리 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcVocOpinionListTotCnt(CmmDefaultVO searchVO) {
		return vcVocOpinionDAO.selectVcVocOpinionListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private VcVocOpinionVO lock(VcVocOpinionVO vo) throws Exception {
		VcVocOpinionVO saved = vcVocOpinionProcMapper.selectForUpdate(vo.getVocNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
