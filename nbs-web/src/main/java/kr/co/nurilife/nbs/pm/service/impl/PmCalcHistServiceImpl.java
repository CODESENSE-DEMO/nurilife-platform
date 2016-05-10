package kr.co.nurilife.nbs.pm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pm.service.PmCalcHistService;
import kr.co.nurilife.nbs.pm.service.PmCalcHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PmCalcHistServiceImpl.java
 * @Description : 보험료계산이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     임재현         최초생성
 * @ 2017.09.15     최동욱         CSR-2017-0202 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pmCalcHistService")
public class PmCalcHistServiceImpl extends EgovAbstractServiceImpl implements PmCalcHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PmCalcHistServiceImpl.class);

	/** PmCalcHistMapper */
	@Resource(name = "pmCalcHistMapper")
	private PmCalcHistMapper pmCalcHistMapper;

	/**
	 * 보험료계산이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PmCalcHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPmCalcHist(PmCalcHistVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pmCalcHistMapper.registPmCalcHist(vo);
		return vo.getCalcSeq();
	}

	/**
	 * 보험료계산이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PmCalcHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPmCalcHist(PmCalcHistVO vo) throws Exception {
		pmCalcHistMapper.modifyPmCalcHist(vo);
	}

	/**
	 * 보험료계산이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PmCalcHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePmCalcHist(PmCalcHistVO vo) throws Exception {
		pmCalcHistMapper.removePmCalcHist(vo);
	}

	/**
	 * 보험료계산이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PmCalcHistVO
	 * @return 조회한 보험료계산이력
	 * @exception Exception
	 */
	@Override
	public PmCalcHistVO retrievePmCalcHist(PmCalcHistVO vo) throws Exception {
		PmCalcHistVO resultVO = pmCalcHistMapper.retrievePmCalcHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험료계산이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료계산이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePmCalcHistList(CmmDefaultVO searchVO) throws Exception {
		return pmCalcHistMapper.retrievePmCalcHistList(searchVO);
	}

	/**
	 * 보험료계산이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료계산이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePmCalcHistListCnt(CmmDefaultVO searchVO) {
		return pmCalcHistMapper.retrievePmCalcHistListCnt(searchVO);
	}

}
