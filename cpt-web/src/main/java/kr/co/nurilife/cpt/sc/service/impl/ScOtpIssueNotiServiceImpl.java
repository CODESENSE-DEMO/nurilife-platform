package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueNotiService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScOtpIssueNotiServiceImpl.java
 * @Description : 인증번호발급 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     장혜린         최초생성
 * @ 2019.07.22     강민호         CSR-2019-0008 성능 개선(인덱스 힌트 추가)
 * @ 2022.11.17     오지은         CSR-2022-0661 컬럼 추가에 따른 수정
 * @ 2023.03.15     윤태식         CSR-2023-0796 개인정보 마스킹 적용
 * @ 2024.09.13     서준호         CSR-2024-0236 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scOtpIssueNotiService")
public class ScOtpIssueNotiServiceImpl extends EgovAbstractServiceImpl implements ScOtpIssueNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueNotiServiceImpl.class);

	/** ScOtpIssueNotiMapper */
	@Resource(name = "scOtpIssueNotiMapper")
	private ScOtpIssueNotiMapper scOtpIssueNotiMapper;

	/**
	 * 인증번호발급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scOtpIssueNotiMapper.registScOtpIssueNoti(vo);
		return vo.getOtpNo();
	}

	/**
	 * 인증번호발급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception {
		scOtpIssueNotiMapper.modifyScOtpIssueNoti(vo);
	}

	/**
	 * 인증번호발급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception {
		scOtpIssueNotiMapper.removeScOtpIssueNoti(vo);
	}

	/**
	 * 인증번호발급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueNotiVO
	 * @return 조회한 인증번호발급 통지
	 * @exception Exception
	 */
	@Override
	public ScOtpIssueNotiVO retrieveScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception {
		ScOtpIssueNotiVO resultVO = scOtpIssueNotiMapper.retrieveScOtpIssueNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인증번호발급 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScOtpIssueNotiList(CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueNotiMapper.retrieveScOtpIssueNotiList(searchVO);
	}

	/**
	 * 인증번호발급 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScOtpIssueNotiListCnt(CmmDefaultVO searchVO) {
		return scOtpIssueNotiMapper.retrieveScOtpIssueNotiListCnt(searchVO);
	}

}
