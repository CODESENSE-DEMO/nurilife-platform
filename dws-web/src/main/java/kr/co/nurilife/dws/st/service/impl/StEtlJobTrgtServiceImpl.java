package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StEtlJobTrgtService;
import kr.co.nurilife.dws.st.service.StEtlJobTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StEtlJobTrgtServiceImpl.java
 * @Description : 적재작업 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     조은비         최초생성
 * @ 2022.10.17     신미경         CSR-2022-0772 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stEtlJobTrgtService")
public class StEtlJobTrgtServiceImpl extends EgovAbstractServiceImpl implements StEtlJobTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobTrgtServiceImpl.class);

	/** StEtlJobTrgtMapper */
	@Resource(name = "stEtlJobTrgtMapper")
	private StEtlJobTrgtMapper stEtlJobTrgtMapper;

	/**
	 * 적재작업 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stEtlJobTrgtMapper.registStEtlJobTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 적재작업 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception {
		stEtlJobTrgtMapper.modifyStEtlJobTrgt(vo);
	}

	/**
	 * 적재작업 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception {
		stEtlJobTrgtMapper.removeStEtlJobTrgt(vo);
	}

	/**
	 * 적재작업 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobTrgtVO
	 * @return 조회한 적재작업 처리대상
	 * @exception Exception
	 */
	@Override
	public StEtlJobTrgtVO retrieveStEtlJobTrgt(StEtlJobTrgtVO vo) throws Exception {
		StEtlJobTrgtVO resultVO = stEtlJobTrgtMapper.retrieveStEtlJobTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 적재작업 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStEtlJobTrgtList(CmmDefaultVO searchVO) throws Exception {
		return stEtlJobTrgtMapper.retrieveStEtlJobTrgtList(searchVO);
	}

	/**
	 * 적재작업 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStEtlJobTrgtListCnt(CmmDefaultVO searchVO) {
		return stEtlJobTrgtMapper.retrieveStEtlJobTrgtListCnt(searchVO);
	}

}
