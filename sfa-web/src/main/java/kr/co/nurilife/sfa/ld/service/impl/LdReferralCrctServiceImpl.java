package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralCrctService;
import kr.co.nurilife.sfa.ld.service.LdReferralCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdReferralCrctServiceImpl.java
 * @Description : 소개 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldReferralCrctService")
public class LdReferralCrctServiceImpl extends EgovAbstractServiceImpl implements LdReferralCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralCrctServiceImpl.class);

	/** LdReferralCrctMapper */
	@Resource(name = "ldReferralCrctMapper")
	private LdReferralCrctMapper ldReferralCrctMapper;

	/**
	 * 소개 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdReferralCrct(LdReferralCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldReferralCrctMapper.registLdReferralCrct(vo);
		return vo.getReferNo();
	}

	/**
	 * 소개 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdReferralCrct(LdReferralCrctVO vo) throws Exception {
		ldReferralCrctMapper.modifyLdReferralCrct(vo);
	}

	/**
	 * 소개 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdReferralCrct(LdReferralCrctVO vo) throws Exception {
		ldReferralCrctMapper.removeLdReferralCrct(vo);
	}

	/**
	 * 소개 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralCrctVO
	 * @return 조회한 소개 정정
	 * @exception Exception
	 */
	@Override
	public LdReferralCrctVO retrieveLdReferralCrct(LdReferralCrctVO vo) throws Exception {
		LdReferralCrctVO resultVO = ldReferralCrctMapper.retrieveLdReferralCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 소개 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdReferralCrctList(CmmDefaultVO searchVO) throws Exception {
		return ldReferralCrctMapper.retrieveLdReferralCrctList(searchVO);
	}

	/**
	 * 소개 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdReferralCrctListCnt(CmmDefaultVO searchVO) {
		return ldReferralCrctMapper.retrieveLdReferralCrctListCnt(searchVO);
	}

}
