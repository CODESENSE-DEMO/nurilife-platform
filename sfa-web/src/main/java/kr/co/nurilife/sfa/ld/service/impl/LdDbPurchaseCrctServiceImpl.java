package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseCrctService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdDbPurchaseCrctServiceImpl.java
 * @Description : DB구매 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     서준호         최초생성
 * @ 2017.01.13     오지은         CSR-2017-0841 페이징 오류 수정
 * @ 2018.06.13     임재현         CSR-2018-0635 신규 상품 대응
 * @ 2022.06.15     정수진         CSR-2022-0169 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldDbPurchaseCrctService")
public class LdDbPurchaseCrctServiceImpl extends EgovAbstractServiceImpl implements LdDbPurchaseCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseCrctServiceImpl.class);

	/** LdDbPurchaseCrctMapper */
	@Resource(name = "ldDbPurchaseCrctMapper")
	private LdDbPurchaseCrctMapper ldDbPurchaseCrctMapper;

	/**
	 * DB구매 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldDbPurchaseCrctMapper.registLdDbPurchaseCrct(vo);
		return vo.getPurchaseNo();
	}

	/**
	 * DB구매 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception {
		ldDbPurchaseCrctMapper.modifyLdDbPurchaseCrct(vo);
	}

	/**
	 * DB구매 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception {
		ldDbPurchaseCrctMapper.removeLdDbPurchaseCrct(vo);
	}

	/**
	 * DB구매 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return 조회한 DB구매 정정
	 * @exception Exception
	 */
	@Override
	public LdDbPurchaseCrctVO retrieveLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception {
		LdDbPurchaseCrctVO resultVO = ldDbPurchaseCrctMapper.retrieveLdDbPurchaseCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * DB구매 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdDbPurchaseCrctList(CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseCrctMapper.retrieveLdDbPurchaseCrctList(searchVO);
	}

	/**
	 * DB구매 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdDbPurchaseCrctListCnt(CmmDefaultVO searchVO) {
		return ldDbPurchaseCrctMapper.retrieveLdDbPurchaseCrctListCnt(searchVO);
	}

}
