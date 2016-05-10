package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaLapseService;
import kr.co.nurilife.nbs.pa.service.PaLapseVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaLapseServiceImpl.java
 * @Description : 실효 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.10     황보람         최초생성
 * @ 2024.10.12     오지은         CSR-2024-0161 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paLapseService")
public class PaLapseServiceImpl extends EgovAbstractServiceImpl implements PaLapseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaLapseServiceImpl.class);

	/** PaLapseMapper */
	@Resource(name = "paLapseMapper")
	private PaLapseMapper paLapseMapper;

	/**
	 * 실효을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaLapseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaLapse(PaLapseVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paLapseMapper.registPaLapse(vo);
		return vo.getContNo();
	}

	/**
	 * 실효을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaLapseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaLapse(PaLapseVO vo) throws Exception {
		paLapseMapper.modifyPaLapse(vo);
	}

	/**
	 * 실효을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaLapseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaLapse(PaLapseVO vo) throws Exception {
		paLapseMapper.removePaLapse(vo);
	}

	/**
	 * 실효을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLapseVO
	 * @return 조회한 실효
	 * @exception Exception
	 */
	@Override
	public PaLapseVO retrievePaLapse(PaLapseVO vo) throws Exception {
		PaLapseVO resultVO = paLapseMapper.retrievePaLapse(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 실효 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 실효 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaLapseList(CmmDefaultVO searchVO) throws Exception {
		return paLapseMapper.retrievePaLapseList(searchVO);
	}

	/**
	 * 실효 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 실효 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaLapseListCnt(CmmDefaultVO searchVO) {
		return paLapseMapper.retrievePaLapseListCnt(searchVO);
	}

}
