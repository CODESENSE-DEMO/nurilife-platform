package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdBannerAtchService;
import kr.co.nurilife.cpt.bd.service.BdBannerAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdBannerAtchServiceImpl.java
 * @Description : 배너 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     김성훈         최초생성
 * @ 2023.07.15     황보람         CSR-2023-0151 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdBannerAtchService")
public class BdBannerAtchServiceImpl extends EgovAbstractServiceImpl implements BdBannerAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerAtchServiceImpl.class);

	/** BdBannerAtchMapper */
	@Resource(name = "bdBannerAtchMapper")
	private BdBannerAtchMapper bdBannerAtchMapper;

	/**
	 * 배너 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdBannerAtch(BdBannerAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdBannerAtchMapper.registBdBannerAtch(vo);
		return vo.getBannerNo();
	}

	/**
	 * 배너 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdBannerAtch(BdBannerAtchVO vo) throws Exception {
		bdBannerAtchMapper.modifyBdBannerAtch(vo);
	}

	/**
	 * 배너 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdBannerAtch(BdBannerAtchVO vo) throws Exception {
		bdBannerAtchMapper.removeBdBannerAtch(vo);
	}

	/**
	 * 배너 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerAtchVO
	 * @return 조회한 배너 첨부
	 * @exception Exception
	 */
	@Override
	public BdBannerAtchVO retrieveBdBannerAtch(BdBannerAtchVO vo) throws Exception {
		BdBannerAtchVO resultVO = bdBannerAtchMapper.retrieveBdBannerAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배너 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdBannerAtchList(CmmDefaultVO searchVO) throws Exception {
		return bdBannerAtchMapper.retrieveBdBannerAtchList(searchVO);
	}

	/**
	 * 배너 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdBannerAtchListCnt(CmmDefaultVO searchVO) {
		return bdBannerAtchMapper.retrieveBdBannerAtchListCnt(searchVO);
	}

}
