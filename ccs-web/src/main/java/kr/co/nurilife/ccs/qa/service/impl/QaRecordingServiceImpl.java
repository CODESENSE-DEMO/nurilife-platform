package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingService;
import kr.co.nurilife.ccs.qa.service.QaRecordingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.qa.service.QaRecordingFlow;
import kr.co.nurilife.ccs.qa.service.QaRecordingValidator;

/**
 * @Class Name : QaRecordingServiceImpl.java
 * @Description : 녹취 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     권혁진         최초생성
 * @ 2014.05.08     장혜린         CSR-2014-0338 차세대 전환 대응
 * @ 2015.10.01     신미경         CSR-2015-0801 예외처리 보완
 * @ 2020.01.19     조은비         CSR-2020-0534 상품 개정 반영
 * @ 2024.04.11     정수진         CSR-2024-0041 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaRecordingService")
public class QaRecordingServiceImpl extends EgovAbstractServiceImpl implements QaRecordingService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingServiceImpl.class);

	/** QaRecordingDAO */
	@Resource(name = "qaRecordingDAO")
	private QaRecordingDAO qaRecordingDAO;

	@Resource(name = "qaRecordingProcMapper")
	private QaRecordingProcMapper qaRecordingProcMapper;

	/**
	 * 녹취을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaRecording(QaRecordingVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(QaRecordingFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		QaRecordingValidator.check(vo);
		qaRecordingDAO.insertQaRecording(vo);
		return vo.getRecordNo();
	}

	/**
	 * 녹취을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaRecording(QaRecordingVO vo) throws Exception {
		QaRecordingVO saved = lock(vo);
		if (!QaRecordingFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(QaRecordingFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		QaRecordingValidator.check(vo);
		qaRecordingDAO.updateQaRecording(vo);
	}

	/**
	 * 녹취을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaRecording(QaRecordingVO vo) throws Exception {
		QaRecordingVO saved = lock(vo);
		if (!QaRecordingFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + QaRecordingFlow.RULE.stateName(saved.getStatCd()));
		}
		qaRecordingDAO.deleteQaRecording(vo);
	}

	/**
	 * 녹취을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingVO
	 * @return 조회한 녹취
	 * @exception Exception
	 */
	@Override
	public QaRecordingVO selectQaRecording(QaRecordingVO vo) throws Exception {
		QaRecordingVO resultVO = qaRecordingDAO.selectQaRecording(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 녹취 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaRecordingList(CmmDefaultVO searchVO) throws Exception {
		return qaRecordingDAO.selectQaRecordingList(searchVO);
	}

	/**
	 * 녹취 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaRecordingListTotCnt(CmmDefaultVO searchVO) {
		return qaRecordingDAO.selectQaRecordingListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private QaRecordingVO lock(QaRecordingVO vo) throws Exception {
		QaRecordingVO saved = qaRecordingProcMapper.selectForUpdate(vo.getRecordNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
