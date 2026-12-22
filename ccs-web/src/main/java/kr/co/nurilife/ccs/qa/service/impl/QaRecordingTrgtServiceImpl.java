package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtService;
import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaRecordingTrgtServiceImpl.java
 * @Description : 녹취 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     신미경         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaRecordingTrgtService")
public class QaRecordingTrgtServiceImpl extends EgovAbstractServiceImpl implements QaRecordingTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingTrgtServiceImpl.class);

	/** QaRecordingTrgtDAO */
	@Resource(name = "qaRecordingTrgtDAO")
	private QaRecordingTrgtDAO qaRecordingTrgtDAO;

	/**
	 * 녹취 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaRecordingTrgtDAO.insertQaRecordingTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 녹취 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		qaRecordingTrgtDAO.updateQaRecordingTrgt(vo);
	}

	/**
	 * 녹취 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		qaRecordingTrgtDAO.deleteQaRecordingTrgt(vo);
	}

	/**
	 * 녹취 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingTrgtVO
	 * @return 조회한 녹취 처리대상
	 * @exception Exception
	 */
	@Override
	public QaRecordingTrgtVO selectQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		QaRecordingTrgtVO resultVO = qaRecordingTrgtDAO.selectQaRecordingTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 녹취 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaRecordingTrgtList(CmmDefaultVO searchVO) throws Exception {
		return qaRecordingTrgtDAO.selectQaRecordingTrgtList(searchVO);
	}

	/**
	 * 녹취 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaRecordingTrgtListTotCnt(CmmDefaultVO searchVO) {
		return qaRecordingTrgtDAO.selectQaRecordingTrgtListTotCnt(searchVO);
	}

}
