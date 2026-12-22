package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseAprvService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdDbPurchaseAprvServiceImpl.java
 * @Description : DB구매 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     임재현         최초생성
 * @ 2022.01.11     강민호         CSR-2022-0459 권한 체크 추가
 * @ 2023.04.12     장혜린         CSR-2023-0464 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldDbPurchaseAprvService")
public class LdDbPurchaseAprvServiceImpl extends EgovAbstractServiceImpl implements LdDbPurchaseAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseAprvServiceImpl.class);

	/** LdDbPurchaseAprvMapper */
	@Resource(name = "ldDbPurchaseAprvMapper")
	private LdDbPurchaseAprvMapper ldDbPurchaseAprvMapper;

	/**
	 * DB구매 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldDbPurchaseAprvMapper.registLdDbPurchaseAprv(vo);
		return vo.getPurchaseNo();
	}

	/**
	 * DB구매 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception {
		ldDbPurchaseAprvMapper.modifyLdDbPurchaseAprv(vo);
	}

	/**
	 * DB구매 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception {
		ldDbPurchaseAprvMapper.removeLdDbPurchaseAprv(vo);
	}

	/**
	 * DB구매 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return 조회한 DB구매 결재
	 * @exception Exception
	 */
	@Override
	public LdDbPurchaseAprvVO retrieveLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception {
		LdDbPurchaseAprvVO resultVO = ldDbPurchaseAprvMapper.retrieveLdDbPurchaseAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * DB구매 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdDbPurchaseAprvList(CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseAprvMapper.retrieveLdDbPurchaseAprvList(searchVO);
	}

	/**
	 * DB구매 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdDbPurchaseAprvListCnt(CmmDefaultVO searchVO) {
		return ldDbPurchaseAprvMapper.retrieveLdDbPurchaseAprvListCnt(searchVO);
	}

}
