package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeFlow;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeValidator;

/**
 * @Class Name : MbTermsAgreeServiceImpl.java
 * @Description : 약관동의 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     서준호         최초생성
 * @ 2024.12.23     임재현         CSR-2024-0810 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbTermsAgreeService")
public class MbTermsAgreeServiceImpl extends EgovAbstractServiceImpl implements MbTermsAgreeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeServiceImpl.class);

	/** MbTermsAgreeMapper */
	@Resource(name = "mbTermsAgreeMapper")
	private MbTermsAgreeMapper mbTermsAgreeMapper;

	@Resource(name = "mbTermsAgreeProcMapper")
	private MbTermsAgreeProcMapper mbTermsAgreeProcMapper;

	/**
	 * 약관동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbTermsAgree(MbTermsAgreeVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(MbTermsAgreeFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		MbTermsAgreeValidator.check(vo);
		mbTermsAgreeMapper.registMbTermsAgree(vo);
		return vo.getAgreeNo();
	}

	/**
	 * 약관동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbTermsAgree(MbTermsAgreeVO vo) throws Exception {
		MbTermsAgreeVO saved = lock(vo);
		if (!MbTermsAgreeFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(MbTermsAgreeFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		MbTermsAgreeValidator.check(vo);
		mbTermsAgreeMapper.modifyMbTermsAgree(vo);
	}

	/**
	 * 약관동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbTermsAgree(MbTermsAgreeVO vo) throws Exception {
		MbTermsAgreeVO saved = lock(vo);
		if (!MbTermsAgreeFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + MbTermsAgreeFlow.RULE.stateName(saved.getStatCd()));
		}
		mbTermsAgreeMapper.removeMbTermsAgree(vo);
	}

	/**
	 * 약관동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeVO
	 * @return 조회한 약관동의
	 * @exception Exception
	 */
	@Override
	public MbTermsAgreeVO retrieveMbTermsAgree(MbTermsAgreeVO vo) throws Exception {
		MbTermsAgreeVO resultVO = mbTermsAgreeMapper.retrieveMbTermsAgree(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 약관동의 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbTermsAgreeList(CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeMapper.retrieveMbTermsAgreeList(searchVO);
	}

	/**
	 * 약관동의 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbTermsAgreeListCnt(CmmDefaultVO searchVO) {
		return mbTermsAgreeMapper.retrieveMbTermsAgreeListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private MbTermsAgreeVO lock(MbTermsAgreeVO vo) throws Exception {
		MbTermsAgreeVO saved = mbTermsAgreeProcMapper.selectForUpdate(vo.getAgreeNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
