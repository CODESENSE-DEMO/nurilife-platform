package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackNotiService;
import kr.co.nurilife.sfa.pf.service.PfClawbackNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfClawbackNotiServiceImpl.java
 * @Description : 환수 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfClawbackNotiService")
public class PfClawbackNotiServiceImpl extends EgovAbstractServiceImpl implements PfClawbackNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackNotiServiceImpl.class);

	/** PfClawbackNotiMapper */
	@Resource(name = "pfClawbackNotiMapper")
	private PfClawbackNotiMapper pfClawbackNotiMapper;

	/**
	 * 환수 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfClawbackNoti(PfClawbackNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfClawbackNotiMapper.registPfClawbackNoti(vo);
		return vo.getClawbackNo();
	}

	/**
	 * 환수 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfClawbackNoti(PfClawbackNotiVO vo) throws Exception {
		pfClawbackNotiMapper.modifyPfClawbackNoti(vo);
	}

	/**
	 * 환수 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfClawbackNoti(PfClawbackNotiVO vo) throws Exception {
		pfClawbackNotiMapper.removePfClawbackNoti(vo);
	}

	/**
	 * 환수 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackNotiVO
	 * @return 조회한 환수 통지
	 * @exception Exception
	 */
	@Override
	public PfClawbackNotiVO retrievePfClawbackNoti(PfClawbackNotiVO vo) throws Exception {
		PfClawbackNotiVO resultVO = pfClawbackNotiMapper.retrievePfClawbackNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환수 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfClawbackNotiList(CmmDefaultVO searchVO) throws Exception {
		return pfClawbackNotiMapper.retrievePfClawbackNotiList(searchVO);
	}

	/**
	 * 환수 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfClawbackNotiListCnt(CmmDefaultVO searchVO) {
		return pfClawbackNotiMapper.retrievePfClawbackNotiListCnt(searchVO);
	}

}
