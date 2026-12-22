package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitNotiService;
import kr.co.nurilife.sfa.ac.service.AcVisitNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcVisitNotiServiceImpl.java
 * @Description : 방문활동 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     윤태식         최초생성
 * @ 2018.08.18     조은비         CSR-2018-0793 상품 개정 반영
 * @ 2021.12.16     강민호         CSR-2021-0044 성능 개선(인덱스 힌트 추가)
 * @ 2023.06.10     이정민         CSR-2023-0093 권한 체크 추가
 * @ 2023.10.01     권혁진         CSR-2023-0424 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acVisitNotiService")
public class AcVisitNotiServiceImpl extends EgovAbstractServiceImpl implements AcVisitNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitNotiServiceImpl.class);

	/** AcVisitNotiMapper */
	@Resource(name = "acVisitNotiMapper")
	private AcVisitNotiMapper acVisitNotiMapper;

	/**
	 * 방문활동 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcVisitNoti(AcVisitNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acVisitNotiMapper.registAcVisitNoti(vo);
		return vo.getVisitNo();
	}

	/**
	 * 방문활동 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcVisitNoti(AcVisitNotiVO vo) throws Exception {
		acVisitNotiMapper.modifyAcVisitNoti(vo);
	}

	/**
	 * 방문활동 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcVisitNoti(AcVisitNotiVO vo) throws Exception {
		acVisitNotiMapper.removeAcVisitNoti(vo);
	}

	/**
	 * 방문활동 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitNotiVO
	 * @return 조회한 방문활동 통지
	 * @exception Exception
	 */
	@Override
	public AcVisitNotiVO retrieveAcVisitNoti(AcVisitNotiVO vo) throws Exception {
		AcVisitNotiVO resultVO = acVisitNotiMapper.retrieveAcVisitNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 방문활동 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcVisitNotiList(CmmDefaultVO searchVO) throws Exception {
		return acVisitNotiMapper.retrieveAcVisitNotiList(searchVO);
	}

	/**
	 * 방문활동 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcVisitNotiListCnt(CmmDefaultVO searchVO) {
		return acVisitNotiMapper.retrieveAcVisitNotiListCnt(searchVO);
	}

}
