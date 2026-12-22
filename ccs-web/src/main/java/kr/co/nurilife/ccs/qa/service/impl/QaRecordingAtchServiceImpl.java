package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingAtchService;
import kr.co.nurilife.ccs.qa.service.QaRecordingAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : QaRecordingAtchServiceImpl.java
 * @Description : 녹취 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     이정민         최초생성
 * @ 2014.11.01     황보람         CSR-2014-0693 정렬순서 변경
 * @ 2015.03.10     박지영         CSR-2015-0180 금감원 지적사항 반영
 * @ 2015.05.14     조은비         CSR-2015-0652 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaRecordingAtchService")
public class QaRecordingAtchServiceImpl extends EgovAbstractServiceImpl implements QaRecordingAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingAtchServiceImpl.class);

	/** QaRecordingAtchDAO */
	@Resource(name = "qaRecordingAtchDAO")
	private QaRecordingAtchDAO qaRecordingAtchDAO;

	/**
	 * 녹취 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		qaRecordingAtchDAO.insertQaRecordingAtch(vo);
		return vo.getRecordNo();
	}

	/**
	 * 녹취 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		qaRecordingAtchDAO.updateQaRecordingAtch(vo);
	}

	/**
	 * 녹취 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		qaRecordingAtchDAO.deleteQaRecordingAtch(vo);
	}

	/**
	 * 녹취 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingAtchVO
	 * @return 조회한 녹취 첨부
	 * @exception Exception
	 */
	@Override
	public QaRecordingAtchVO selectQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		QaRecordingAtchVO resultVO = qaRecordingAtchDAO.selectQaRecordingAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 녹취 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectQaRecordingAtchList(CmmDefaultVO searchVO) throws Exception {
		return qaRecordingAtchDAO.selectQaRecordingAtchList(searchVO);
	}

	/**
	 * 녹취 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectQaRecordingAtchListTotCnt(CmmDefaultVO searchVO) {
		return qaRecordingAtchDAO.selectQaRecordingAtchListTotCnt(searchVO);
	}

}
