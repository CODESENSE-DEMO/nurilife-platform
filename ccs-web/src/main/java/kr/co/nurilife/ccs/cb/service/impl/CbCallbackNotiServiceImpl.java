package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbCallbackNotiService;
import kr.co.nurilife.ccs.cb.service.CbCallbackNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbCallbackNotiServiceImpl.java
 * @Description : 콜백 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     박지영         최초생성
 * @ 2018.04.08     김성훈         CSR-2018-0343 검색조건 기본값 변경
 * @ 2022.02.16     신미경         CSR-2022-0365 화면 항목 변경
 * @ 2023.08.19     이정민         CSR-2023-0861 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbCallbackNotiService")
public class CbCallbackNotiServiceImpl extends EgovAbstractServiceImpl implements CbCallbackNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackNotiServiceImpl.class);

	/** CbCallbackNotiDAO */
	@Resource(name = "cbCallbackNotiDAO")
	private CbCallbackNotiDAO cbCallbackNotiDAO;

	/**
	 * 콜백 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbCallbackNotiDAO.insertCbCallbackNoti(vo);
		return vo.getCallbackNo();
	}

	/**
	 * 콜백 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		cbCallbackNotiDAO.updateCbCallbackNoti(vo);
	}

	/**
	 * 콜백 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		cbCallbackNotiDAO.deleteCbCallbackNoti(vo);
	}

	/**
	 * 콜백 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackNotiVO
	 * @return 조회한 콜백 통지
	 * @exception Exception
	 */
	@Override
	public CbCallbackNotiVO selectCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		CbCallbackNotiVO resultVO = cbCallbackNotiDAO.selectCbCallbackNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜백 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbCallbackNotiList(CmmDefaultVO searchVO) throws Exception {
		return cbCallbackNotiDAO.selectCbCallbackNotiList(searchVO);
	}

	/**
	 * 콜백 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbCallbackNotiListTotCnt(CmmDefaultVO searchVO) {
		return cbCallbackNotiDAO.selectCbCallbackNotiListTotCnt(searchVO);
	}

}
