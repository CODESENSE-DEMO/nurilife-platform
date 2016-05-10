package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaEndorseService;
import kr.co.nurilife.nbs.pa.service.PaEndorseVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaEndorseServiceImpl.java
 * @Description : 배서 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     김성훈         최초생성
 * @ 2024.10.06     박지영         CSR-2024-0745 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paEndorseService")
public class PaEndorseServiceImpl extends EgovAbstractServiceImpl implements PaEndorseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaEndorseServiceImpl.class);

	/** PaEndorseMapper */
	@Resource(name = "paEndorseMapper")
	private PaEndorseMapper paEndorseMapper;

	/**
	 * 배서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaEndorseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaEndorse(PaEndorseVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paEndorseMapper.registPaEndorse(vo);
		return vo.getContNo();
	}

	/**
	 * 배서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaEndorseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaEndorse(PaEndorseVO vo) throws Exception {
		paEndorseMapper.modifyPaEndorse(vo);
	}

	/**
	 * 배서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaEndorseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaEndorse(PaEndorseVO vo) throws Exception {
		paEndorseMapper.removePaEndorse(vo);
	}

	/**
	 * 배서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaEndorseVO
	 * @return 조회한 배서
	 * @exception Exception
	 */
	@Override
	public PaEndorseVO retrievePaEndorse(PaEndorseVO vo) throws Exception {
		PaEndorseVO resultVO = paEndorseMapper.retrievePaEndorse(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배서 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaEndorseList(CmmDefaultVO searchVO) throws Exception {
		return paEndorseMapper.retrievePaEndorseList(searchVO);
	}

	/**
	 * 배서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배서 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaEndorseListCnt(CmmDefaultVO searchVO) {
		return paEndorseMapper.retrievePaEndorseListCnt(searchVO);
	}

}
