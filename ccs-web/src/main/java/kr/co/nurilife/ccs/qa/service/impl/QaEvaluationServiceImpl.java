package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.qa.service.QaEvaluationFlow;
import kr.co.nurilife.ccs.qa.service.QaEvaluationValidator;

/**
 * @Class Name : QaEvaluationServiceImpl.java
 * @Description : 상담품질평가 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     권혁진         최초생성
 * @ 2015.03.24     강민호         CSR-2015-0786 운영 오류 수정
 * @ 2019.02.09     박지영         CSR-2019-0245 정렬순서 변경
 * @ 2022.09.01     서준호         CSR-2022-0357 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaEvaluationService")
public class QaEvaluationServiceImpl extends EgovAbstractServiceImpl implements QaEvaluationService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationServiceImpl.class);

	/** QaEvaluationDAO */
	@Resource(name = "qaEvaluationDAO")
	private QaEvaluationDAO qaEvaluationDAO;

	@Resource(name = "qaEvaluationProcMapper")
	private QaEvaluationProcMapper qaEvaluationProcMapper;

	/**
	 * 상담품질평가을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaEvaluation(QaEvaluationVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(QaEvaluationFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		QaEvaluationValidator.check(vo);
		qaEvaluationDAO.insertQaEvaluation(vo);
		return vo.getEvalNo();
	}

	/**
	 * 상담품질평가을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaEvaluation(QaEvaluationVO vo) throws Exception {
		QaEvaluationVO saved = lock(vo);
		if (!QaEvaluationFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(QaEvaluationFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		QaEvaluationValidator.check(vo);
		qaEvaluationDAO.updateQaEvaluation(vo);
	}

	/**
	 * 상담품질평가을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaEvaluation(QaEvaluationVO vo) throws Exception {
		QaEvaluationVO saved = lock(vo);
		if (!QaEvaluationFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + QaEvaluationFlow.RULE.stateName(saved.getStatCd()));
		}
		qaEvaluationDAO.deleteQaEvaluation(vo);
	}

	/**
	 * 상담품질평가을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationVO
	 * @return 조회한 상담품질평가
	 * @exception Exception
	 */
	@Override
	public QaEvaluationVO selectQaEvaluation(QaEvaluationVO vo) throws Exception {
		QaEvaluationVO resultVO = qaEvaluationDAO.selectQaEvaluation(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담품질평가 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaEvaluationList(CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationDAO.selectQaEvaluationList(searchVO);
	}

	/**
	 * 상담품질평가 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaEvaluationListTotCnt(CmmDefaultVO searchVO) {
		return qaEvaluationDAO.selectQaEvaluationListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private QaEvaluationVO lock(QaEvaluationVO vo) throws Exception {
		QaEvaluationVO saved = qaEvaluationProcMapper.selectForUpdate(vo.getEvalNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
