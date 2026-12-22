package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueErrService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScOtpIssueErrServiceImpl.java
 * @Description : 인증번호발급 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     서준호         최초생성
 * @ 2022.01.18     신미경         CSR-2022-0862 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scOtpIssueErrService")
public class ScOtpIssueErrServiceImpl extends EgovAbstractServiceImpl implements ScOtpIssueErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueErrServiceImpl.class);

	/** ScOtpIssueErrMapper */
	@Resource(name = "scOtpIssueErrMapper")
	private ScOtpIssueErrMapper scOtpIssueErrMapper;

	/**
	 * 인증번호발급 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scOtpIssueErrMapper.registScOtpIssueErr(vo);
		return vo.getOtpNo();
	}

	/**
	 * 인증번호발급 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception {
		scOtpIssueErrMapper.modifyScOtpIssueErr(vo);
	}

	/**
	 * 인증번호발급 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception {
		scOtpIssueErrMapper.removeScOtpIssueErr(vo);
	}

	/**
	 * 인증번호발급 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueErrVO
	 * @return 조회한 인증번호발급 오류
	 * @exception Exception
	 */
	@Override
	public ScOtpIssueErrVO retrieveScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception {
		ScOtpIssueErrVO resultVO = scOtpIssueErrMapper.retrieveScOtpIssueErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인증번호발급 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScOtpIssueErrList(CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueErrMapper.retrieveScOtpIssueErrList(searchVO);
	}

	/**
	 * 인증번호발급 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScOtpIssueErrListCnt(CmmDefaultVO searchVO) {
		return scOtpIssueErrMapper.retrieveScOtpIssueErrListCnt(searchVO);
	}

}
