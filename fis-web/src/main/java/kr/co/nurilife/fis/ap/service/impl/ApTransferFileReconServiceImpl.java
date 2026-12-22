package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileReconService;
import kr.co.nurilife.fis.ap.service.ApTransferFileReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApTransferFileReconServiceImpl.java
 * @Description : 이체파일 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     강민호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apTransferFileReconService")
public class ApTransferFileReconServiceImpl extends EgovAbstractServiceImpl implements ApTransferFileReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileReconServiceImpl.class);

	/** ApTransferFileReconDAO */
	@Resource(name = "apTransferFileReconDAO")
	private ApTransferFileReconDAO apTransferFileReconDAO;

	/**
	 * 이체파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apTransferFileReconDAO.insertApTransferFileRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 이체파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		apTransferFileReconDAO.updateApTransferFileRecon(vo);
	}

	/**
	 * 이체파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		apTransferFileReconDAO.deleteApTransferFileRecon(vo);
	}

	/**
	 * 이체파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileReconVO
	 * @return 조회한 이체파일 대사
	 * @exception Exception
	 */
	@Override
	public ApTransferFileReconVO selectApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		ApTransferFileReconVO resultVO = apTransferFileReconDAO.selectApTransferFileRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이체파일 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApTransferFileReconList(CmmDefaultVO searchVO) throws Exception {
		return apTransferFileReconDAO.selectApTransferFileReconList(searchVO);
	}

	/**
	 * 이체파일 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectApTransferFileReconListTotCnt(CmmDefaultVO searchVO) {
		return apTransferFileReconDAO.selectApTransferFileReconListTotCnt(searchVO);
	}

}
