package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultHistService;
import kr.co.nurilife.ccs.ct.service.CtConsultHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtConsultHistServiceImpl.java
 * @Description : 상담이력 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctConsultHistService")
public class CtConsultHistServiceImpl extends EgovAbstractServiceImpl implements CtConsultHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultHistServiceImpl.class);

	/** CtConsultHistDAO */
	@Resource(name = "ctConsultHistDAO")
	private CtConsultHistDAO ctConsultHistDAO;

	/**
	 * 상담이력 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtConsultHist(CtConsultHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctConsultHistDAO.insertCtConsultHist(vo);
		return vo.getConsultNo();
	}

	/**
	 * 상담이력 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtConsultHist(CtConsultHistVO vo) throws Exception {
		ctConsultHistDAO.updateCtConsultHist(vo);
	}

	/**
	 * 상담이력 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtConsultHist(CtConsultHistVO vo) throws Exception {
		ctConsultHistDAO.deleteCtConsultHist(vo);
	}

	/**
	 * 상담이력 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultHistVO
	 * @return 조회한 상담이력 변경이력
	 * @exception Exception
	 */
	@Override
	public CtConsultHistVO selectCtConsultHist(CtConsultHistVO vo) throws Exception {
		CtConsultHistVO resultVO = ctConsultHistDAO.selectCtConsultHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담이력 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtConsultHistList(CmmDefaultVO searchVO) throws Exception {
		return ctConsultHistDAO.selectCtConsultHistList(searchVO);
	}

	/**
	 * 상담이력 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtConsultHistListTotCnt(CmmDefaultVO searchVO) {
		return ctConsultHistDAO.selectCtConsultHistListTotCnt(searchVO);
	}

}
