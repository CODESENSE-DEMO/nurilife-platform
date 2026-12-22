package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmSmsErrService;
import kr.co.nurilife.ccs.sm.service.SmSmsErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SmSmsErrServiceImpl.java
 * @Description : 문자발송 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smSmsErrService")
public class SmSmsErrServiceImpl extends EgovAbstractServiceImpl implements SmSmsErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsErrServiceImpl.class);

	/** SmSmsErrDAO */
	@Resource(name = "smSmsErrDAO")
	private SmSmsErrDAO smSmsErrDAO;

	/**
	 * 문자발송 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmSmsErr(SmSmsErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		smSmsErrDAO.insertSmSmsErr(vo);
		return vo.getSmsNo();
	}

	/**
	 * 문자발송 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmSmsErr(SmSmsErrVO vo) throws Exception {
		smSmsErrDAO.updateSmSmsErr(vo);
	}

	/**
	 * 문자발송 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmSmsErr(SmSmsErrVO vo) throws Exception {
		smSmsErrDAO.deleteSmSmsErr(vo);
	}

	/**
	 * 문자발송 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsErrVO
	 * @return 조회한 문자발송 오류
	 * @exception Exception
	 */
	@Override
	public SmSmsErrVO selectSmSmsErr(SmSmsErrVO vo) throws Exception {
		SmSmsErrVO resultVO = smSmsErrDAO.selectSmSmsErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 문자발송 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmSmsErrList(CmmDefaultVO searchVO) throws Exception {
		return smSmsErrDAO.selectSmSmsErrList(searchVO);
	}

	/**
	 * 문자발송 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmSmsErrListTotCnt(CmmDefaultVO searchVO) {
		return smSmsErrDAO.selectSmSmsErrListTotCnt(searchVO);
	}

}
