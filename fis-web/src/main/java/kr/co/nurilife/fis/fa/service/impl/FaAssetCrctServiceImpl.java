package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetCrctService;
import kr.co.nurilife.fis.fa.service.FaAssetCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaAssetCrctServiceImpl.java
 * @Description : 고정자산 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     서준호         최초생성
 * @ 2016.06.13     한승우         CSR-2016-0114 금감원 지적사항 반영
 * @ 2017.08.21     황보람         CSR-2017-0723 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faAssetCrctService")
public class FaAssetCrctServiceImpl extends EgovAbstractServiceImpl implements FaAssetCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetCrctServiceImpl.class);

	/** FaAssetCrctDAO */
	@Resource(name = "faAssetCrctDAO")
	private FaAssetCrctDAO faAssetCrctDAO;

	/**
	 * 고정자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faAssetCrctDAO.insertFaAssetCrct(vo);
		return vo.getAssetNo();
	}

	/**
	 * 고정자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		faAssetCrctDAO.updateFaAssetCrct(vo);
	}

	/**
	 * 고정자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		faAssetCrctDAO.deleteFaAssetCrct(vo);
	}

	/**
	 * 고정자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetCrctVO
	 * @return 조회한 고정자산 정정
	 * @exception Exception
	 */
	@Override
	public FaAssetCrctVO selectFaAssetCrct(FaAssetCrctVO vo) throws Exception {
		FaAssetCrctVO resultVO = faAssetCrctDAO.selectFaAssetCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고정자산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaAssetCrctList(CmmDefaultVO searchVO) throws Exception {
		return faAssetCrctDAO.selectFaAssetCrctList(searchVO);
	}

	/**
	 * 고정자산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaAssetCrctListTotCnt(CmmDefaultVO searchVO) {
		return faAssetCrctDAO.selectFaAssetCrctListTotCnt(searchVO);
	}

}
