package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaSurrenderService;
import kr.co.nurilife.nbs.pa.service.PaSurrenderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaSurrenderServiceImpl.java
 * @Description : 해약 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.28     강민호         최초생성
 * @ 2020.06.12     최동욱         CSR-2020-0684 불필요 로그 정리
 * @ 2021.12.26     이정민         CSR-2021-0640 예외처리 보완
 * @ 2024.07.20     한승우         CSR-2024-0089 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paSurrenderService")
public class PaSurrenderServiceImpl extends EgovAbstractServiceImpl implements PaSurrenderService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaSurrenderServiceImpl.class);

	/** PaSurrenderMapper */
	@Resource(name = "paSurrenderMapper")
	private PaSurrenderMapper paSurrenderMapper;

	/**
	 * 해약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaSurrenderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaSurrender(PaSurrenderVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paSurrenderMapper.registPaSurrender(vo);
		return vo.getContNo();
	}

	/**
	 * 해약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaSurrenderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaSurrender(PaSurrenderVO vo) throws Exception {
		paSurrenderMapper.modifyPaSurrender(vo);
	}

	/**
	 * 해약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaSurrenderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaSurrender(PaSurrenderVO vo) throws Exception {
		paSurrenderMapper.removePaSurrender(vo);
	}

	/**
	 * 해약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaSurrenderVO
	 * @return 조회한 해약
	 * @exception Exception
	 */
	@Override
	public PaSurrenderVO retrievePaSurrender(PaSurrenderVO vo) throws Exception {
		PaSurrenderVO resultVO = paSurrenderMapper.retrievePaSurrender(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaSurrenderList(CmmDefaultVO searchVO) throws Exception {
		return paSurrenderMapper.retrievePaSurrenderList(searchVO);
	}

	/**
	 * 해약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaSurrenderListCnt(CmmDefaultVO searchVO) {
		return paSurrenderMapper.retrievePaSurrenderListCnt(searchVO);
	}

}
