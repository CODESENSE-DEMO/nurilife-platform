package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadDtlService;
import kr.co.nurilife.sfa.ld.service.LdLeadDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdLeadDtlServiceImpl.java
 * @Description : 가망고객 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     강민호         최초생성
 * @ 2016.04.11     신미경         CSR-2016-0075 상품 개정 반영
 * @ 2018.12.13     박지영         CSR-2018-0305 개인정보 마스킹 적용
 * @ 2024.10.12     정수진         CSR-2024-0349 상품 개정 반영
 * @ 2024.10.21     장혜린         CSR-2024-0216 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldLeadDtlService")
public class LdLeadDtlServiceImpl extends EgovAbstractServiceImpl implements LdLeadDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadDtlServiceImpl.class);

	/** LdLeadDtlMapper */
	@Resource(name = "ldLeadDtlMapper")
	private LdLeadDtlMapper ldLeadDtlMapper;

	/**
	 * 가망고객 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdLeadDtl(LdLeadDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldLeadDtlMapper.registLdLeadDtl(vo);
		return vo.getLeadNo();
	}

	/**
	 * 가망고객 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdLeadDtl(LdLeadDtlVO vo) throws Exception {
		ldLeadDtlMapper.modifyLdLeadDtl(vo);
	}

	/**
	 * 가망고객 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdLeadDtl(LdLeadDtlVO vo) throws Exception {
		ldLeadDtlMapper.removeLdLeadDtl(vo);
	}

	/**
	 * 가망고객 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadDtlVO
	 * @return 조회한 가망고객 상세
	 * @exception Exception
	 */
	@Override
	public LdLeadDtlVO retrieveLdLeadDtl(LdLeadDtlVO vo) throws Exception {
		LdLeadDtlVO resultVO = ldLeadDtlMapper.retrieveLdLeadDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가망고객 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdLeadDtlList(CmmDefaultVO searchVO) throws Exception {
		return ldLeadDtlMapper.retrieveLdLeadDtlList(searchVO);
	}

	/**
	 * 가망고객 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdLeadDtlListCnt(CmmDefaultVO searchVO) {
		return ldLeadDtlMapper.retrieveLdLeadDtlListCnt(searchVO);
	}

}
