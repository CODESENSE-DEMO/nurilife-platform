package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeAprvService;
import kr.co.nurilife.cpt.bd.service.BdNoticeAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdNoticeAprvServiceImpl.java
 * @Description : 공지사항 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     윤태식         최초생성
 * @ 2019.02.22     이정민         CSR-2019-0021 페이징 오류 수정
 * @ 2020.11.20     윤태식         CSR-2020-0800 검색조건 기본값 변경
 * @ 2022.05.19     신미경         CSR-2022-0585 상품 개정 반영
 * @ 2024.10.01     권혁진         CSR-2024-0286 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdNoticeAprvService")
public class BdNoticeAprvServiceImpl extends EgovAbstractServiceImpl implements BdNoticeAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeAprvServiceImpl.class);

	/** BdNoticeAprvMapper */
	@Resource(name = "bdNoticeAprvMapper")
	private BdNoticeAprvMapper bdNoticeAprvMapper;

	/**
	 * 공지사항 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdNoticeAprv(BdNoticeAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdNoticeAprvMapper.registBdNoticeAprv(vo);
		return vo.getNoticeNo();
	}

	/**
	 * 공지사항 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdNoticeAprv(BdNoticeAprvVO vo) throws Exception {
		bdNoticeAprvMapper.modifyBdNoticeAprv(vo);
	}

	/**
	 * 공지사항 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdNoticeAprv(BdNoticeAprvVO vo) throws Exception {
		bdNoticeAprvMapper.removeBdNoticeAprv(vo);
	}

	/**
	 * 공지사항 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeAprvVO
	 * @return 조회한 공지사항 결재
	 * @exception Exception
	 */
	@Override
	public BdNoticeAprvVO retrieveBdNoticeAprv(BdNoticeAprvVO vo) throws Exception {
		BdNoticeAprvVO resultVO = bdNoticeAprvMapper.retrieveBdNoticeAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공지사항 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdNoticeAprvList(CmmDefaultVO searchVO) throws Exception {
		return bdNoticeAprvMapper.retrieveBdNoticeAprvList(searchVO);
	}

	/**
	 * 공지사항 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdNoticeAprvListCnt(CmmDefaultVO searchVO) {
		return bdNoticeAprvMapper.retrieveBdNoticeAprvListCnt(searchVO);
	}

}
