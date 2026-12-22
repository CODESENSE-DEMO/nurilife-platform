package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeDaySumService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbTermsAgreeDaySumServiceImpl.java
 * @Description : 약관동의 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     정수진         최초생성
 * @ 2020.12.02     임재현         CSR-2020-0795 컬럼 추가에 따른 수정
 * @ 2021.02.15     권혁진         CSR-2021-0375 페이징 오류 수정
 * @ 2024.08.03     이정민         CSR-2024-0226 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbTermsAgreeDaySumService")
public class MbTermsAgreeDaySumServiceImpl extends EgovAbstractServiceImpl implements MbTermsAgreeDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeDaySumServiceImpl.class);

	/** MbTermsAgreeDaySumMapper */
	@Resource(name = "mbTermsAgreeDaySumMapper")
	private MbTermsAgreeDaySumMapper mbTermsAgreeDaySumMapper;

	/**
	 * 약관동의 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbTermsAgreeDaySumMapper.registMbTermsAgreeDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 약관동의 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception {
		mbTermsAgreeDaySumMapper.modifyMbTermsAgreeDaySum(vo);
	}

	/**
	 * 약관동의 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception {
		mbTermsAgreeDaySumMapper.removeMbTermsAgreeDaySum(vo);
	}

	/**
	 * 약관동의 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return 조회한 약관동의 일집계
	 * @exception Exception
	 */
	@Override
	public MbTermsAgreeDaySumVO retrieveMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception {
		MbTermsAgreeDaySumVO resultVO = mbTermsAgreeDaySumMapper.retrieveMbTermsAgreeDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 약관동의 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbTermsAgreeDaySumList(CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeDaySumMapper.retrieveMbTermsAgreeDaySumList(searchVO);
	}

	/**
	 * 약관동의 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbTermsAgreeDaySumListCnt(CmmDefaultVO searchVO) {
		return mbTermsAgreeDaySumMapper.retrieveMbTermsAgreeDaySumListCnt(searchVO);
	}

}
