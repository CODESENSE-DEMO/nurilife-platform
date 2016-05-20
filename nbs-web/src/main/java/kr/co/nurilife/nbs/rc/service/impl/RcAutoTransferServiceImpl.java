package kr.co.nurilife.nbs.rc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.rc.service.RcAutoTransferService;
import kr.co.nurilife.nbs.rc.service.RcAutoTransferVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RcAutoTransferServiceImpl.java
 * @Description : 자동이체 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     조은비         최초생성
 * @ 2019.07.13     오지은         CSR-2019-0231 컬럼 추가에 따른 수정
 * @ 2020.01.17     정수진         CSR-2020-0737 개인정보 마스킹 적용
 * @ 2020.05.04     이정민         CSR-2020-0173 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rcAutoTransferService")
public class RcAutoTransferServiceImpl extends EgovAbstractServiceImpl implements RcAutoTransferService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RcAutoTransferServiceImpl.class);

	/** RcAutoTransferMapper */
	@Resource(name = "rcAutoTransferMapper")
	private RcAutoTransferMapper rcAutoTransferMapper;

	/**
	 * 자동이체을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RcAutoTransferVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRcAutoTransfer(RcAutoTransferVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		rcAutoTransferMapper.registRcAutoTransfer(vo);
		return vo.getContNo();
	}

	/**
	 * 자동이체을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RcAutoTransferVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRcAutoTransfer(RcAutoTransferVO vo) throws Exception {
		rcAutoTransferMapper.modifyRcAutoTransfer(vo);
	}

	/**
	 * 자동이체을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RcAutoTransferVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRcAutoTransfer(RcAutoTransferVO vo) throws Exception {
		rcAutoTransferMapper.removeRcAutoTransfer(vo);
	}

	/**
	 * 자동이체을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcAutoTransferVO
	 * @return 조회한 자동이체
	 * @exception Exception
	 */
	@Override
	public RcAutoTransferVO retrieveRcAutoTransfer(RcAutoTransferVO vo) throws Exception {
		RcAutoTransferVO resultVO = rcAutoTransferMapper.retrieveRcAutoTransfer(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자동이체 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRcAutoTransferList(CmmDefaultVO searchVO) throws Exception {
		return rcAutoTransferMapper.retrieveRcAutoTransferList(searchVO);
	}

	/**
	 * 자동이체 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRcAutoTransferListCnt(CmmDefaultVO searchVO) {
		return rcAutoTransferMapper.retrieveRcAutoTransferListCnt(searchVO);
	}

}
