package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultNotiService;
import kr.co.nurilife.ccs.ct.service.CtConsultNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtConsultNotiServiceImpl.java
 * @Description : 상담이력 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     강민호         최초생성
 * @ 2016.07.24     최동욱         CSR-2016-0475 개인정보 마스킹 적용
 * @ 2020.03.05     이정민         CSR-2020-0286 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctConsultNotiService")
public class CtConsultNotiServiceImpl extends EgovAbstractServiceImpl implements CtConsultNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultNotiServiceImpl.class);

	/** CtConsultNotiDAO */
	@Resource(name = "ctConsultNotiDAO")
	private CtConsultNotiDAO ctConsultNotiDAO;

	/**
	 * 상담이력 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctConsultNotiDAO.insertCtConsultNoti(vo);
		return vo.getConsultNo();
	}

	/**
	 * 상담이력 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		ctConsultNotiDAO.updateCtConsultNoti(vo);
	}

	/**
	 * 상담이력 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		ctConsultNotiDAO.deleteCtConsultNoti(vo);
	}

	/**
	 * 상담이력 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultNotiVO
	 * @return 조회한 상담이력 통지
	 * @exception Exception
	 */
	@Override
	public CtConsultNotiVO selectCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		CtConsultNotiVO resultVO = ctConsultNotiDAO.selectCtConsultNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담이력 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtConsultNotiList(CmmDefaultVO searchVO) throws Exception {
		return ctConsultNotiDAO.selectCtConsultNotiList(searchVO);
	}

	/**
	 * 상담이력 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtConsultNotiListTotCnt(CmmDefaultVO searchVO) {
		return ctConsultNotiDAO.selectCtConsultNotiListTotCnt(searchVO);
	}

}
