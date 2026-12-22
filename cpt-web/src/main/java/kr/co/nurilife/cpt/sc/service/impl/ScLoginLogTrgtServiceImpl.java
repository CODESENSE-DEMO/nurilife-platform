package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScLoginLogTrgtServiceImpl.java
 * @Description : 로그인기록 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     이정민         최초생성
 * @ 2019.06.14     서준호         CSR-2019-0517 운영 오류 수정
 * @ 2021.05.11     조은비         CSR-2021-0238 차세대 전환 대응
 * @ 2023.07.11     장혜린         CSR-2023-0878 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scLoginLogTrgtService")
public class ScLoginLogTrgtServiceImpl extends EgovAbstractServiceImpl implements ScLoginLogTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogTrgtServiceImpl.class);

	/** ScLoginLogTrgtMapper */
	@Resource(name = "scLoginLogTrgtMapper")
	private ScLoginLogTrgtMapper scLoginLogTrgtMapper;

	/**
	 * 로그인기록 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scLoginLogTrgtMapper.registScLoginLogTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 로그인기록 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception {
		scLoginLogTrgtMapper.modifyScLoginLogTrgt(vo);
	}

	/**
	 * 로그인기록 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception {
		scLoginLogTrgtMapper.removeScLoginLogTrgt(vo);
	}

	/**
	 * 로그인기록 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogTrgtVO
	 * @return 조회한 로그인기록 처리대상
	 * @exception Exception
	 */
	@Override
	public ScLoginLogTrgtVO retrieveScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception {
		ScLoginLogTrgtVO resultVO = scLoginLogTrgtMapper.retrieveScLoginLogTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 로그인기록 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScLoginLogTrgtList(CmmDefaultVO searchVO) throws Exception {
		return scLoginLogTrgtMapper.retrieveScLoginLogTrgtList(searchVO);
	}

	/**
	 * 로그인기록 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScLoginLogTrgtListCnt(CmmDefaultVO searchVO) {
		return scLoginLogTrgtMapper.retrieveScLoginLogTrgtListCnt(searchVO);
	}

}
