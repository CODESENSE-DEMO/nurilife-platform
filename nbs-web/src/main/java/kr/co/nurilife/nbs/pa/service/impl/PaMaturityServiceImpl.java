package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaMaturityService;
import kr.co.nurilife.nbs.pa.service.PaMaturityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaMaturityServiceImpl.java
 * @Description : 만기 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     최동욱         최초생성
 * @ 2020.03.02     강민호         CSR-2020-0859 성능 개선(인덱스 힌트 추가)
 * @ 2020.04.18     강민호         CSR-2020-0668 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paMaturityService")
public class PaMaturityServiceImpl extends EgovAbstractServiceImpl implements PaMaturityService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaMaturityServiceImpl.class);

	/** PaMaturityMapper */
	@Resource(name = "paMaturityMapper")
	private PaMaturityMapper paMaturityMapper;

	/**
	 * 만기을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaMaturityVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaMaturity(PaMaturityVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paMaturityMapper.registPaMaturity(vo);
		return vo.getContNo();
	}

	/**
	 * 만기을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaMaturityVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaMaturity(PaMaturityVO vo) throws Exception {
		paMaturityMapper.modifyPaMaturity(vo);
	}

	/**
	 * 만기을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaMaturityVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaMaturity(PaMaturityVO vo) throws Exception {
		paMaturityMapper.removePaMaturity(vo);
	}

	/**
	 * 만기을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaMaturityVO
	 * @return 조회한 만기
	 * @exception Exception
	 */
	@Override
	public PaMaturityVO retrievePaMaturity(PaMaturityVO vo) throws Exception {
		PaMaturityVO resultVO = paMaturityMapper.retrievePaMaturity(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 만기 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 만기 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaMaturityList(CmmDefaultVO searchVO) throws Exception {
		return paMaturityMapper.retrievePaMaturityList(searchVO);
	}

	/**
	 * 만기 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 만기 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaMaturityListCnt(CmmDefaultVO searchVO) {
		return paMaturityMapper.retrievePaMaturityListCnt(searchVO);
	}

}
