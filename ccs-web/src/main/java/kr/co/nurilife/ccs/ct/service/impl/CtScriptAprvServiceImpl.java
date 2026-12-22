package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtScriptAprvService;
import kr.co.nurilife.ccs.ct.service.CtScriptAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtScriptAprvServiceImpl.java
 * @Description : 상담스크립트 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     정수진         최초생성
 * @ 2014.10.08     장혜린         CSR-2014-0818 권한 체크 추가
 * @ 2014.12.15     신미경         CSR-2014-0868 컬럼 추가에 따른 수정
 * @ 2015.04.27     서준호         CSR-2015-0292 화면 항목 변경
 * @ 2020.06.21     이정민         CSR-2020-0685 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctScriptAprvService")
public class CtScriptAprvServiceImpl extends EgovAbstractServiceImpl implements CtScriptAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptAprvServiceImpl.class);

	/** CtScriptAprvDAO */
	@Resource(name = "ctScriptAprvDAO")
	private CtScriptAprvDAO ctScriptAprvDAO;

	/**
	 * 상담스크립트 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctScriptAprvDAO.insertCtScriptAprv(vo);
		return vo.getScriptNo();
	}

	/**
	 * 상담스크립트 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		ctScriptAprvDAO.updateCtScriptAprv(vo);
	}

	/**
	 * 상담스크립트 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		ctScriptAprvDAO.deleteCtScriptAprv(vo);
	}

	/**
	 * 상담스크립트 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAprvVO
	 * @return 조회한 상담스크립트 결재
	 * @exception Exception
	 */
	@Override
	public CtScriptAprvVO selectCtScriptAprv(CtScriptAprvVO vo) throws Exception {
		CtScriptAprvVO resultVO = ctScriptAprvDAO.selectCtScriptAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담스크립트 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtScriptAprvList(CmmDefaultVO searchVO) throws Exception {
		return ctScriptAprvDAO.selectCtScriptAprvList(searchVO);
	}

	/**
	 * 상담스크립트 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtScriptAprvListTotCnt(CmmDefaultVO searchVO) {
		return ctScriptAprvDAO.selectCtScriptAprvListTotCnt(searchVO);
	}

}
