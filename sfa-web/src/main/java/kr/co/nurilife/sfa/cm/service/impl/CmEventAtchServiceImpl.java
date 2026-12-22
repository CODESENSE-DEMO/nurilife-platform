package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmEventAtchService;
import kr.co.nurilife.sfa.cm.service.CmEventAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmEventAtchServiceImpl.java
 * @Description : 고객이벤트 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     권혁진         최초생성
 * @ 2016.06.18     정수진         CSR-2016-0882 운영 오류 수정
 * @ 2020.08.19     임재현         CSR-2020-0582 상품 개정 반영
 * @ 2024.04.03     오지은         CSR-2024-0056 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmEventAtchService")
public class CmEventAtchServiceImpl extends EgovAbstractServiceImpl implements CmEventAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventAtchServiceImpl.class);

	/** CmEventAtchMapper */
	@Resource(name = "cmEventAtchMapper")
	private CmEventAtchMapper cmEventAtchMapper;

	/**
	 * 고객이벤트 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmEventAtch(CmEventAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmEventAtchMapper.registCmEventAtch(vo);
		return vo.getEventNo();
	}

	/**
	 * 고객이벤트 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmEventAtch(CmEventAtchVO vo) throws Exception {
		cmEventAtchMapper.modifyCmEventAtch(vo);
	}

	/**
	 * 고객이벤트 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmEventAtch(CmEventAtchVO vo) throws Exception {
		cmEventAtchMapper.removeCmEventAtch(vo);
	}

	/**
	 * 고객이벤트 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventAtchVO
	 * @return 조회한 고객이벤트 첨부
	 * @exception Exception
	 */
	@Override
	public CmEventAtchVO retrieveCmEventAtch(CmEventAtchVO vo) throws Exception {
		CmEventAtchVO resultVO = cmEventAtchMapper.retrieveCmEventAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객이벤트 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmEventAtchList(CmmDefaultVO searchVO) throws Exception {
		return cmEventAtchMapper.retrieveCmEventAtchList(searchVO);
	}

	/**
	 * 고객이벤트 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmEventAtchListCnt(CmmDefaultVO searchVO) {
		return cmEventAtchMapper.retrieveCmEventAtchListCnt(searchVO);
	}

}
