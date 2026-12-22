package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StChangeLogErrService;
import kr.co.nurilife.dws.st.service.StChangeLogErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StChangeLogErrServiceImpl.java
 * @Description : 변경분수집 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     신미경         최초생성
 * @ 2019.11.18     조은비         CSR-2019-0141 예외처리 보완
 * @ 2024.02.07     신미경         CSR-2024-0840 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stChangeLogErrService")
public class StChangeLogErrServiceImpl extends EgovAbstractServiceImpl implements StChangeLogErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogErrServiceImpl.class);

	/** StChangeLogErrMapper */
	@Resource(name = "stChangeLogErrMapper")
	private StChangeLogErrMapper stChangeLogErrMapper;

	/**
	 * 변경분수집 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStChangeLogErr(StChangeLogErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stChangeLogErrMapper.registStChangeLogErr(vo);
		return vo.getChangeLogNo();
	}

	/**
	 * 변경분수집 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStChangeLogErr(StChangeLogErrVO vo) throws Exception {
		stChangeLogErrMapper.modifyStChangeLogErr(vo);
	}

	/**
	 * 변경분수집 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStChangeLogErr(StChangeLogErrVO vo) throws Exception {
		stChangeLogErrMapper.removeStChangeLogErr(vo);
	}

	/**
	 * 변경분수집 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogErrVO
	 * @return 조회한 변경분수집 오류
	 * @exception Exception
	 */
	@Override
	public StChangeLogErrVO retrieveStChangeLogErr(StChangeLogErrVO vo) throws Exception {
		StChangeLogErrVO resultVO = stChangeLogErrMapper.retrieveStChangeLogErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 변경분수집 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStChangeLogErrList(CmmDefaultVO searchVO) throws Exception {
		return stChangeLogErrMapper.retrieveStChangeLogErrList(searchVO);
	}

	/**
	 * 변경분수집 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStChangeLogErrListCnt(CmmDefaultVO searchVO) {
		return stChangeLogErrMapper.retrieveStChangeLogErrListCnt(searchVO);
	}

}
