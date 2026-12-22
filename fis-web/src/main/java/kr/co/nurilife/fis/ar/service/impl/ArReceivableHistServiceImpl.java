package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableHistService;
import kr.co.nurilife.fis.ar.service.ArReceivableHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArReceivableHistServiceImpl.java
 * @Description : 미수채권 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     권혁진         최초생성
 * @ 2013.08.23     박지영         CSR-2013-0634 검색조건 기본값 변경
 * @ 2017.08.27     최동욱         CSR-2017-0232 권한 체크 추가
 * @ 2020.05.11     강민호         CSR-2020-0480 조회조건 추가
 * @ 2024.08.12     정수진         CSR-2024-0411 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arReceivableHistService")
public class ArReceivableHistServiceImpl extends EgovAbstractServiceImpl implements ArReceivableHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableHistServiceImpl.class);

	/** ArReceivableHistDAO */
	@Resource(name = "arReceivableHistDAO")
	private ArReceivableHistDAO arReceivableHistDAO;

	/**
	 * 미수채권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArReceivableHist(ArReceivableHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arReceivableHistDAO.insertArReceivableHist(vo);
		return vo.getRecvNo();
	}

	/**
	 * 미수채권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArReceivableHist(ArReceivableHistVO vo) throws Exception {
		arReceivableHistDAO.updateArReceivableHist(vo);
	}

	/**
	 * 미수채권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArReceivableHist(ArReceivableHistVO vo) throws Exception {
		arReceivableHistDAO.deleteArReceivableHist(vo);
	}

	/**
	 * 미수채권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableHistVO
	 * @return 조회한 미수채권 변경이력
	 * @exception Exception
	 */
	@Override
	public ArReceivableHistVO selectArReceivableHist(ArReceivableHistVO vo) throws Exception {
		ArReceivableHistVO resultVO = arReceivableHistDAO.selectArReceivableHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미수채권 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArReceivableHistList(CmmDefaultVO searchVO) throws Exception {
		return arReceivableHistDAO.selectArReceivableHistList(searchVO);
	}

	/**
	 * 미수채권 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectArReceivableHistListTotCnt(CmmDefaultVO searchVO) {
		return arReceivableHistDAO.selectArReceivableHistListTotCnt(searchVO);
	}

}
