package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationHistService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaEvaluationHistServiceImpl.java
 * @Description : 상담품질평가 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     조은비         최초생성
 * @ 2017.11.15     윤태식         CSR-2017-0142 화면 항목 변경
 * @ 2018.05.06     정수진         CSR-2018-0130 화면 항목 변경
 * @ 2019.04.23     김성훈         CSR-2019-0427 화면 항목 변경
 * @ 2020.03.19     조은비         CSR-2020-0136 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaEvaluationHistService")
public class QaEvaluationHistServiceImpl extends EgovAbstractServiceImpl implements QaEvaluationHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationHistServiceImpl.class);

	/** QaEvaluationHistDAO */
	@Resource(name = "qaEvaluationHistDAO")
	private QaEvaluationHistDAO qaEvaluationHistDAO;

	/**
	 * 상담품질평가 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaEvaluationHistDAO.insertQaEvaluationHist(vo);
		return vo.getEvalNo();
	}

	/**
	 * 상담품질평가 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		qaEvaluationHistDAO.updateQaEvaluationHist(vo);
	}

	/**
	 * 상담품질평가 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		qaEvaluationHistDAO.deleteQaEvaluationHist(vo);
	}

	/**
	 * 상담품질평가 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationHistVO
	 * @return 조회한 상담품질평가 변경이력
	 * @exception Exception
	 */
	@Override
	public QaEvaluationHistVO selectQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		QaEvaluationHistVO resultVO = qaEvaluationHistDAO.selectQaEvaluationHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담품질평가 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaEvaluationHistList(CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationHistDAO.selectQaEvaluationHistList(searchVO);
	}

	/**
	 * 상담품질평가 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaEvaluationHistListTotCnt(CmmDefaultVO searchVO) {
		return qaEvaluationHistDAO.selectQaEvaluationHistListTotCnt(searchVO);
	}

}
