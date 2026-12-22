package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationMonClsService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaEvaluationMonClsServiceImpl.java
 * @Description : 상담품질평가 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaEvaluationMonClsService")
public class QaEvaluationMonClsServiceImpl extends EgovAbstractServiceImpl implements QaEvaluationMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationMonClsServiceImpl.class);

	/** QaEvaluationMonClsDAO */
	@Resource(name = "qaEvaluationMonClsDAO")
	private QaEvaluationMonClsDAO qaEvaluationMonClsDAO;

	/**
	 * 상담품질평가 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaEvaluationMonClsDAO.insertQaEvaluationMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 상담품질평가 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		qaEvaluationMonClsDAO.updateQaEvaluationMonCls(vo);
	}

	/**
	 * 상담품질평가 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		qaEvaluationMonClsDAO.deleteQaEvaluationMonCls(vo);
	}

	/**
	 * 상담품질평가 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationMonClsVO
	 * @return 조회한 상담품질평가 월마감
	 * @exception Exception
	 */
	@Override
	public QaEvaluationMonClsVO selectQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		QaEvaluationMonClsVO resultVO = qaEvaluationMonClsDAO.selectQaEvaluationMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담품질평가 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaEvaluationMonClsList(CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationMonClsDAO.selectQaEvaluationMonClsList(searchVO);
	}

	/**
	 * 상담품질평가 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaEvaluationMonClsListTotCnt(CmmDefaultVO searchVO) {
		return qaEvaluationMonClsDAO.selectQaEvaluationMonClsListTotCnt(searchVO);
	}

}
