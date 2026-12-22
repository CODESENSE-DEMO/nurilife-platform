package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StChangeLogTrgtService;
import kr.co.nurilife.dws.st.service.StChangeLogTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StChangeLogTrgtServiceImpl.java
 * @Description : 변경분수집 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     정수진         최초생성
 * @ 2021.05.06     윤태식         CSR-2021-0669 차세대 전환 대응
 * @ 2024.03.01     오지은         CSR-2024-0561 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stChangeLogTrgtService")
public class StChangeLogTrgtServiceImpl extends EgovAbstractServiceImpl implements StChangeLogTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogTrgtServiceImpl.class);

	/** StChangeLogTrgtMapper */
	@Resource(name = "stChangeLogTrgtMapper")
	private StChangeLogTrgtMapper stChangeLogTrgtMapper;

	/**
	 * 변경분수집 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stChangeLogTrgtMapper.registStChangeLogTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 변경분수집 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception {
		stChangeLogTrgtMapper.modifyStChangeLogTrgt(vo);
	}

	/**
	 * 변경분수집 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception {
		stChangeLogTrgtMapper.removeStChangeLogTrgt(vo);
	}

	/**
	 * 변경분수집 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogTrgtVO
	 * @return 조회한 변경분수집 처리대상
	 * @exception Exception
	 */
	@Override
	public StChangeLogTrgtVO retrieveStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception {
		StChangeLogTrgtVO resultVO = stChangeLogTrgtMapper.retrieveStChangeLogTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 변경분수집 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStChangeLogTrgtList(CmmDefaultVO searchVO) throws Exception {
		return stChangeLogTrgtMapper.retrieveStChangeLogTrgtList(searchVO);
	}

	/**
	 * 변경분수집 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStChangeLogTrgtListCnt(CmmDefaultVO searchVO) {
		return stChangeLogTrgtMapper.retrieveStChangeLogTrgtListCnt(searchVO);
	}

}
