package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateService;
import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.sm.service.SmTemplateFlow;
import kr.co.nurilife.ccs.sm.service.SmTemplateValidator;

/**
 * @Class Name : SmTemplateServiceImpl.java
 * @Description : 메시지템플릿 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     권혁진         최초생성
 * @ 2018.03.11     장혜린         CSR-2018-0412 운영 오류 수정
 * @ 2020.02.24     윤태식         CSR-2020-0065 금감원 지적사항 반영
 * @ 2024.12.02     임재현         CSR-2024-0825 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smTemplateService")
public class SmTemplateServiceImpl extends EgovAbstractServiceImpl implements SmTemplateService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateServiceImpl.class);

	/** SmTemplateDAO */
	@Resource(name = "smTemplateDAO")
	private SmTemplateDAO smTemplateDAO;

	@Resource(name = "smTemplateProcMapper")
	private SmTemplateProcMapper smTemplateProcMapper;

	/**
	 * 메시지템플릿을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmTemplate(SmTemplateVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(SmTemplateFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		SmTemplateValidator.check(vo);
		smTemplateDAO.insertSmTemplate(vo);
		return vo.getTemplateNo();
	}

	/**
	 * 메시지템플릿을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmTemplate(SmTemplateVO vo) throws Exception {
		SmTemplateVO saved = lock(vo);
		if (!SmTemplateFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(SmTemplateFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		SmTemplateValidator.check(vo);
		smTemplateDAO.updateSmTemplate(vo);
	}

	/**
	 * 메시지템플릿을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmTemplate(SmTemplateVO vo) throws Exception {
		SmTemplateVO saved = lock(vo);
		if (!SmTemplateFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + SmTemplateFlow.RULE.stateName(saved.getStatCd()));
		}
		smTemplateDAO.deleteSmTemplate(vo);
	}

	/**
	 * 메시지템플릿을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateVO
	 * @return 조회한 메시지템플릿
	 * @exception Exception
	 */
	@Override
	public SmTemplateVO selectSmTemplate(SmTemplateVO vo) throws Exception {
		SmTemplateVO resultVO = smTemplateDAO.selectSmTemplate(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 메시지템플릿 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmTemplateList(CmmDefaultVO searchVO) throws Exception {
		return smTemplateDAO.selectSmTemplateList(searchVO);
	}

	/**
	 * 메시지템플릿 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmTemplateListTotCnt(CmmDefaultVO searchVO) {
		return smTemplateDAO.selectSmTemplateListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private SmTemplateVO lock(SmTemplateVO vo) throws Exception {
		SmTemplateVO saved = smTemplateProcMapper.selectForUpdate(vo.getTemplateNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
