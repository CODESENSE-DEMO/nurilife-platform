package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountAprvService;
import kr.co.nurilife.fis.gl.service.GlAccountAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlAccountAprvServiceImpl.java
 * @Description : 계정과목 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     정수진         최초생성
 * @ 2017.07.15     임재현         CSR-2017-0275 운영 오류 수정
 * @ 2018.08.19     이정민         CSR-2018-0368 컬럼 추가에 따른 수정
 * @ 2021.11.25     김성훈         CSR-2021-0461 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glAccountAprvService")
public class GlAccountAprvServiceImpl extends EgovAbstractServiceImpl implements GlAccountAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountAprvServiceImpl.class);

	/** GlAccountAprvDAO */
	@Resource(name = "glAccountAprvDAO")
	private GlAccountAprvDAO glAccountAprvDAO;

	/**
	 * 계정과목 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glAccountAprvDAO.insertGlAccountAprv(vo);
		return vo.getAcctCd();
	}

	/**
	 * 계정과목 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		glAccountAprvDAO.updateGlAccountAprv(vo);
	}

	/**
	 * 계정과목 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		glAccountAprvDAO.deleteGlAccountAprv(vo);
	}

	/**
	 * 계정과목 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountAprvVO
	 * @return 조회한 계정과목 결재
	 * @exception Exception
	 */
	@Override
	public GlAccountAprvVO selectGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		GlAccountAprvVO resultVO = glAccountAprvDAO.selectGlAccountAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계정과목 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlAccountAprvList(CmmDefaultVO searchVO) throws Exception {
		return glAccountAprvDAO.selectGlAccountAprvList(searchVO);
	}

	/**
	 * 계정과목 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlAccountAprvListTotCnt(CmmDefaultVO searchVO) {
		return glAccountAprvDAO.selectGlAccountAprvListTotCnt(searchVO);
	}

}
