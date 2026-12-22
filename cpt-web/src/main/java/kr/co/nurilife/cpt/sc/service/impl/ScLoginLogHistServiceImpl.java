package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogHistService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ScLoginLogHistServiceImpl.java
 * @Description : 로그인기록 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     최동욱         최초생성
 * @ 2022.02.09     김성훈         CSR-2022-0656 차세대 전환 대응
 * @ 2022.08.04     오지은         CSR-2022-0709 예외처리 보완
 * @ 2022.09.01     윤태식         CSR-2022-0639 예외처리 보완
 * @ 2024.12.26     권혁진         CSR-2024-0811 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scLoginLogHistService")
public class ScLoginLogHistServiceImpl extends EgovAbstractServiceImpl implements ScLoginLogHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogHistServiceImpl.class);

	/** ScLoginLogHistMapper */
	@Resource(name = "scLoginLogHistMapper")
	private ScLoginLogHistMapper scLoginLogHistMapper;

	/**
	 * 로그인기록 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScLoginLogHist(ScLoginLogHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		scLoginLogHistMapper.registScLoginLogHist(vo);
		return vo.getLoginLogNo();
	}

	/**
	 * 로그인기록 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScLoginLogHist(ScLoginLogHistVO vo) throws Exception {
		scLoginLogHistMapper.modifyScLoginLogHist(vo);
	}

	/**
	 * 로그인기록 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScLoginLogHist(ScLoginLogHistVO vo) throws Exception {
		scLoginLogHistMapper.removeScLoginLogHist(vo);
	}

	/**
	 * 로그인기록 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogHistVO
	 * @return 조회한 로그인기록 변경이력
	 * @exception Exception
	 */
	@Override
	public ScLoginLogHistVO retrieveScLoginLogHist(ScLoginLogHistVO vo) throws Exception {
		ScLoginLogHistVO resultVO = scLoginLogHistMapper.retrieveScLoginLogHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 로그인기록 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScLoginLogHistList(CmmDefaultVO searchVO) throws Exception {
		return scLoginLogHistMapper.retrieveScLoginLogHistList(searchVO);
	}

	/**
	 * 로그인기록 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScLoginLogHistListCnt(CmmDefaultVO searchVO) {
		return scLoginLogHistMapper.retrieveScLoginLogHistListCnt(searchVO);
	}

}
