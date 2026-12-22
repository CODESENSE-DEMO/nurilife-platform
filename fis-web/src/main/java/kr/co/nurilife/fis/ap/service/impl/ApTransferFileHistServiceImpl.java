package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileHistService;
import kr.co.nurilife.fis.ap.service.ApTransferFileHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApTransferFileHistServiceImpl.java
 * @Description : 이체파일 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     최동욱         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apTransferFileHistService")
public class ApTransferFileHistServiceImpl extends EgovAbstractServiceImpl implements ApTransferFileHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileHistServiceImpl.class);

	/** ApTransferFileHistDAO */
	@Resource(name = "apTransferFileHistDAO")
	private ApTransferFileHistDAO apTransferFileHistDAO;

	/**
	 * 이체파일 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apTransferFileHistDAO.insertApTransferFileHist(vo);
		return vo.getTransferNo();
	}

	/**
	 * 이체파일 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		apTransferFileHistDAO.updateApTransferFileHist(vo);
	}

	/**
	 * 이체파일 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		apTransferFileHistDAO.deleteApTransferFileHist(vo);
	}

	/**
	 * 이체파일 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileHistVO
	 * @return 조회한 이체파일 변경이력
	 * @exception Exception
	 */
	@Override
	public ApTransferFileHistVO selectApTransferFileHist(ApTransferFileHistVO vo) throws Exception {
		ApTransferFileHistVO resultVO = apTransferFileHistDAO.selectApTransferFileHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이체파일 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApTransferFileHistList(CmmDefaultVO searchVO) throws Exception {
		return apTransferFileHistDAO.selectApTransferFileHistList(searchVO);
	}

	/**
	 * 이체파일 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectApTransferFileHistListTotCnt(CmmDefaultVO searchVO) {
		return apTransferFileHistDAO.selectApTransferFileHistListTotCnt(searchVO);
	}

}
