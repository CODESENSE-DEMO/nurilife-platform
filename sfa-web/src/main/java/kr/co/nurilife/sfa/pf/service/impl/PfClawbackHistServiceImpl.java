package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackHistService;
import kr.co.nurilife.sfa.pf.service.PfClawbackHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfClawbackHistServiceImpl.java
 * @Description : 환수 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     황보람         최초생성
 * @ 2019.03.14     정수진         CSR-2019-0601 신규 상품 대응
 * @ 2024.06.15     임재현         CSR-2024-0138 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfClawbackHistService")
public class PfClawbackHistServiceImpl extends EgovAbstractServiceImpl implements PfClawbackHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackHistServiceImpl.class);

	/** PfClawbackHistMapper */
	@Resource(name = "pfClawbackHistMapper")
	private PfClawbackHistMapper pfClawbackHistMapper;

	/**
	 * 환수 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfClawbackHist(PfClawbackHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfClawbackHistMapper.registPfClawbackHist(vo);
		return vo.getClawbackNo();
	}

	/**
	 * 환수 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfClawbackHist(PfClawbackHistVO vo) throws Exception {
		pfClawbackHistMapper.modifyPfClawbackHist(vo);
	}

	/**
	 * 환수 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfClawbackHist(PfClawbackHistVO vo) throws Exception {
		pfClawbackHistMapper.removePfClawbackHist(vo);
	}

	/**
	 * 환수 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackHistVO
	 * @return 조회한 환수 변경이력
	 * @exception Exception
	 */
	@Override
	public PfClawbackHistVO retrievePfClawbackHist(PfClawbackHistVO vo) throws Exception {
		PfClawbackHistVO resultVO = pfClawbackHistMapper.retrievePfClawbackHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환수 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfClawbackHistList(CmmDefaultVO searchVO) throws Exception {
		return pfClawbackHistMapper.retrievePfClawbackHistList(searchVO);
	}

	/**
	 * 환수 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfClawbackHistListCnt(CmmDefaultVO searchVO) {
		return pfClawbackHistMapper.retrievePfClawbackHistListCnt(searchVO);
	}

}
