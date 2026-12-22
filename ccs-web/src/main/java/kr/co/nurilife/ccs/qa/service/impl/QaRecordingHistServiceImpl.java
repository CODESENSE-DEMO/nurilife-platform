package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingHistService;
import kr.co.nurilife.ccs.qa.service.QaRecordingHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaRecordingHistServiceImpl.java
 * @Description : 녹취 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     서준호         최초생성
 * @ 2018.07.21     윤태식         CSR-2018-0628 정렬순서 변경
 * @ 2020.05.08     오지은         CSR-2020-0436 예외처리 보완
 * @ 2022.09.24     조은비         CSR-2022-0858 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaRecordingHistService")
public class QaRecordingHistServiceImpl extends EgovAbstractServiceImpl implements QaRecordingHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingHistServiceImpl.class);

	/** QaRecordingHistDAO */
	@Resource(name = "qaRecordingHistDAO")
	private QaRecordingHistDAO qaRecordingHistDAO;

	/**
	 * 녹취 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaRecordingHistDAO.insertQaRecordingHist(vo);
		return vo.getRecordNo();
	}

	/**
	 * 녹취 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		qaRecordingHistDAO.updateQaRecordingHist(vo);
	}

	/**
	 * 녹취 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		qaRecordingHistDAO.deleteQaRecordingHist(vo);
	}

	/**
	 * 녹취 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingHistVO
	 * @return 조회한 녹취 변경이력
	 * @exception Exception
	 */
	@Override
	public QaRecordingHistVO selectQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		QaRecordingHistVO resultVO = qaRecordingHistDAO.selectQaRecordingHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 녹취 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaRecordingHistList(CmmDefaultVO searchVO) throws Exception {
		return qaRecordingHistDAO.selectQaRecordingHistList(searchVO);
	}

	/**
	 * 녹취 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaRecordingHistListTotCnt(CmmDefaultVO searchVO) {
		return qaRecordingHistDAO.selectQaRecordingHistListTotCnt(searchVO);
	}

}
