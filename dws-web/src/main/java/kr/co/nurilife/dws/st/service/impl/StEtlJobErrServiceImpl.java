package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StEtlJobErrService;
import kr.co.nurilife.dws.st.service.StEtlJobErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StEtlJobErrServiceImpl.java
 * @Description : 적재작업 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     김성훈         최초생성
 * @ 2020.06.06     박지영         CSR-2020-0059 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stEtlJobErrService")
public class StEtlJobErrServiceImpl extends EgovAbstractServiceImpl implements StEtlJobErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobErrServiceImpl.class);

	/** StEtlJobErrMapper */
	@Resource(name = "stEtlJobErrMapper")
	private StEtlJobErrMapper stEtlJobErrMapper;

	/**
	 * 적재작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStEtlJobErr(StEtlJobErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stEtlJobErrMapper.registStEtlJobErr(vo);
		return vo.getEtlJobNo();
	}

	/**
	 * 적재작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStEtlJobErr(StEtlJobErrVO vo) throws Exception {
		stEtlJobErrMapper.modifyStEtlJobErr(vo);
	}

	/**
	 * 적재작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStEtlJobErr(StEtlJobErrVO vo) throws Exception {
		stEtlJobErrMapper.removeStEtlJobErr(vo);
	}

	/**
	 * 적재작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobErrVO
	 * @return 조회한 적재작업 오류
	 * @exception Exception
	 */
	@Override
	public StEtlJobErrVO retrieveStEtlJobErr(StEtlJobErrVO vo) throws Exception {
		StEtlJobErrVO resultVO = stEtlJobErrMapper.retrieveStEtlJobErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 적재작업 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStEtlJobErrList(CmmDefaultVO searchVO) throws Exception {
		return stEtlJobErrMapper.retrieveStEtlJobErrList(searchVO);
	}

	/**
	 * 적재작업 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStEtlJobErrListCnt(CmmDefaultVO searchVO) {
		return stEtlJobErrMapper.retrieveStEtlJobErrListCnt(searchVO);
	}

}
