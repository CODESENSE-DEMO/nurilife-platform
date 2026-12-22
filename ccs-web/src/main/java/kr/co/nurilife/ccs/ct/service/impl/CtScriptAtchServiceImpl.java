package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtScriptAtchService;
import kr.co.nurilife.ccs.ct.service.CtScriptAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtScriptAtchServiceImpl.java
 * @Description : 상담스크립트 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     정수진         최초생성
 * @ 2015.03.01     윤태식         CSR-2015-0845 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctScriptAtchService")
public class CtScriptAtchServiceImpl extends EgovAbstractServiceImpl implements CtScriptAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptAtchServiceImpl.class);

	/** CtScriptAtchDAO */
	@Resource(name = "ctScriptAtchDAO")
	private CtScriptAtchDAO ctScriptAtchDAO;

	/**
	 * 상담스크립트 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctScriptAtchDAO.insertCtScriptAtch(vo);
		return vo.getScriptNo();
	}

	/**
	 * 상담스크립트 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		ctScriptAtchDAO.updateCtScriptAtch(vo);
	}

	/**
	 * 상담스크립트 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		ctScriptAtchDAO.deleteCtScriptAtch(vo);
	}

	/**
	 * 상담스크립트 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAtchVO
	 * @return 조회한 상담스크립트 첨부
	 * @exception Exception
	 */
	@Override
	public CtScriptAtchVO selectCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		CtScriptAtchVO resultVO = ctScriptAtchDAO.selectCtScriptAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담스크립트 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtScriptAtchList(CmmDefaultVO searchVO) throws Exception {
		return ctScriptAtchDAO.selectCtScriptAtchList(searchVO);
	}

	/**
	 * 상담스크립트 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtScriptAtchListTotCnt(CmmDefaultVO searchVO) {
		return ctScriptAtchDAO.selectCtScriptAtchListTotCnt(searchVO);
	}

}
