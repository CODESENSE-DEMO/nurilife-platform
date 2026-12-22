package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultAtchService;
import kr.co.nurilife.ccs.ct.service.CtConsultAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtConsultAtchServiceImpl.java
 * @Description : 상담이력 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctConsultAtchService")
public class CtConsultAtchServiceImpl extends EgovAbstractServiceImpl implements CtConsultAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultAtchServiceImpl.class);

	/** CtConsultAtchDAO */
	@Resource(name = "ctConsultAtchDAO")
	private CtConsultAtchDAO ctConsultAtchDAO;

	/**
	 * 상담이력 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctConsultAtchDAO.insertCtConsultAtch(vo);
		return vo.getConsultNo();
	}

	/**
	 * 상담이력 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		ctConsultAtchDAO.updateCtConsultAtch(vo);
	}

	/**
	 * 상담이력 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		ctConsultAtchDAO.deleteCtConsultAtch(vo);
	}

	/**
	 * 상담이력 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultAtchVO
	 * @return 조회한 상담이력 첨부
	 * @exception Exception
	 */
	@Override
	public CtConsultAtchVO selectCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		CtConsultAtchVO resultVO = ctConsultAtchDAO.selectCtConsultAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담이력 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtConsultAtchList(CmmDefaultVO searchVO) throws Exception {
		return ctConsultAtchDAO.selectCtConsultAtchList(searchVO);
	}

	/**
	 * 상담이력 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtConsultAtchListTotCnt(CmmDefaultVO searchVO) {
		return ctConsultAtchDAO.selectCtConsultAtchListTotCnt(searchVO);
	}

}
