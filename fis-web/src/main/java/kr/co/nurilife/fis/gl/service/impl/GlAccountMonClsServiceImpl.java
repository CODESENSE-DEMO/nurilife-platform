package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountMonClsService;
import kr.co.nurilife.fis.gl.service.GlAccountMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlAccountMonClsServiceImpl.java
 * @Description : 계정과목 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     한승우         최초생성
 * @ 2013.03.25     김성훈         CSR-2013-0494 불필요 로그 정리
 * @ 2018.10.10     장혜린         CSR-2018-0238 화면 항목 변경
 * @ 2022.08.02     최동욱         CSR-2022-0259 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glAccountMonClsService")
public class GlAccountMonClsServiceImpl extends EgovAbstractServiceImpl implements GlAccountMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountMonClsServiceImpl.class);

	/** GlAccountMonClsDAO */
	@Resource(name = "glAccountMonClsDAO")
	private GlAccountMonClsDAO glAccountMonClsDAO;

	/**
	 * 계정과목 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glAccountMonClsDAO.insertGlAccountMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 계정과목 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		glAccountMonClsDAO.updateGlAccountMonCls(vo);
	}

	/**
	 * 계정과목 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		glAccountMonClsDAO.deleteGlAccountMonCls(vo);
	}

	/**
	 * 계정과목 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountMonClsVO
	 * @return 조회한 계정과목 월마감
	 * @exception Exception
	 */
	@Override
	public GlAccountMonClsVO selectGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		GlAccountMonClsVO resultVO = glAccountMonClsDAO.selectGlAccountMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계정과목 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlAccountMonClsList(CmmDefaultVO searchVO) throws Exception {
		return glAccountMonClsDAO.selectGlAccountMonClsList(searchVO);
	}

	/**
	 * 계정과목 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlAccountMonClsListTotCnt(CmmDefaultVO searchVO) {
		return glAccountMonClsDAO.selectGlAccountMonClsListTotCnt(searchVO);
	}

}
