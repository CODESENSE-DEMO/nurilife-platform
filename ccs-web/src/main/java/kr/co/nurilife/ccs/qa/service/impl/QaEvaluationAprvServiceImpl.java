package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationAprvService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaEvaluationAprvServiceImpl.java
 * @Description : 상담품질평가 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     정수진         최초생성
 * @ 2017.10.28     오지은         CSR-2017-0636 개인정보 마스킹 적용
 * @ 2023.09.21     한승우         CSR-2023-0142 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaEvaluationAprvService")
public class QaEvaluationAprvServiceImpl extends EgovAbstractServiceImpl implements QaEvaluationAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationAprvServiceImpl.class);

	/** QaEvaluationAprvDAO */
	@Resource(name = "qaEvaluationAprvDAO")
	private QaEvaluationAprvDAO qaEvaluationAprvDAO;

	/**
	 * 상담품질평가 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaEvaluationAprvDAO.insertQaEvaluationAprv(vo);
		return vo.getEvalNo();
	}

	/**
	 * 상담품질평가 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		qaEvaluationAprvDAO.updateQaEvaluationAprv(vo);
	}

	/**
	 * 상담품질평가 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		qaEvaluationAprvDAO.deleteQaEvaluationAprv(vo);
	}

	/**
	 * 상담품질평가 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationAprvVO
	 * @return 조회한 상담품질평가 결재
	 * @exception Exception
	 */
	@Override
	public QaEvaluationAprvVO selectQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		QaEvaluationAprvVO resultVO = qaEvaluationAprvDAO.selectQaEvaluationAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담품질평가 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaEvaluationAprvList(CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationAprvDAO.selectQaEvaluationAprvList(searchVO);
	}

	/**
	 * 상담품질평가 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaEvaluationAprvListTotCnt(CmmDefaultVO searchVO) {
		return qaEvaluationAprvDAO.selectQaEvaluationAprvListTotCnt(searchVO);
	}

}
