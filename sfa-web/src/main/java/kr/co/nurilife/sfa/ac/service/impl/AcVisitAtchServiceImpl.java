package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitAtchService;
import kr.co.nurilife.sfa.ac.service.AcVisitAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcVisitAtchServiceImpl.java
 * @Description : 방문활동 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     이정민         최초생성
 * @ 2019.01.17     이정민         CSR-2019-0392 운영 오류 수정
 * @ 2019.03.09     한승우         CSR-2019-0542 검색조건 기본값 변경
 * @ 2020.12.17     신미경         CSR-2020-0633 정렬순서 변경
 * @ 2024.03.11     조은비         CSR-2024-0700 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acVisitAtchService")
public class AcVisitAtchServiceImpl extends EgovAbstractServiceImpl implements AcVisitAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitAtchServiceImpl.class);

	/** AcVisitAtchMapper */
	@Resource(name = "acVisitAtchMapper")
	private AcVisitAtchMapper acVisitAtchMapper;

	/**
	 * 방문활동 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcVisitAtch(AcVisitAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acVisitAtchMapper.registAcVisitAtch(vo);
		return vo.getVisitNo();
	}

	/**
	 * 방문활동 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcVisitAtch(AcVisitAtchVO vo) throws Exception {
		acVisitAtchMapper.modifyAcVisitAtch(vo);
	}

	/**
	 * 방문활동 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcVisitAtch(AcVisitAtchVO vo) throws Exception {
		acVisitAtchMapper.removeAcVisitAtch(vo);
	}

	/**
	 * 방문활동 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitAtchVO
	 * @return 조회한 방문활동 첨부
	 * @exception Exception
	 */
	@Override
	public AcVisitAtchVO retrieveAcVisitAtch(AcVisitAtchVO vo) throws Exception {
		AcVisitAtchVO resultVO = acVisitAtchMapper.retrieveAcVisitAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 방문활동 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcVisitAtchList(CmmDefaultVO searchVO) throws Exception {
		return acVisitAtchMapper.retrieveAcVisitAtchList(searchVO);
	}

	/**
	 * 방문활동 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcVisitAtchListCnt(CmmDefaultVO searchVO) {
		return acVisitAtchMapper.retrieveAcVisitAtchListCnt(searchVO);
	}

}
