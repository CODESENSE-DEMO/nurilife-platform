package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.sy.service.SyNoticeService;
import kr.co.nurilife.nbs.sy.service.SyNoticeVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyNoticeServiceImpl.java
 * @Description : 공지사항 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     오지은         최초생성
 * @ 2022.12.16     신미경         CSR-2022-0365 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("syNoticeService")
public class SyNoticeServiceImpl extends EgovAbstractServiceImpl implements SyNoticeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyNoticeServiceImpl.class);

	/** SyNoticeDAO */
	@Resource(name = "syNoticeDAO")
	private SyNoticeDAO syNoticeDAO;

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyNoticeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSyNotice(SyNoticeVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		syNoticeDAO.insertSyNotice(vo);
		return vo.getNttId();
	}

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSyNotice(SyNoticeVO vo) throws Exception {
		syNoticeDAO.updateSyNotice(vo);
	}

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSyNotice(SyNoticeVO vo) throws Exception {
		syNoticeDAO.deleteSyNotice(vo);
	}

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyNoticeVO
	 * @return 조회한 공지사항
	 * @exception Exception
	 */
	@Override
	public SyNoticeVO selectSyNotice(SyNoticeVO vo) throws Exception {
		SyNoticeVO resultVO = syNoticeDAO.selectSyNotice(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSyNoticeList(CmmDefaultVO searchVO) throws Exception {
		return syNoticeDAO.selectSyNoticeList(searchVO);
	}

	/**
	 * 공지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 총 갯수
	 * @exception
	 */
	@Override
	public int selectSyNoticeListTotCnt(CmmDefaultVO searchVO) {
		return syNoticeDAO.selectSyNoticeListTotCnt(searchVO);
	}

}
