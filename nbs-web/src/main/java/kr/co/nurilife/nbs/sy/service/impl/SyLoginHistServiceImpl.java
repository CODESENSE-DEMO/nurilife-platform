package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.sy.service.SyLoginHistService;
import kr.co.nurilife.nbs.sy.service.SyLoginHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyLoginHistServiceImpl.java
 * @Description : 접속이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     신미경         최초생성
 * @ 2013.06.26     윤태식         CSR-2013-0603 컬럼 추가에 따른 수정
 * @ 2016.05.24     장혜린         CSR-2016-0166 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("syLoginHistService")
public class SyLoginHistServiceImpl extends EgovAbstractServiceImpl implements SyLoginHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyLoginHistServiceImpl.class);

	/** SyLoginHistDAO */
	@Resource(name = "syLoginHistDAO")
	private SyLoginHistDAO syLoginHistDAO;

	/**
	 * 접속이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyLoginHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSyLoginHist(SyLoginHistVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		syLoginHistDAO.insertSyLoginHist(vo);
		return vo.getLoginSn();
	}

	/**
	 * 접속이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyLoginHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSyLoginHist(SyLoginHistVO vo) throws Exception {
		syLoginHistDAO.updateSyLoginHist(vo);
	}

	/**
	 * 접속이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyLoginHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSyLoginHist(SyLoginHistVO vo) throws Exception {
		syLoginHistDAO.deleteSyLoginHist(vo);
	}

	/**
	 * 접속이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyLoginHistVO
	 * @return 조회한 접속이력
	 * @exception Exception
	 */
	@Override
	public SyLoginHistVO selectSyLoginHist(SyLoginHistVO vo) throws Exception {
		SyLoginHistVO resultVO = syLoginHistDAO.selectSyLoginHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 접속이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 접속이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSyLoginHistList(CmmDefaultVO searchVO) throws Exception {
		return syLoginHistDAO.selectSyLoginHistList(searchVO);
	}

	/**
	 * 접속이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 접속이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectSyLoginHistListTotCnt(CmmDefaultVO searchVO) {
		return syLoginHistDAO.selectSyLoginHistListTotCnt(searchVO);
	}

}
