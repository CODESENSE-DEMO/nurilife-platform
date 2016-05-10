package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaRiderAddService;
import kr.co.nurilife.nbs.pa.service.PaRiderAddVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaRiderAddServiceImpl.java
 * @Description : 특약중도부가 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     박지영         최초생성
 * @ 2017.09.06     조은비         CSR-2017-0496 권한 체크 추가
 * @ 2022.02.04     서준호         CSR-2022-0356 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paRiderAddService")
public class PaRiderAddServiceImpl extends EgovAbstractServiceImpl implements PaRiderAddService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaRiderAddServiceImpl.class);

	/** PaRiderAddMapper */
	@Resource(name = "paRiderAddMapper")
	private PaRiderAddMapper paRiderAddMapper;

	/**
	 * 특약중도부가을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaRiderAddVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaRiderAdd(PaRiderAddVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paRiderAddMapper.registPaRiderAdd(vo);
		return vo.getContNo();
	}

	/**
	 * 특약중도부가을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaRiderAddVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaRiderAdd(PaRiderAddVO vo) throws Exception {
		paRiderAddMapper.modifyPaRiderAdd(vo);
	}

	/**
	 * 특약중도부가을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaRiderAddVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaRiderAdd(PaRiderAddVO vo) throws Exception {
		paRiderAddMapper.removePaRiderAdd(vo);
	}

	/**
	 * 특약중도부가을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRiderAddVO
	 * @return 조회한 특약중도부가
	 * @exception Exception
	 */
	@Override
	public PaRiderAddVO retrievePaRiderAdd(PaRiderAddVO vo) throws Exception {
		PaRiderAddVO resultVO = paRiderAddMapper.retrievePaRiderAdd(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 특약중도부가 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약중도부가 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaRiderAddList(CmmDefaultVO searchVO) throws Exception {
		return paRiderAddMapper.retrievePaRiderAddList(searchVO);
	}

	/**
	 * 특약중도부가 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약중도부가 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaRiderAddListCnt(CmmDefaultVO searchVO) {
		return paRiderAddMapper.retrievePaRiderAddListCnt(searchVO);
	}

}
