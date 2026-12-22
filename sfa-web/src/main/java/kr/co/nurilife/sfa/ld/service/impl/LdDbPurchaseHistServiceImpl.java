package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseHistService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdDbPurchaseHistServiceImpl.java
 * @Description : DB구매 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     황보람         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldDbPurchaseHistService")
public class LdDbPurchaseHistServiceImpl extends EgovAbstractServiceImpl implements LdDbPurchaseHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseHistServiceImpl.class);

	/** LdDbPurchaseHistMapper */
	@Resource(name = "ldDbPurchaseHistMapper")
	private LdDbPurchaseHistMapper ldDbPurchaseHistMapper;

	/**
	 * DB구매 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldDbPurchaseHistMapper.registLdDbPurchaseHist(vo);
		return vo.getPurchaseNo();
	}

	/**
	 * DB구매 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception {
		ldDbPurchaseHistMapper.modifyLdDbPurchaseHist(vo);
	}

	/**
	 * DB구매 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception {
		ldDbPurchaseHistMapper.removeLdDbPurchaseHist(vo);
	}

	/**
	 * DB구매 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseHistVO
	 * @return 조회한 DB구매 변경이력
	 * @exception Exception
	 */
	@Override
	public LdDbPurchaseHistVO retrieveLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception {
		LdDbPurchaseHistVO resultVO = ldDbPurchaseHistMapper.retrieveLdDbPurchaseHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * DB구매 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdDbPurchaseHistList(CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseHistMapper.retrieveLdDbPurchaseHistList(searchVO);
	}

	/**
	 * DB구매 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdDbPurchaseHistListCnt(CmmDefaultVO searchVO) {
		return ldDbPurchaseHistMapper.retrieveLdDbPurchaseHistListCnt(searchVO);
	}

}
