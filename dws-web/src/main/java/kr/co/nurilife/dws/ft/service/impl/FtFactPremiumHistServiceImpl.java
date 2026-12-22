package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumHistService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactPremiumHistServiceImpl.java
 * @Description : 수입보험료팩트 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     조은비         최초생성
 * @ 2022.06.16     박지영         CSR-2022-0533 권한 체크 추가
 * @ 2022.11.22     강민호         CSR-2022-0813 화면 항목 변경
 * @ 2024.10.28     이정민         CSR-2024-0084 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactPremiumHistService")
public class FtFactPremiumHistServiceImpl extends EgovAbstractServiceImpl implements FtFactPremiumHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumHistServiceImpl.class);

	/** FtFactPremiumHistMapper */
	@Resource(name = "ftFactPremiumHistMapper")
	private FtFactPremiumHistMapper ftFactPremiumHistMapper;

	/**
	 * 수입보험료팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactPremiumHistMapper.registFtFactPremiumHist(vo);
		return vo.getFactPremNo();
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception {
		ftFactPremiumHistMapper.modifyFtFactPremiumHist(vo);
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception {
		ftFactPremiumHistMapper.removeFtFactPremiumHist(vo);
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumHistVO
	 * @return 조회한 수입보험료팩트 변경이력
	 * @exception Exception
	 */
	@Override
	public FtFactPremiumHistVO retrieveFtFactPremiumHist(FtFactPremiumHistVO vo) throws Exception {
		FtFactPremiumHistVO resultVO = ftFactPremiumHistMapper.retrieveFtFactPremiumHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수입보험료팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactPremiumHistList(CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumHistMapper.retrieveFtFactPremiumHistList(searchVO);
	}

	/**
	 * 수입보험료팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactPremiumHistListCnt(CmmDefaultVO searchVO) {
		return ftFactPremiumHistMapper.retrieveFtFactPremiumHistListCnt(searchVO);
	}

}
