package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcCustNoteService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ac.service.AcCustNoteFlow;
import kr.co.nurilife.sfa.ac.service.AcCustNoteValidator;

/**
 * @Class Name : AcCustNoteServiceImpl.java
 * @Description : 고객메모 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acCustNoteService")
public class AcCustNoteServiceImpl extends EgovAbstractServiceImpl implements AcCustNoteService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteServiceImpl.class);

	/** AcCustNoteMapper */
	@Resource(name = "acCustNoteMapper")
	private AcCustNoteMapper acCustNoteMapper;

	@Resource(name = "acCustNoteProcMapper")
	private AcCustNoteProcMapper acCustNoteProcMapper;

	/**
	 * 고객메모을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcCustNote(AcCustNoteVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(AcCustNoteFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		AcCustNoteValidator.check(vo);
		acCustNoteMapper.registAcCustNote(vo);
		return vo.getNoteNo();
	}

	/**
	 * 고객메모을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcCustNote(AcCustNoteVO vo) throws Exception {
		AcCustNoteVO saved = lock(vo);
		if (!AcCustNoteFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(AcCustNoteFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		AcCustNoteValidator.check(vo);
		acCustNoteMapper.modifyAcCustNote(vo);
	}

	/**
	 * 고객메모을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcCustNote(AcCustNoteVO vo) throws Exception {
		AcCustNoteVO saved = lock(vo);
		if (!AcCustNoteFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + AcCustNoteFlow.RULE.stateName(saved.getStatCd()));
		}
		acCustNoteMapper.removeAcCustNote(vo);
	}

	/**
	 * 고객메모을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteVO
	 * @return 조회한 고객메모
	 * @exception Exception
	 */
	@Override
	public AcCustNoteVO retrieveAcCustNote(AcCustNoteVO vo) throws Exception {
		AcCustNoteVO resultVO = acCustNoteMapper.retrieveAcCustNote(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객메모 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcCustNoteList(CmmDefaultVO searchVO) throws Exception {
		return acCustNoteMapper.retrieveAcCustNoteList(searchVO);
	}

	/**
	 * 고객메모 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcCustNoteListCnt(CmmDefaultVO searchVO) {
		return acCustNoteMapper.retrieveAcCustNoteListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private AcCustNoteVO lock(AcCustNoteVO vo) throws Exception {
		AcCustNoteVO saved = acCustNoteProcMapper.selectForUpdate(vo.getNoteNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
