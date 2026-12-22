package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactAgentCrctService;
import kr.co.nurilife.dws.ft.service.FtFactAgentCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactAgentCrctServiceImpl.java
 * @Description : 설계사실적팩트 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     윤태식         최초생성
 * @ 2018.05.04     권혁진         CSR-2018-0250 컬럼 추가에 따른 수정
 * @ 2018.05.11     이정민         CSR-2018-0776 금감원 지적사항 반영
 * @ 2020.11.26     이정민         CSR-2020-0430 금감원 지적사항 반영
 * @ 2022.03.22     오지은         CSR-2022-0599 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactAgentCrctService")
public class FtFactAgentCrctServiceImpl extends EgovAbstractServiceImpl implements FtFactAgentCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentCrctServiceImpl.class);

	/** FtFactAgentCrctMapper */
	@Resource(name = "ftFactAgentCrctMapper")
	private FtFactAgentCrctMapper ftFactAgentCrctMapper;

	/**
	 * 설계사실적팩트 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactAgentCrctMapper.registFtFactAgentCrct(vo);
		return vo.getFactAgentNo();
	}

	/**
	 * 설계사실적팩트 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception {
		ftFactAgentCrctMapper.modifyFtFactAgentCrct(vo);
	}

	/**
	 * 설계사실적팩트 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception {
		ftFactAgentCrctMapper.removeFtFactAgentCrct(vo);
	}

	/**
	 * 설계사실적팩트 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentCrctVO
	 * @return 조회한 설계사실적팩트 정정
	 * @exception Exception
	 */
	@Override
	public FtFactAgentCrctVO retrieveFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception {
		FtFactAgentCrctVO resultVO = ftFactAgentCrctMapper.retrieveFtFactAgentCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 설계사실적팩트 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactAgentCrctList(CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentCrctMapper.retrieveFtFactAgentCrctList(searchVO);
	}

	/**
	 * 설계사실적팩트 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactAgentCrctListCnt(CmmDefaultVO searchVO) {
		return ftFactAgentCrctMapper.retrieveFtFactAgentCrctListCnt(searchVO);
	}

}
