package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqNotiService;
import kr.co.nurilife.fis.ap.service.ApPayReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApPayReqNotiServiceImpl.java
 * @Description : 지급요청 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     신미경         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apPayReqNotiService")
public class ApPayReqNotiServiceImpl extends EgovAbstractServiceImpl implements ApPayReqNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqNotiServiceImpl.class);

	/** ApPayReqNotiDAO */
	@Resource(name = "apPayReqNotiDAO")
	private ApPayReqNotiDAO apPayReqNotiDAO;

	/**
	 * 지급요청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apPayReqNotiDAO.insertApPayReqNoti(vo);
		return vo.getPayReqNo();
	}

	/**
	 * 지급요청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		apPayReqNotiDAO.updateApPayReqNoti(vo);
	}

	/**
	 * 지급요청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		apPayReqNotiDAO.deleteApPayReqNoti(vo);
	}

	/**
	 * 지급요청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqNotiVO
	 * @return 조회한 지급요청 통지
	 * @exception Exception
	 */
	@Override
	public ApPayReqNotiVO selectApPayReqNoti(ApPayReqNotiVO vo) throws Exception {
		ApPayReqNotiVO resultVO = apPayReqNotiDAO.selectApPayReqNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지급요청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApPayReqNotiList(CmmDefaultVO searchVO) throws Exception {
		return apPayReqNotiDAO.selectApPayReqNotiList(searchVO);
	}

	/**
	 * 지급요청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectApPayReqNotiListTotCnt(CmmDefaultVO searchVO) {
		return apPayReqNotiDAO.selectApPayReqNotiListTotCnt(searchVO);
	}

}
