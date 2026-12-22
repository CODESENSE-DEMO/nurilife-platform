package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyReconService;
import kr.co.nurilife.dws.kp.service.KpPersistencyReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpPersistencyReconServiceImpl.java
 * @Description : 유지율지표 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     권혁진         최초생성
 * @ 2019.03.25     황보람         CSR-2019-0302 예외처리 보완
 * @ 2022.04.27     황보람         CSR-2022-0677 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpPersistencyReconService")
public class KpPersistencyReconServiceImpl extends EgovAbstractServiceImpl implements KpPersistencyReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyReconServiceImpl.class);

	/** KpPersistencyReconMapper */
	@Resource(name = "kpPersistencyReconMapper")
	private KpPersistencyReconMapper kpPersistencyReconMapper;

	/**
	 * 유지율지표 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpPersistencyReconMapper.registKpPersistencyRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 유지율지표 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception {
		kpPersistencyReconMapper.modifyKpPersistencyRecon(vo);
	}

	/**
	 * 유지율지표 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception {
		kpPersistencyReconMapper.removeKpPersistencyRecon(vo);
	}

	/**
	 * 유지율지표 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyReconVO
	 * @return 조회한 유지율지표 대사
	 * @exception Exception
	 */
	@Override
	public KpPersistencyReconVO retrieveKpPersistencyRecon(KpPersistencyReconVO vo) throws Exception {
		KpPersistencyReconVO resultVO = kpPersistencyReconMapper.retrieveKpPersistencyRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 유지율지표 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpPersistencyReconList(CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyReconMapper.retrieveKpPersistencyReconList(searchVO);
	}

	/**
	 * 유지율지표 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpPersistencyReconListCnt(CmmDefaultVO searchVO) {
		return kpPersistencyReconMapper.retrieveKpPersistencyReconListCnt(searchVO);
	}

}
