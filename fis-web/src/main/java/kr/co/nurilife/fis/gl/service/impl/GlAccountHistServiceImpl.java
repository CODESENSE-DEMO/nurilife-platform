package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountHistService;
import kr.co.nurilife.fis.gl.service.GlAccountHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlAccountHistServiceImpl.java
 * @Description : 계정과목 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     신미경         최초생성
 * @ 2014.09.07     최동욱         CSR-2014-0479 화면 항목 변경
 * @ 2014.09.26     김성훈         CSR-2014-0347 권한 체크 추가
 * @ 2017.02.01     박지영         CSR-2017-0880 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glAccountHistService")
public class GlAccountHistServiceImpl extends EgovAbstractServiceImpl implements GlAccountHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountHistServiceImpl.class);

	/** GlAccountHistDAO */
	@Resource(name = "glAccountHistDAO")
	private GlAccountHistDAO glAccountHistDAO;

	/**
	 * 계정과목 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlAccountHist(GlAccountHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glAccountHistDAO.insertGlAccountHist(vo);
		return vo.getAcctCd();
	}

	/**
	 * 계정과목 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlAccountHist(GlAccountHistVO vo) throws Exception {
		glAccountHistDAO.updateGlAccountHist(vo);
	}

	/**
	 * 계정과목 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlAccountHist(GlAccountHistVO vo) throws Exception {
		glAccountHistDAO.deleteGlAccountHist(vo);
	}

	/**
	 * 계정과목 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountHistVO
	 * @return 조회한 계정과목 변경이력
	 * @exception Exception
	 */
	@Override
	public GlAccountHistVO selectGlAccountHist(GlAccountHistVO vo) throws Exception {
		GlAccountHistVO resultVO = glAccountHistDAO.selectGlAccountHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계정과목 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlAccountHistList(CmmDefaultVO searchVO) throws Exception {
		return glAccountHistDAO.selectGlAccountHistList(searchVO);
	}

	/**
	 * 계정과목 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlAccountHistListTotCnt(CmmDefaultVO searchVO) {
		return glAccountHistDAO.selectGlAccountHistListTotCnt(searchVO);
	}

}
