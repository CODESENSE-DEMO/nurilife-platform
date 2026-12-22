package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimOrgReconService;
import kr.co.nurilife.dws.dm.service.DmDimOrgReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimOrgReconServiceImpl.java
 * @Description : 조직차원 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     신미경         최초생성
 * @ 2021.08.02     신미경         CSR-2021-0200 예외처리 보완
 * @ 2022.04.16     박지영         CSR-2022-0412 개인정보 마스킹 적용
 * @ 2023.02.14     임재현         CSR-2023-0789 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimOrgReconService")
public class DmDimOrgReconServiceImpl extends EgovAbstractServiceImpl implements DmDimOrgReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgReconServiceImpl.class);

	/** DmDimOrgReconMapper */
	@Resource(name = "dmDimOrgReconMapper")
	private DmDimOrgReconMapper dmDimOrgReconMapper;

	/**
	 * 조직차원 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimOrgReconMapper.registDmDimOrgRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 조직차원 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception {
		dmDimOrgReconMapper.modifyDmDimOrgRecon(vo);
	}

	/**
	 * 조직차원 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception {
		dmDimOrgReconMapper.removeDmDimOrgRecon(vo);
	}

	/**
	 * 조직차원 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgReconVO
	 * @return 조회한 조직차원 대사
	 * @exception Exception
	 */
	@Override
	public DmDimOrgReconVO retrieveDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception {
		DmDimOrgReconVO resultVO = dmDimOrgReconMapper.retrieveDmDimOrgRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 조직차원 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimOrgReconList(CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgReconMapper.retrieveDmDimOrgReconList(searchVO);
	}

	/**
	 * 조직차원 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimOrgReconListCnt(CmmDefaultVO searchVO) {
		return dmDimOrgReconMapper.retrieveDmDimOrgReconListCnt(searchVO);
	}

}
