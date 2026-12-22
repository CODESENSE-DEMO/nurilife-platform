package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueDaySumService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScOtpIssueDaySumServiceImpl.java
 * @Description : 인증번호발급 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     장혜린         최초생성
 * @ 2021.07.24     서준호         CSR-2021-0280 페이징 오류 수정
 * @ 2023.03.17     권혁진         CSR-2023-0672 조회조건 추가
 * @ 2023.07.13     신미경         CSR-2023-0761 상품 개정 반영
 * @ 2024.03.24     장혜린         CSR-2024-0098 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scOtpIssueDaySumService")
public class ScOtpIssueDaySumServiceImpl extends EgovAbstractServiceImpl implements ScOtpIssueDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueDaySumServiceImpl.class);

	/** ScOtpIssueDaySumMapper */
	@Resource(name = "scOtpIssueDaySumMapper")
	private ScOtpIssueDaySumMapper scOtpIssueDaySumMapper;

	/**
	 * 인증번호발급 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scOtpIssueDaySumMapper.registScOtpIssueDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 인증번호발급 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception {
		scOtpIssueDaySumMapper.modifyScOtpIssueDaySum(vo);
	}

	/**
	 * 인증번호발급 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception {
		scOtpIssueDaySumMapper.removeScOtpIssueDaySum(vo);
	}

	/**
	 * 인증번호발급 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueDaySumVO
	 * @return 조회한 인증번호발급 일집계
	 * @exception Exception
	 */
	@Override
	public ScOtpIssueDaySumVO retrieveScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception {
		ScOtpIssueDaySumVO resultVO = scOtpIssueDaySumMapper.retrieveScOtpIssueDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인증번호발급 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScOtpIssueDaySumList(CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueDaySumMapper.retrieveScOtpIssueDaySumList(searchVO);
	}

	/**
	 * 인증번호발급 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScOtpIssueDaySumListCnt(CmmDefaultVO searchVO) {
		return scOtpIssueDaySumMapper.retrieveScOtpIssueDaySumListCnt(searchVO);
	}

}
