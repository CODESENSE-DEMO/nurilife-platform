package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiAprvService;
import kr.co.nurilife.dws.kp.service.KpKpiAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpKpiAprvServiceImpl.java
 * @Description : 핵심지표 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpKpiAprvService")
public class KpKpiAprvServiceImpl extends EgovAbstractServiceImpl implements KpKpiAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiAprvServiceImpl.class);

	/** KpKpiAprvMapper */
	@Resource(name = "kpKpiAprvMapper")
	private KpKpiAprvMapper kpKpiAprvMapper;

	/**
	 * 핵심지표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpKpiAprv(KpKpiAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpKpiAprvMapper.registKpKpiAprv(vo);
		return vo.getKpiNo();
	}

	/**
	 * 핵심지표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpKpiAprv(KpKpiAprvVO vo) throws Exception {
		kpKpiAprvMapper.modifyKpKpiAprv(vo);
	}

	/**
	 * 핵심지표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpKpiAprv(KpKpiAprvVO vo) throws Exception {
		kpKpiAprvMapper.removeKpKpiAprv(vo);
	}

	/**
	 * 핵심지표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiAprvVO
	 * @return 조회한 핵심지표 결재
	 * @exception Exception
	 */
	@Override
	public KpKpiAprvVO retrieveKpKpiAprv(KpKpiAprvVO vo) throws Exception {
		KpKpiAprvVO resultVO = kpKpiAprvMapper.retrieveKpKpiAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 핵심지표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpKpiAprvList(CmmDefaultVO searchVO) throws Exception {
		return kpKpiAprvMapper.retrieveKpKpiAprvList(searchVO);
	}

	/**
	 * 핵심지표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpKpiAprvListCnt(CmmDefaultVO searchVO) {
		return kpKpiAprvMapper.retrieveKpKpiAprvListCnt(searchVO);
	}

}
