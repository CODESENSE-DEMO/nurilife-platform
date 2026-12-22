package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralHistService;
import kr.co.nurilife.sfa.ld.service.LdReferralHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdReferralHistServiceImpl.java
 * @Description : 소개 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     장혜린         최초생성
 * @ 2022.12.27     박지영         CSR-2022-0797 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldReferralHistService")
public class LdReferralHistServiceImpl extends EgovAbstractServiceImpl implements LdReferralHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralHistServiceImpl.class);

	/** LdReferralHistMapper */
	@Resource(name = "ldReferralHistMapper")
	private LdReferralHistMapper ldReferralHistMapper;

	/**
	 * 소개 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdReferralHist(LdReferralHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldReferralHistMapper.registLdReferralHist(vo);
		return vo.getReferNo();
	}

	/**
	 * 소개 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdReferralHist(LdReferralHistVO vo) throws Exception {
		ldReferralHistMapper.modifyLdReferralHist(vo);
	}

	/**
	 * 소개 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdReferralHist(LdReferralHistVO vo) throws Exception {
		ldReferralHistMapper.removeLdReferralHist(vo);
	}

	/**
	 * 소개 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralHistVO
	 * @return 조회한 소개 변경이력
	 * @exception Exception
	 */
	@Override
	public LdReferralHistVO retrieveLdReferralHist(LdReferralHistVO vo) throws Exception {
		LdReferralHistVO resultVO = ldReferralHistMapper.retrieveLdReferralHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 소개 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdReferralHistList(CmmDefaultVO searchVO) throws Exception {
		return ldReferralHistMapper.retrieveLdReferralHistList(searchVO);
	}

	/**
	 * 소개 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdReferralHistListCnt(CmmDefaultVO searchVO) {
		return ldReferralHistMapper.retrieveLdReferralHistListCnt(searchVO);
	}

}
