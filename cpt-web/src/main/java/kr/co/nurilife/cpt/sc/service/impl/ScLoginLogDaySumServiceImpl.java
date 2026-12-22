package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogDaySumService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScLoginLogDaySumServiceImpl.java
 * @Description : 로그인기록 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     신미경         최초생성
 * @ 2024.08.16     조은비         CSR-2024-0746 개인정보 마스킹 적용
 * @ 2024.09.21     장혜린         CSR-2024-0591 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scLoginLogDaySumService")
public class ScLoginLogDaySumServiceImpl extends EgovAbstractServiceImpl implements ScLoginLogDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogDaySumServiceImpl.class);

	/** ScLoginLogDaySumMapper */
	@Resource(name = "scLoginLogDaySumMapper")
	private ScLoginLogDaySumMapper scLoginLogDaySumMapper;

	/**
	 * 로그인기록 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scLoginLogDaySumMapper.registScLoginLogDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 로그인기록 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception {
		scLoginLogDaySumMapper.modifyScLoginLogDaySum(vo);
	}

	/**
	 * 로그인기록 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception {
		scLoginLogDaySumMapper.removeScLoginLogDaySum(vo);
	}

	/**
	 * 로그인기록 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogDaySumVO
	 * @return 조회한 로그인기록 일집계
	 * @exception Exception
	 */
	@Override
	public ScLoginLogDaySumVO retrieveScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception {
		ScLoginLogDaySumVO resultVO = scLoginLogDaySumMapper.retrieveScLoginLogDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 로그인기록 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScLoginLogDaySumList(CmmDefaultVO searchVO) throws Exception {
		return scLoginLogDaySumMapper.retrieveScLoginLogDaySumList(searchVO);
	}

	/**
	 * 로그인기록 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScLoginLogDaySumListCnt(CmmDefaultVO searchVO) {
		return scLoginLogDaySumMapper.retrieveScLoginLogDaySumListCnt(searchVO);
	}

}
