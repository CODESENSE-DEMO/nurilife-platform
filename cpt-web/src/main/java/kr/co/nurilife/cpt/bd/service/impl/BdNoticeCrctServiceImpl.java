package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeCrctService;
import kr.co.nurilife.cpt.bd.service.BdNoticeCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdNoticeCrctServiceImpl.java
 * @Description : 공지사항 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     권혁진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdNoticeCrctService")
public class BdNoticeCrctServiceImpl extends EgovAbstractServiceImpl implements BdNoticeCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeCrctServiceImpl.class);

	/** BdNoticeCrctMapper */
	@Resource(name = "bdNoticeCrctMapper")
	private BdNoticeCrctMapper bdNoticeCrctMapper;

	/**
	 * 공지사항 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdNoticeCrct(BdNoticeCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdNoticeCrctMapper.registBdNoticeCrct(vo);
		return vo.getNoticeNo();
	}

	/**
	 * 공지사항 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdNoticeCrct(BdNoticeCrctVO vo) throws Exception {
		bdNoticeCrctMapper.modifyBdNoticeCrct(vo);
	}

	/**
	 * 공지사항 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdNoticeCrct(BdNoticeCrctVO vo) throws Exception {
		bdNoticeCrctMapper.removeBdNoticeCrct(vo);
	}

	/**
	 * 공지사항 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeCrctVO
	 * @return 조회한 공지사항 정정
	 * @exception Exception
	 */
	@Override
	public BdNoticeCrctVO retrieveBdNoticeCrct(BdNoticeCrctVO vo) throws Exception {
		BdNoticeCrctVO resultVO = bdNoticeCrctMapper.retrieveBdNoticeCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공지사항 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdNoticeCrctList(CmmDefaultVO searchVO) throws Exception {
		return bdNoticeCrctMapper.retrieveBdNoticeCrctList(searchVO);
	}

	/**
	 * 공지사항 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdNoticeCrctListCnt(CmmDefaultVO searchVO) {
		return bdNoticeCrctMapper.retrieveBdNoticeCrctListCnt(searchVO);
	}

}
