package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaRevivalService;
import kr.co.nurilife.nbs.pa.service.PaRevivalVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaRevivalServiceImpl.java
 * @Description : 부활 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     박지영         최초생성
 * @ 2022.06.16     임재현         CSR-2022-0149 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paRevivalService")
public class PaRevivalServiceImpl extends EgovAbstractServiceImpl implements PaRevivalService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaRevivalServiceImpl.class);

	/** PaRevivalMapper */
	@Resource(name = "paRevivalMapper")
	private PaRevivalMapper paRevivalMapper;

	/**
	 * 부활을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaRevivalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaRevival(PaRevivalVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paRevivalMapper.registPaRevival(vo);
		return vo.getContNo();
	}

	/**
	 * 부활을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaRevivalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaRevival(PaRevivalVO vo) throws Exception {
		paRevivalMapper.modifyPaRevival(vo);
	}

	/**
	 * 부활을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaRevivalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaRevival(PaRevivalVO vo) throws Exception {
		paRevivalMapper.removePaRevival(vo);
	}

	/**
	 * 부활을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRevivalVO
	 * @return 조회한 부활
	 * @exception Exception
	 */
	@Override
	public PaRevivalVO retrievePaRevival(PaRevivalVO vo) throws Exception {
		PaRevivalVO resultVO = paRevivalMapper.retrievePaRevival(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부활 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부활 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaRevivalList(CmmDefaultVO searchVO) throws Exception {
		return paRevivalMapper.retrievePaRevivalList(searchVO);
	}

	/**
	 * 부활 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부활 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaRevivalListCnt(CmmDefaultVO searchVO) {
		return paRevivalMapper.retrievePaRevivalListCnt(searchVO);
	}

}
