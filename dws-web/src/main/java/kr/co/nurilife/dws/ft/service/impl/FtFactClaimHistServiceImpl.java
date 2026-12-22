package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimHistService;
import kr.co.nurilife.dws.ft.service.FtFactClaimHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactClaimHistServiceImpl.java
 * @Description : 보험금팩트 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     최동욱         최초생성
 * @ 2019.11.28     김성훈         CSR-2019-0578 검색조건 기본값 변경
 * @ 2021.07.09     임재현         CSR-2021-0738 화면 항목 변경
 * @ 2024.04.12     임재현         CSR-2024-0770 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactClaimHistService")
public class FtFactClaimHistServiceImpl extends EgovAbstractServiceImpl implements FtFactClaimHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimHistServiceImpl.class);

	/** FtFactClaimHistMapper */
	@Resource(name = "ftFactClaimHistMapper")
	private FtFactClaimHistMapper ftFactClaimHistMapper;

	/**
	 * 보험금팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactClaimHist(FtFactClaimHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactClaimHistMapper.registFtFactClaimHist(vo);
		return vo.getFactClaimNo();
	}

	/**
	 * 보험금팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactClaimHist(FtFactClaimHistVO vo) throws Exception {
		ftFactClaimHistMapper.modifyFtFactClaimHist(vo);
	}

	/**
	 * 보험금팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactClaimHist(FtFactClaimHistVO vo) throws Exception {
		ftFactClaimHistMapper.removeFtFactClaimHist(vo);
	}

	/**
	 * 보험금팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimHistVO
	 * @return 조회한 보험금팩트 변경이력
	 * @exception Exception
	 */
	@Override
	public FtFactClaimHistVO retrieveFtFactClaimHist(FtFactClaimHistVO vo) throws Exception {
		FtFactClaimHistVO resultVO = ftFactClaimHistMapper.retrieveFtFactClaimHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactClaimHistList(CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimHistMapper.retrieveFtFactClaimHistList(searchVO);
	}

	/**
	 * 보험금팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactClaimHistListCnt(CmmDefaultVO searchVO) {
		return ftFactClaimHistMapper.retrieveFtFactClaimHistListCnt(searchVO);
	}

}
