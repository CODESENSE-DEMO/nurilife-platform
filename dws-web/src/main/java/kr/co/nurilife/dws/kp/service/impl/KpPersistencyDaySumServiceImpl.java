package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyDaySumService;
import kr.co.nurilife.dws.kp.service.KpPersistencyDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : KpPersistencyDaySumServiceImpl.java
 * @Description : 유지율지표 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     조은비         최초생성
 * @ 2021.11.14     장혜린         CSR-2021-0502 금감원 지적사항 반영
 * @ 2022.11.20     임재현         CSR-2022-0459 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpPersistencyDaySumService")
public class KpPersistencyDaySumServiceImpl extends EgovAbstractServiceImpl implements KpPersistencyDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyDaySumServiceImpl.class);

	/** KpPersistencyDaySumMapper */
	@Resource(name = "kpPersistencyDaySumMapper")
	private KpPersistencyDaySumMapper kpPersistencyDaySumMapper;

	/**
	 * 유지율지표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		kpPersistencyDaySumMapper.registKpPersistencyDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 유지율지표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception {
		kpPersistencyDaySumMapper.modifyKpPersistencyDaySum(vo);
	}

	/**
	 * 유지율지표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception {
		kpPersistencyDaySumMapper.removeKpPersistencyDaySum(vo);
	}

	/**
	 * 유지율지표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyDaySumVO
	 * @return 조회한 유지율지표 일집계
	 * @exception Exception
	 */
	@Override
	public KpPersistencyDaySumVO retrieveKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception {
		KpPersistencyDaySumVO resultVO = kpPersistencyDaySumMapper.retrieveKpPersistencyDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 유지율지표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpPersistencyDaySumList(CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyDaySumMapper.retrieveKpPersistencyDaySumList(searchVO);
	}

	/**
	 * 유지율지표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpPersistencyDaySumListCnt(CmmDefaultVO searchVO) {
		return kpPersistencyDaySumMapper.retrieveKpPersistencyDaySumListCnt(searchVO);
	}

}
