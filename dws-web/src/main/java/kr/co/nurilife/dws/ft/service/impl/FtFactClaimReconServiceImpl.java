package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimReconService;
import kr.co.nurilife.dws.ft.service.FtFactClaimReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactClaimReconServiceImpl.java
 * @Description : 보험금팩트 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     임재현         최초생성
 * @ 2024.09.26     김성훈         CSR-2024-0131 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactClaimReconService")
public class FtFactClaimReconServiceImpl extends EgovAbstractServiceImpl implements FtFactClaimReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimReconServiceImpl.class);

	/** FtFactClaimReconMapper */
	@Resource(name = "ftFactClaimReconMapper")
	private FtFactClaimReconMapper ftFactClaimReconMapper;

	/**
	 * 보험금팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactClaimReconMapper.registFtFactClaimRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 보험금팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception {
		ftFactClaimReconMapper.modifyFtFactClaimRecon(vo);
	}

	/**
	 * 보험금팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception {
		ftFactClaimReconMapper.removeFtFactClaimRecon(vo);
	}

	/**
	 * 보험금팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimReconVO
	 * @return 조회한 보험금팩트 대사
	 * @exception Exception
	 */
	@Override
	public FtFactClaimReconVO retrieveFtFactClaimRecon(FtFactClaimReconVO vo) throws Exception {
		FtFactClaimReconVO resultVO = ftFactClaimReconMapper.retrieveFtFactClaimRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금팩트 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactClaimReconList(CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimReconMapper.retrieveFtFactClaimReconList(searchVO);
	}

	/**
	 * 보험금팩트 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactClaimReconListCnt(CmmDefaultVO searchVO) {
		return ftFactClaimReconMapper.retrieveFtFactClaimReconListCnt(searchVO);
	}

}
