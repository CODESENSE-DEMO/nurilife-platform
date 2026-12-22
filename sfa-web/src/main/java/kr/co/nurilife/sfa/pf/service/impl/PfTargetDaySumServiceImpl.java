package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetDaySumService;
import kr.co.nurilife.sfa.pf.service.PfTargetDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfTargetDaySumServiceImpl.java
 * @Description : 영업목표 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     장혜린         최초생성
 * @ 2019.09.20     김성훈         CSR-2019-0111 컬럼 추가에 따른 수정
 * @ 2020.04.07     장혜린         CSR-2020-0004 차세대 전환 대응
 * @ 2021.09.20     강민호         CSR-2021-0668 예외처리 보완
 * @ 2023.06.04     박지영         CSR-2023-0073 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfTargetDaySumService")
public class PfTargetDaySumServiceImpl extends EgovAbstractServiceImpl implements PfTargetDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetDaySumServiceImpl.class);

	/** PfTargetDaySumMapper */
	@Resource(name = "pfTargetDaySumMapper")
	private PfTargetDaySumMapper pfTargetDaySumMapper;

	/**
	 * 영업목표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfTargetDaySum(PfTargetDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfTargetDaySumMapper.registPfTargetDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 영업목표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfTargetDaySum(PfTargetDaySumVO vo) throws Exception {
		pfTargetDaySumMapper.modifyPfTargetDaySum(vo);
	}

	/**
	 * 영업목표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfTargetDaySum(PfTargetDaySumVO vo) throws Exception {
		pfTargetDaySumMapper.removePfTargetDaySum(vo);
	}

	/**
	 * 영업목표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetDaySumVO
	 * @return 조회한 영업목표 일집계
	 * @exception Exception
	 */
	@Override
	public PfTargetDaySumVO retrievePfTargetDaySum(PfTargetDaySumVO vo) throws Exception {
		PfTargetDaySumVO resultVO = pfTargetDaySumMapper.retrievePfTargetDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업목표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfTargetDaySumList(CmmDefaultVO searchVO) throws Exception {
		return pfTargetDaySumMapper.retrievePfTargetDaySumList(searchVO);
	}

	/**
	 * 영업목표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfTargetDaySumListCnt(CmmDefaultVO searchVO) {
		return pfTargetDaySumMapper.retrievePfTargetDaySumListCnt(searchVO);
	}

}
