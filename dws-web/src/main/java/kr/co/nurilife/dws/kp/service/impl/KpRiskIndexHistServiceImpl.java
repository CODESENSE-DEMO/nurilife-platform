package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexHistService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpRiskIndexHistServiceImpl.java
 * @Description : 리스크지표 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     이정민         최초생성
 * @ 2018.10.23     신미경         CSR-2018-0041 권한 체크 추가
 * @ 2019.11.22     임재현         CSR-2019-0686 개인정보 마스킹 적용
 * @ 2023.04.28     신미경         CSR-2023-0181 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpRiskIndexHistService")
public class KpRiskIndexHistServiceImpl extends EgovAbstractServiceImpl implements KpRiskIndexHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexHistServiceImpl.class);

	/** KpRiskIndexHistMapper */
	@Resource(name = "kpRiskIndexHistMapper")
	private KpRiskIndexHistMapper kpRiskIndexHistMapper;

	/**
	 * 리스크지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpRiskIndexHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpRiskIndexHistMapper.registKpRiskIndexHist(vo);
		return vo.getRiskNo();
	}

	/**
	 * 리스크지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpRiskIndexHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception {
		kpRiskIndexHistMapper.modifyKpRiskIndexHist(vo);
	}

	/**
	 * 리스크지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpRiskIndexHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception {
		kpRiskIndexHistMapper.removeKpRiskIndexHist(vo);
	}

	/**
	 * 리스크지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpRiskIndexHistVO
	 * @return 조회한 리스크지표 변경이력
	 * @exception Exception
	 */
	@Override
	public KpRiskIndexHistVO retrieveKpRiskIndexHist(KpRiskIndexHistVO vo) throws Exception {
		KpRiskIndexHistVO resultVO = kpRiskIndexHistMapper.retrieveKpRiskIndexHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 리스크지표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpRiskIndexHistList(CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexHistMapper.retrieveKpRiskIndexHistList(searchVO);
	}

	/**
	 * 리스크지표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 리스크지표 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpRiskIndexHistListCnt(CmmDefaultVO searchVO) {
		return kpRiskIndexHistMapper.retrieveKpRiskIndexHistListCnt(searchVO);
	}

}
