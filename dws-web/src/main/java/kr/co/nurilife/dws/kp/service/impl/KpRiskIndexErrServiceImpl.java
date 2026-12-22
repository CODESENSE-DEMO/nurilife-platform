package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexErrService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpRiskIndexErrServiceImpl.java
 * @Description : 리스크지표 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     임재현         최초생성
 * @ 2022.06.04     한승우         CSR-2022-0019 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpRiskIndexErrService")
public class KpRiskIndexErrServiceImpl extends EgovAbstractServiceImpl implements KpRiskIndexErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexErrServiceImpl.class);

	/** KpRiskIndexErrMapper */
	@Resource(name = "kpRiskIndexErrMapper")
	private KpRiskIndexErrMapper kpRiskIndexErrMapper;

	/**
	 * 리스크지표 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpRiskIndexErrMapper.registKpRiskIndexErr(vo);
		return vo.getRiskNo();
	}

	/**
	 * 리스크지표 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception {
		kpRiskIndexErrMapper.modifyKpRiskIndexErr(vo);
	}

	/**
	 * 리스크지표 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception {
		kpRiskIndexErrMapper.removeKpRiskIndexErr(vo);
	}

	/**
	 * 리스크지표 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexErrVO
	 * @return 조회한 리스크지표 오류
	 * @exception Exception
	 */
	@Override
	public KpRiskIndexErrVO retrieveKpRiskIndexErr(KpRiskIndexErrVO vo) throws Exception {
		KpRiskIndexErrVO resultVO = kpRiskIndexErrMapper.retrieveKpRiskIndexErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 리스크지표 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpRiskIndexErrList(CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexErrMapper.retrieveKpRiskIndexErrList(searchVO);
	}

	/**
	 * 리스크지표 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpRiskIndexErrListCnt(CmmDefaultVO searchVO) {
		return kpRiskIndexErrMapper.retrieveKpRiskIndexErrListCnt(searchVO);
	}

}
