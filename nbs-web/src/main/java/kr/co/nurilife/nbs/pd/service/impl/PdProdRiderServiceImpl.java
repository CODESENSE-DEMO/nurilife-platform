package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pd.service.PdProdRiderService;
import kr.co.nurilife.nbs.pd.service.PdProdRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PdProdRiderServiceImpl.java
 * @Description : 상품특약매핑 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     서준호         최초생성
 * @ 2013.05.02     오지은         CSR-2013-0483 성능 개선(인덱스 힌트 추가)
 * @ 2014.12.15     강민호         CSR-2014-0527 조회조건 추가
 * @ 2022.12.19     한승우         CSR-2022-0892 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pdProdRiderService")
public class PdProdRiderServiceImpl extends EgovAbstractServiceImpl implements PdProdRiderService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdProdRiderServiceImpl.class);

	/** PdProdRiderDAO */
	@Resource(name = "pdProdRiderDAO")
	private PdProdRiderDAO pdProdRiderDAO;

	/**
	 * 상품특약매핑을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdProdRiderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertPdProdRider(PdProdRiderVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pdProdRiderDAO.insertPdProdRider(vo);
		return vo.getProdCd();
	}

	/**
	 * 상품특약매핑을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdProdRiderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updatePdProdRider(PdProdRiderVO vo) throws Exception {
		pdProdRiderDAO.updatePdProdRider(vo);
	}

	/**
	 * 상품특약매핑을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdProdRiderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deletePdProdRider(PdProdRiderVO vo) throws Exception {
		pdProdRiderDAO.deletePdProdRider(vo);
	}

	/**
	 * 상품특약매핑을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProdRiderVO
	 * @return 조회한 상품특약매핑
	 * @exception Exception
	 */
	@Override
	public PdProdRiderVO selectPdProdRider(PdProdRiderVO vo) throws Exception {
		PdProdRiderVO resultVO = pdProdRiderDAO.selectPdProdRider(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상품특약매핑 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품특약매핑 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectPdProdRiderList(CmmDefaultVO searchVO) throws Exception {
		return pdProdRiderDAO.selectPdProdRiderList(searchVO);
	}

	/**
	 * 상품특약매핑 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품특약매핑 총 갯수
	 * @exception
	 */
	@Override
	public int selectPdProdRiderListTotCnt(CmmDefaultVO searchVO) {
		return pdProdRiderDAO.selectPdProdRiderListTotCnt(searchVO);
	}

}
