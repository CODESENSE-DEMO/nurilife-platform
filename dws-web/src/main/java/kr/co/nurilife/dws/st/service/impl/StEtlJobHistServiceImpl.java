package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StEtlJobHistService;
import kr.co.nurilife.dws.st.service.StEtlJobHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StEtlJobHistServiceImpl.java
 * @Description : 적재작업 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     최동욱         최초생성
 * @ 2019.05.23     임재현         CSR-2019-0016 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stEtlJobHistService")
public class StEtlJobHistServiceImpl extends EgovAbstractServiceImpl implements StEtlJobHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobHistServiceImpl.class);

	/** StEtlJobHistMapper */
	@Resource(name = "stEtlJobHistMapper")
	private StEtlJobHistMapper stEtlJobHistMapper;

	/**
	 * 적재작업 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStEtlJobHist(StEtlJobHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stEtlJobHistMapper.registStEtlJobHist(vo);
		return vo.getEtlJobNo();
	}

	/**
	 * 적재작업 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStEtlJobHist(StEtlJobHistVO vo) throws Exception {
		stEtlJobHistMapper.modifyStEtlJobHist(vo);
	}

	/**
	 * 적재작업 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStEtlJobHist(StEtlJobHistVO vo) throws Exception {
		stEtlJobHistMapper.removeStEtlJobHist(vo);
	}

	/**
	 * 적재작업 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobHistVO
	 * @return 조회한 적재작업 변경이력
	 * @exception Exception
	 */
	@Override
	public StEtlJobHistVO retrieveStEtlJobHist(StEtlJobHistVO vo) throws Exception {
		StEtlJobHistVO resultVO = stEtlJobHistMapper.retrieveStEtlJobHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 적재작업 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStEtlJobHistList(CmmDefaultVO searchVO) throws Exception {
		return stEtlJobHistMapper.retrieveStEtlJobHistList(searchVO);
	}

	/**
	 * 적재작업 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStEtlJobHistListCnt(CmmDefaultVO searchVO) {
		return stEtlJobHistMapper.retrieveStEtlJobHistListCnt(searchVO);
	}

}
