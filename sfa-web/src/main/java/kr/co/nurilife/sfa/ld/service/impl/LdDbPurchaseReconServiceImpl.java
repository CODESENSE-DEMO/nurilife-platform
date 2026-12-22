package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseReconService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdDbPurchaseReconServiceImpl.java
 * @Description : DB구매 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     한승우         최초생성
 * @ 2016.09.23     박지영         CSR-2016-0500 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldDbPurchaseReconService")
public class LdDbPurchaseReconServiceImpl extends EgovAbstractServiceImpl implements LdDbPurchaseReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseReconServiceImpl.class);

	/** LdDbPurchaseReconMapper */
	@Resource(name = "ldDbPurchaseReconMapper")
	private LdDbPurchaseReconMapper ldDbPurchaseReconMapper;

	/**
	 * DB구매 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldDbPurchaseReconMapper.registLdDbPurchaseRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * DB구매 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception {
		ldDbPurchaseReconMapper.modifyLdDbPurchaseRecon(vo);
	}

	/**
	 * DB구매 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception {
		ldDbPurchaseReconMapper.removeLdDbPurchaseRecon(vo);
	}

	/**
	 * DB구매 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseReconVO
	 * @return 조회한 DB구매 대사
	 * @exception Exception
	 */
	@Override
	public LdDbPurchaseReconVO retrieveLdDbPurchaseRecon(LdDbPurchaseReconVO vo) throws Exception {
		LdDbPurchaseReconVO resultVO = ldDbPurchaseReconMapper.retrieveLdDbPurchaseRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * DB구매 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdDbPurchaseReconList(CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseReconMapper.retrieveLdDbPurchaseReconList(searchVO);
	}

	/**
	 * DB구매 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdDbPurchaseReconListCnt(CmmDefaultVO searchVO) {
		return ldDbPurchaseReconMapper.retrieveLdDbPurchaseReconListCnt(searchVO);
	}

}
