package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralNotiService;
import kr.co.nurilife.sfa.ld.service.LdReferralNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdReferralNotiServiceImpl.java
 * @Description : 소개 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     황보람         최초생성
 * @ 2018.12.15     한승우         CSR-2018-0073 검색조건 기본값 변경
 * @ 2020.08.15     김성훈         CSR-2020-0310 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldReferralNotiService")
public class LdReferralNotiServiceImpl extends EgovAbstractServiceImpl implements LdReferralNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralNotiServiceImpl.class);

	/** LdReferralNotiMapper */
	@Resource(name = "ldReferralNotiMapper")
	private LdReferralNotiMapper ldReferralNotiMapper;

	/**
	 * 소개 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdReferralNoti(LdReferralNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldReferralNotiMapper.registLdReferralNoti(vo);
		return vo.getReferNo();
	}

	/**
	 * 소개 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdReferralNoti(LdReferralNotiVO vo) throws Exception {
		ldReferralNotiMapper.modifyLdReferralNoti(vo);
	}

	/**
	 * 소개 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdReferralNoti(LdReferralNotiVO vo) throws Exception {
		ldReferralNotiMapper.removeLdReferralNoti(vo);
	}

	/**
	 * 소개 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralNotiVO
	 * @return 조회한 소개 통지
	 * @exception Exception
	 */
	@Override
	public LdReferralNotiVO retrieveLdReferralNoti(LdReferralNotiVO vo) throws Exception {
		LdReferralNotiVO resultVO = ldReferralNotiMapper.retrieveLdReferralNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 소개 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdReferralNotiList(CmmDefaultVO searchVO) throws Exception {
		return ldReferralNotiMapper.retrieveLdReferralNotiList(searchVO);
	}

	/**
	 * 소개 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdReferralNotiListCnt(CmmDefaultVO searchVO) {
		return ldReferralNotiMapper.retrieveLdReferralNotiListCnt(searchVO);
	}

}
