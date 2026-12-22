package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumReconService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactPremiumReconServiceImpl.java
 * @Description : 수입보험료팩트 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     박지영         최초생성
 * @ 2018.08.18     권혁진         CSR-2018-0116 정렬순서 변경
 * @ 2024.08.15     장혜린         CSR-2024-0257 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactPremiumReconService")
public class FtFactPremiumReconServiceImpl extends EgovAbstractServiceImpl implements FtFactPremiumReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumReconServiceImpl.class);

	/** FtFactPremiumReconMapper */
	@Resource(name = "ftFactPremiumReconMapper")
	private FtFactPremiumReconMapper ftFactPremiumReconMapper;

	/**
	 * 수입보험료팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactPremiumReconMapper.registFtFactPremiumRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 수입보험료팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception {
		ftFactPremiumReconMapper.modifyFtFactPremiumRecon(vo);
	}

	/**
	 * 수입보험료팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception {
		ftFactPremiumReconMapper.removeFtFactPremiumRecon(vo);
	}

	/**
	 * 수입보험료팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumReconVO
	 * @return 조회한 수입보험료팩트 대사
	 * @exception Exception
	 */
	@Override
	public FtFactPremiumReconVO retrieveFtFactPremiumRecon(FtFactPremiumReconVO vo) throws Exception {
		FtFactPremiumReconVO resultVO = ftFactPremiumReconMapper.retrieveFtFactPremiumRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수입보험료팩트 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactPremiumReconList(CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumReconMapper.retrieveFtFactPremiumReconList(searchVO);
	}

	/**
	 * 수입보험료팩트 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactPremiumReconListCnt(CmmDefaultVO searchVO) {
		return ftFactPremiumReconMapper.retrieveFtFactPremiumReconListCnt(searchVO);
	}

}
