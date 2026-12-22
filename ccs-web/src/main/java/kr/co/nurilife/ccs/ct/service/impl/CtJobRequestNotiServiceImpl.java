package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestNotiService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtJobRequestNotiServiceImpl.java
 * @Description : 업무의뢰 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     박지영         최초생성
 * @ 2017.02.23     윤태식         CSR-2017-0052 컬럼 추가에 따른 수정
 * @ 2021.06.08     조은비         CSR-2021-0741 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctJobRequestNotiService")
public class CtJobRequestNotiServiceImpl extends EgovAbstractServiceImpl implements CtJobRequestNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestNotiServiceImpl.class);

	/** CtJobRequestNotiDAO */
	@Resource(name = "ctJobRequestNotiDAO")
	private CtJobRequestNotiDAO ctJobRequestNotiDAO;

	/**
	 * 업무의뢰 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctJobRequestNotiDAO.insertCtJobRequestNoti(vo);
		return vo.getJobReqNo();
	}

	/**
	 * 업무의뢰 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		ctJobRequestNotiDAO.updateCtJobRequestNoti(vo);
	}

	/**
	 * 업무의뢰 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		ctJobRequestNotiDAO.deleteCtJobRequestNoti(vo);
	}

	/**
	 * 업무의뢰 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestNotiVO
	 * @return 조회한 업무의뢰 통지
	 * @exception Exception
	 */
	@Override
	public CtJobRequestNotiVO selectCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		CtJobRequestNotiVO resultVO = ctJobRequestNotiDAO.selectCtJobRequestNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 업무의뢰 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtJobRequestNotiList(CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestNotiDAO.selectCtJobRequestNotiList(searchVO);
	}

	/**
	 * 업무의뢰 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtJobRequestNotiListTotCnt(CmmDefaultVO searchVO) {
		return ctJobRequestNotiDAO.selectCtJobRequestNotiListTotCnt(searchVO);
	}

}
