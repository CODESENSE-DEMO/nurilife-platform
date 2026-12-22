package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralDaySumService;
import kr.co.nurilife.sfa.ld.service.LdReferralDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdReferralDaySumServiceImpl.java
 * @Description : 소개 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     신미경         최초생성
 * @ 2016.01.23     조은비         CSR-2016-0415 금감원 지적사항 반영
 * @ 2018.05.05     임재현         CSR-2018-0249 불필요 로그 정리
 * @ 2022.04.28     임재현         CSR-2022-0385 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldReferralDaySumService")
public class LdReferralDaySumServiceImpl extends EgovAbstractServiceImpl implements LdReferralDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralDaySumServiceImpl.class);

	/** LdReferralDaySumMapper */
	@Resource(name = "ldReferralDaySumMapper")
	private LdReferralDaySumMapper ldReferralDaySumMapper;

	/**
	 * 소개 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdReferralDaySum(LdReferralDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldReferralDaySumMapper.registLdReferralDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 소개 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdReferralDaySum(LdReferralDaySumVO vo) throws Exception {
		ldReferralDaySumMapper.modifyLdReferralDaySum(vo);
	}

	/**
	 * 소개 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdReferralDaySum(LdReferralDaySumVO vo) throws Exception {
		ldReferralDaySumMapper.removeLdReferralDaySum(vo);
	}

	/**
	 * 소개 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralDaySumVO
	 * @return 조회한 소개 일집계
	 * @exception Exception
	 */
	@Override
	public LdReferralDaySumVO retrieveLdReferralDaySum(LdReferralDaySumVO vo) throws Exception {
		LdReferralDaySumVO resultVO = ldReferralDaySumMapper.retrieveLdReferralDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 소개 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdReferralDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ldReferralDaySumMapper.retrieveLdReferralDaySumList(searchVO);
	}

	/**
	 * 소개 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdReferralDaySumListCnt(CmmDefaultVO searchVO) {
		return ldReferralDaySumMapper.retrieveLdReferralDaySumListCnt(searchVO);
	}

}
