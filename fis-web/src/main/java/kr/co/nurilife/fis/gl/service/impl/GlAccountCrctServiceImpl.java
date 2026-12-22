package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountCrctService;
import kr.co.nurilife.fis.gl.service.GlAccountCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlAccountCrctServiceImpl.java
 * @Description : 계정과목 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     신미경         최초생성
 * @ 2015.01.14     신미경         CSR-2015-0106 불필요 로그 정리
 * @ 2015.04.16     오지은         CSR-2015-0560 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glAccountCrctService")
public class GlAccountCrctServiceImpl extends EgovAbstractServiceImpl implements GlAccountCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountCrctServiceImpl.class);

	/** GlAccountCrctDAO */
	@Resource(name = "glAccountCrctDAO")
	private GlAccountCrctDAO glAccountCrctDAO;

	/**
	 * 계정과목 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glAccountCrctDAO.insertGlAccountCrct(vo);
		return vo.getAcctCd();
	}

	/**
	 * 계정과목 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		glAccountCrctDAO.updateGlAccountCrct(vo);
	}

	/**
	 * 계정과목 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		glAccountCrctDAO.deleteGlAccountCrct(vo);
	}

	/**
	 * 계정과목 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountCrctVO
	 * @return 조회한 계정과목 정정
	 * @exception Exception
	 */
	@Override
	public GlAccountCrctVO selectGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		GlAccountCrctVO resultVO = glAccountCrctDAO.selectGlAccountCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계정과목 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlAccountCrctList(CmmDefaultVO searchVO) throws Exception {
		return glAccountCrctDAO.selectGlAccountCrctList(searchVO);
	}

	/**
	 * 계정과목 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlAccountCrctListTotCnt(CmmDefaultVO searchVO) {
		return glAccountCrctDAO.selectGlAccountCrctListTotCnt(searchVO);
	}

}
