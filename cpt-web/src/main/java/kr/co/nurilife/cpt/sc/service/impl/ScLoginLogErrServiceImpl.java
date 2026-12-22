package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogErrService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScLoginLogErrServiceImpl.java
 * @Description : 로그인기록 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scLoginLogErrService")
public class ScLoginLogErrServiceImpl extends EgovAbstractServiceImpl implements ScLoginLogErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogErrServiceImpl.class);

	/** ScLoginLogErrMapper */
	@Resource(name = "scLoginLogErrMapper")
	private ScLoginLogErrMapper scLoginLogErrMapper;

	/**
	 * 로그인기록 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScLoginLogErr(ScLoginLogErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scLoginLogErrMapper.registScLoginLogErr(vo);
		return vo.getLoginLogNo();
	}

	/**
	 * 로그인기록 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScLoginLogErr(ScLoginLogErrVO vo) throws Exception {
		scLoginLogErrMapper.modifyScLoginLogErr(vo);
	}

	/**
	 * 로그인기록 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScLoginLogErr(ScLoginLogErrVO vo) throws Exception {
		scLoginLogErrMapper.removeScLoginLogErr(vo);
	}

	/**
	 * 로그인기록 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogErrVO
	 * @return 조회한 로그인기록 오류
	 * @exception Exception
	 */
	@Override
	public ScLoginLogErrVO retrieveScLoginLogErr(ScLoginLogErrVO vo) throws Exception {
		ScLoginLogErrVO resultVO = scLoginLogErrMapper.retrieveScLoginLogErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 로그인기록 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScLoginLogErrList(CmmDefaultVO searchVO) throws Exception {
		return scLoginLogErrMapper.retrieveScLoginLogErrList(searchVO);
	}

	/**
	 * 로그인기록 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScLoginLogErrListCnt(CmmDefaultVO searchVO) {
		return scLoginLogErrMapper.retrieveScLoginLogErrListCnt(searchVO);
	}

}
