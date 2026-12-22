package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestHistService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtJobRequestHistServiceImpl.java
 * @Description : 업무의뢰 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     장혜린         최초생성
 * @ 2024.11.05     서준호         CSR-2024-0449 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctJobRequestHistService")
public class CtJobRequestHistServiceImpl extends EgovAbstractServiceImpl implements CtJobRequestHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestHistServiceImpl.class);

	/** CtJobRequestHistDAO */
	@Resource(name = "ctJobRequestHistDAO")
	private CtJobRequestHistDAO ctJobRequestHistDAO;

	/**
	 * 업무의뢰 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctJobRequestHistDAO.insertCtJobRequestHist(vo);
		return vo.getJobReqNo();
	}

	/**
	 * 업무의뢰 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		ctJobRequestHistDAO.updateCtJobRequestHist(vo);
	}

	/**
	 * 업무의뢰 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		ctJobRequestHistDAO.deleteCtJobRequestHist(vo);
	}

	/**
	 * 업무의뢰 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestHistVO
	 * @return 조회한 업무의뢰 변경이력
	 * @exception Exception
	 */
	@Override
	public CtJobRequestHistVO selectCtJobRequestHist(CtJobRequestHistVO vo) throws Exception {
		CtJobRequestHistVO resultVO = ctJobRequestHistDAO.selectCtJobRequestHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 업무의뢰 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtJobRequestHistList(CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestHistDAO.selectCtJobRequestHistList(searchVO);
	}

	/**
	 * 업무의뢰 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtJobRequestHistListTotCnt(CmmDefaultVO searchVO) {
		return ctJobRequestHistDAO.selectCtJobRequestHistListTotCnt(searchVO);
	}

}
