package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingErrService;
import kr.co.nurilife.ccs.qa.service.QaRecordingErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaRecordingErrServiceImpl.java
 * @Description : 녹취 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     임재현         최초생성
 * @ 2014.08.17     권혁진         CSR-2014-0397 컬럼 추가에 따른 수정
 * @ 2017.05.07     권혁진         CSR-2017-0226 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaRecordingErrService")
public class QaRecordingErrServiceImpl extends EgovAbstractServiceImpl implements QaRecordingErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingErrServiceImpl.class);

	/** QaRecordingErrDAO */
	@Resource(name = "qaRecordingErrDAO")
	private QaRecordingErrDAO qaRecordingErrDAO;

	/**
	 * 녹취 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaRecordingErrDAO.insertQaRecordingErr(vo);
		return vo.getRecordNo();
	}

	/**
	 * 녹취 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		qaRecordingErrDAO.updateQaRecordingErr(vo);
	}

	/**
	 * 녹취 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		qaRecordingErrDAO.deleteQaRecordingErr(vo);
	}

	/**
	 * 녹취 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingErrVO
	 * @return 조회한 녹취 오류
	 * @exception Exception
	 */
	@Override
	public QaRecordingErrVO selectQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		QaRecordingErrVO resultVO = qaRecordingErrDAO.selectQaRecordingErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 녹취 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaRecordingErrList(CmmDefaultVO searchVO) throws Exception {
		return qaRecordingErrDAO.selectQaRecordingErrList(searchVO);
	}

	/**
	 * 녹취 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaRecordingErrListTotCnt(CmmDefaultVO searchVO) {
		return qaRecordingErrDAO.selectQaRecordingErrListTotCnt(searchVO);
	}

}
