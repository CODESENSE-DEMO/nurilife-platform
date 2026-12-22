package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqHistService;
import kr.co.nurilife.fis.ap.service.ApPayReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApPayReqHistServiceImpl.java
 * @Description : 지급요청 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     최동욱         최초생성
 * @ 2015.01.05     최동욱         CSR-2015-0443 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apPayReqHistService")
public class ApPayReqHistServiceImpl extends EgovAbstractServiceImpl implements ApPayReqHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqHistServiceImpl.class);

	/** ApPayReqHistDAO */
	@Resource(name = "apPayReqHistDAO")
	private ApPayReqHistDAO apPayReqHistDAO;

	/**
	 * 지급요청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApPayReqHist(ApPayReqHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apPayReqHistDAO.insertApPayReqHist(vo);
		return vo.getPayReqNo();
	}

	/**
	 * 지급요청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApPayReqHist(ApPayReqHistVO vo) throws Exception {
		apPayReqHistDAO.updateApPayReqHist(vo);
	}

	/**
	 * 지급요청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApPayReqHist(ApPayReqHistVO vo) throws Exception {
		apPayReqHistDAO.deleteApPayReqHist(vo);
	}

	/**
	 * 지급요청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqHistVO
	 * @return 조회한 지급요청 변경이력
	 * @exception Exception
	 */
	@Override
	public ApPayReqHistVO selectApPayReqHist(ApPayReqHistVO vo) throws Exception {
		ApPayReqHistVO resultVO = apPayReqHistDAO.selectApPayReqHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지급요청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApPayReqHistList(CmmDefaultVO searchVO) throws Exception {
		return apPayReqHistDAO.selectApPayReqHistList(searchVO);
	}

	/**
	 * 지급요청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectApPayReqHistListTotCnt(CmmDefaultVO searchVO) {
		return apPayReqHistDAO.selectApPayReqHistListTotCnt(searchVO);
	}

}
