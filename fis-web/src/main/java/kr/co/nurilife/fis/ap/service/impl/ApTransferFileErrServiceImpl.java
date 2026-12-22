package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileErrService;
import kr.co.nurilife.fis.ap.service.ApTransferFileErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApTransferFileErrServiceImpl.java
 * @Description : 이체파일 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     박지영         최초생성
 * @ 2013.05.06     이정민         CSR-2013-0325 상품 개정 반영
 * @ 2013.07.06     윤태식         CSR-2013-0547 성능 개선(인덱스 힌트 추가)
 * @ 2022.04.05     윤태식         CSR-2022-0828 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apTransferFileErrService")
public class ApTransferFileErrServiceImpl extends EgovAbstractServiceImpl implements ApTransferFileErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileErrServiceImpl.class);

	/** ApTransferFileErrDAO */
	@Resource(name = "apTransferFileErrDAO")
	private ApTransferFileErrDAO apTransferFileErrDAO;

	/**
	 * 이체파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apTransferFileErrDAO.insertApTransferFileErr(vo);
		return vo.getTransferNo();
	}

	/**
	 * 이체파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		apTransferFileErrDAO.updateApTransferFileErr(vo);
	}

	/**
	 * 이체파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		apTransferFileErrDAO.deleteApTransferFileErr(vo);
	}

	/**
	 * 이체파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileErrVO
	 * @return 조회한 이체파일 오류
	 * @exception Exception
	 */
	@Override
	public ApTransferFileErrVO selectApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		ApTransferFileErrVO resultVO = apTransferFileErrDAO.selectApTransferFileErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이체파일 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApTransferFileErrList(CmmDefaultVO searchVO) throws Exception {
		return apTransferFileErrDAO.selectApTransferFileErrList(searchVO);
	}

	/**
	 * 이체파일 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectApTransferFileErrListTotCnt(CmmDefaultVO searchVO) {
		return apTransferFileErrDAO.selectApTransferFileErrListTotCnt(searchVO);
	}

}
