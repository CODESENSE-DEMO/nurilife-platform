package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetHistService;
import kr.co.nurilife.sfa.pf.service.PfTargetHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfTargetHistServiceImpl.java
 * @Description : 영업목표 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     정수진         최초생성
 * @ 2017.02.13     이정민         CSR-2017-0346 운영 오류 수정
 * @ 2018.07.06     박지영         CSR-2018-0150 운영 오류 수정
 * @ 2018.07.13     정수진         CSR-2018-0205 검색조건 기본값 변경
 * @ 2019.07.28     최동욱         CSR-2019-0526 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfTargetHistService")
public class PfTargetHistServiceImpl extends EgovAbstractServiceImpl implements PfTargetHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetHistServiceImpl.class);

	/** PfTargetHistMapper */
	@Resource(name = "pfTargetHistMapper")
	private PfTargetHistMapper pfTargetHistMapper;

	/**
	 * 영업목표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfTargetHist(PfTargetHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfTargetHistMapper.registPfTargetHist(vo);
		return vo.getTargetNo();
	}

	/**
	 * 영업목표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfTargetHist(PfTargetHistVO vo) throws Exception {
		pfTargetHistMapper.modifyPfTargetHist(vo);
	}

	/**
	 * 영업목표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfTargetHist(PfTargetHistVO vo) throws Exception {
		pfTargetHistMapper.removePfTargetHist(vo);
	}

	/**
	 * 영업목표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetHistVO
	 * @return 조회한 영업목표 변경이력
	 * @exception Exception
	 */
	@Override
	public PfTargetHistVO retrievePfTargetHist(PfTargetHistVO vo) throws Exception {
		PfTargetHistVO resultVO = pfTargetHistMapper.retrievePfTargetHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업목표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfTargetHistList(CmmDefaultVO searchVO) throws Exception {
		return pfTargetHistMapper.retrievePfTargetHistList(searchVO);
	}

	/**
	 * 영업목표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfTargetHistListCnt(CmmDefaultVO searchVO) {
		return pfTargetHistMapper.retrievePfTargetHistListCnt(searchVO);
	}

}
