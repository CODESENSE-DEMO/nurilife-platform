package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueHistService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScOtpIssueHistServiceImpl.java
 * @Description : 인증번호발급 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     정수진         최초생성
 * @ 2019.04.23     강민호         CSR-2019-0168 검색조건 기본값 변경
 * @ 2019.08.20     이정민         CSR-2019-0758 컬럼 추가에 따른 수정
 * @ 2024.06.19     장혜린         CSR-2024-0585 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scOtpIssueHistService")
public class ScOtpIssueHistServiceImpl extends EgovAbstractServiceImpl implements ScOtpIssueHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueHistServiceImpl.class);

	/** ScOtpIssueHistMapper */
	@Resource(name = "scOtpIssueHistMapper")
	private ScOtpIssueHistMapper scOtpIssueHistMapper;

	/**
	 * 인증번호발급 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scOtpIssueHistMapper.registScOtpIssueHist(vo);
		return vo.getOtpNo();
	}

	/**
	 * 인증번호발급 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception {
		scOtpIssueHistMapper.modifyScOtpIssueHist(vo);
	}

	/**
	 * 인증번호발급 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception {
		scOtpIssueHistMapper.removeScOtpIssueHist(vo);
	}

	/**
	 * 인증번호발급 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueHistVO
	 * @return 조회한 인증번호발급 변경이력
	 * @exception Exception
	 */
	@Override
	public ScOtpIssueHistVO retrieveScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception {
		ScOtpIssueHistVO resultVO = scOtpIssueHistMapper.retrieveScOtpIssueHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인증번호발급 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScOtpIssueHistList(CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueHistMapper.retrieveScOtpIssueHistList(searchVO);
	}

	/**
	 * 인증번호발급 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScOtpIssueHistListCnt(CmmDefaultVO searchVO) {
		return scOtpIssueHistMapper.retrieveScOtpIssueHistListCnt(searchVO);
	}

}
