package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationDtlService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaEvaluationDtlServiceImpl.java
 * @Description : 상담품질평가 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     정수진         최초생성
 * @ 2014.01.22     신미경         CSR-2014-0834 성능 개선(인덱스 힌트 추가)
 * @ 2015.03.25     김성훈         CSR-2015-0580 검색조건 기본값 변경
 * @ 2018.05.23     한승우         CSR-2018-0237 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaEvaluationDtlService")
public class QaEvaluationDtlServiceImpl extends EgovAbstractServiceImpl implements QaEvaluationDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationDtlServiceImpl.class);

	/** QaEvaluationDtlDAO */
	@Resource(name = "qaEvaluationDtlDAO")
	private QaEvaluationDtlDAO qaEvaluationDtlDAO;

	/**
	 * 상담품질평가 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaEvaluationDtlDAO.insertQaEvaluationDtl(vo);
		return vo.getEvalNo();
	}

	/**
	 * 상담품질평가 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		qaEvaluationDtlDAO.updateQaEvaluationDtl(vo);
	}

	/**
	 * 상담품질평가 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		qaEvaluationDtlDAO.deleteQaEvaluationDtl(vo);
	}

	/**
	 * 상담품질평가 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationDtlVO
	 * @return 조회한 상담품질평가 상세
	 * @exception Exception
	 */
	@Override
	public QaEvaluationDtlVO selectQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		QaEvaluationDtlVO resultVO = qaEvaluationDtlDAO.selectQaEvaluationDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담품질평가 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaEvaluationDtlList(CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationDtlDAO.selectQaEvaluationDtlList(searchVO);
	}

	/**
	 * 상담품질평가 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaEvaluationDtlListTotCnt(CmmDefaultVO searchVO) {
		return qaEvaluationDtlDAO.selectQaEvaluationDtlListTotCnt(searchVO);
	}

}
