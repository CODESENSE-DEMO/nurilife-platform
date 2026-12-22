package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyHistService;
import kr.co.nurilife.dws.kp.service.KpPersistencyHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpPersistencyHistServiceImpl.java
 * @Description : 유지율지표 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     이정민         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpPersistencyHistService")
public class KpPersistencyHistServiceImpl extends EgovAbstractServiceImpl implements KpPersistencyHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyHistServiceImpl.class);

	/** KpPersistencyHistMapper */
	@Resource(name = "kpPersistencyHistMapper")
	private KpPersistencyHistMapper kpPersistencyHistMapper;

	/**
	 * 유지율지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpPersistencyHist(KpPersistencyHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpPersistencyHistMapper.registKpPersistencyHist(vo);
		return vo.getPersistNo();
	}

	/**
	 * 유지율지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpPersistencyHist(KpPersistencyHistVO vo) throws Exception {
		kpPersistencyHistMapper.modifyKpPersistencyHist(vo);
	}

	/**
	 * 유지율지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpPersistencyHist(KpPersistencyHistVO vo) throws Exception {
		kpPersistencyHistMapper.removeKpPersistencyHist(vo);
	}

	/**
	 * 유지율지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyHistVO
	 * @return 조회한 유지율지표 변경이력
	 * @exception Exception
	 */
	@Override
	public KpPersistencyHistVO retrieveKpPersistencyHist(KpPersistencyHistVO vo) throws Exception {
		KpPersistencyHistVO resultVO = kpPersistencyHistMapper.retrieveKpPersistencyHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 유지율지표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpPersistencyHistList(CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyHistMapper.retrieveKpPersistencyHistList(searchVO);
	}

	/**
	 * 유지율지표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpPersistencyHistListCnt(CmmDefaultVO searchVO) {
		return kpPersistencyHistMapper.retrieveKpPersistencyHistListCnt(searchVO);
	}

}
