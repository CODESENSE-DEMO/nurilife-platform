package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardHistService;
import kr.co.nurilife.sfa.pf.service.PfAwardHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfAwardHistServiceImpl.java
 * @Description : 시상 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     임재현         최초생성
 * @ 2023.02.20     임재현         CSR-2023-0827 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfAwardHistService")
public class PfAwardHistServiceImpl extends EgovAbstractServiceImpl implements PfAwardHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardHistServiceImpl.class);

	/** PfAwardHistMapper */
	@Resource(name = "pfAwardHistMapper")
	private PfAwardHistMapper pfAwardHistMapper;

	/**
	 * 시상 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfAwardHist(PfAwardHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfAwardHistMapper.registPfAwardHist(vo);
		return vo.getAwardNo();
	}

	/**
	 * 시상 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfAwardHist(PfAwardHistVO vo) throws Exception {
		pfAwardHistMapper.modifyPfAwardHist(vo);
	}

	/**
	 * 시상 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfAwardHist(PfAwardHistVO vo) throws Exception {
		pfAwardHistMapper.removePfAwardHist(vo);
	}

	/**
	 * 시상 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardHistVO
	 * @return 조회한 시상 변경이력
	 * @exception Exception
	 */
	@Override
	public PfAwardHistVO retrievePfAwardHist(PfAwardHistVO vo) throws Exception {
		PfAwardHistVO resultVO = pfAwardHistMapper.retrievePfAwardHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시상 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfAwardHistList(CmmDefaultVO searchVO) throws Exception {
		return pfAwardHistMapper.retrievePfAwardHistList(searchVO);
	}

	/**
	 * 시상 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfAwardHistListCnt(CmmDefaultVO searchVO) {
		return pfAwardHistMapper.retrievePfAwardHistListCnt(searchVO);
	}

}
