package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqDtlService;
import kr.co.nurilife.fis.ap.service.ApPayReqDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApPayReqDtlServiceImpl.java
 * @Description : 지급요청 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     한승우         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apPayReqDtlService")
public class ApPayReqDtlServiceImpl extends EgovAbstractServiceImpl implements ApPayReqDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqDtlServiceImpl.class);

	/** ApPayReqDtlDAO */
	@Resource(name = "apPayReqDtlDAO")
	private ApPayReqDtlDAO apPayReqDtlDAO;

	/**
	 * 지급요청 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apPayReqDtlDAO.insertApPayReqDtl(vo);
		return vo.getPayReqNo();
	}

	/**
	 * 지급요청 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		apPayReqDtlDAO.updateApPayReqDtl(vo);
	}

	/**
	 * 지급요청 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		apPayReqDtlDAO.deleteApPayReqDtl(vo);
	}

	/**
	 * 지급요청 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqDtlVO
	 * @return 조회한 지급요청 상세
	 * @exception Exception
	 */
	@Override
	public ApPayReqDtlVO selectApPayReqDtl(ApPayReqDtlVO vo) throws Exception {
		ApPayReqDtlVO resultVO = apPayReqDtlDAO.selectApPayReqDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지급요청 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApPayReqDtlList(CmmDefaultVO searchVO) throws Exception {
		return apPayReqDtlDAO.selectApPayReqDtlList(searchVO);
	}

	/**
	 * 지급요청 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectApPayReqDtlListTotCnt(CmmDefaultVO searchVO) {
		return apPayReqDtlDAO.selectApPayReqDtlListTotCnt(searchVO);
	}

}
