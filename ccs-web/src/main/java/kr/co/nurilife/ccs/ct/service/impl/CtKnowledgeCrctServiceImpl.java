package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeCrctService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtKnowledgeCrctServiceImpl.java
 * @Description : 지식정보 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     최동욱         최초생성
 * @ 2018.10.07     김성훈         CSR-2018-0562 금감원 지적사항 반영
 * @ 2019.07.16     김성훈         CSR-2019-0299 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctKnowledgeCrctService")
public class CtKnowledgeCrctServiceImpl extends EgovAbstractServiceImpl implements CtKnowledgeCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeCrctServiceImpl.class);

	/** CtKnowledgeCrctDAO */
	@Resource(name = "ctKnowledgeCrctDAO")
	private CtKnowledgeCrctDAO ctKnowledgeCrctDAO;

	/**
	 * 지식정보 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctKnowledgeCrctDAO.insertCtKnowledgeCrct(vo);
		return vo.getKnowNo();
	}

	/**
	 * 지식정보 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		ctKnowledgeCrctDAO.updateCtKnowledgeCrct(vo);
	}

	/**
	 * 지식정보 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		ctKnowledgeCrctDAO.deleteCtKnowledgeCrct(vo);
	}

	/**
	 * 지식정보 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeCrctVO
	 * @return 조회한 지식정보 정정
	 * @exception Exception
	 */
	@Override
	public CtKnowledgeCrctVO selectCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		CtKnowledgeCrctVO resultVO = ctKnowledgeCrctDAO.selectCtKnowledgeCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지식정보 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtKnowledgeCrctList(CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeCrctDAO.selectCtKnowledgeCrctList(searchVO);
	}

	/**
	 * 지식정보 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtKnowledgeCrctListTotCnt(CmmDefaultVO searchVO) {
		return ctKnowledgeCrctDAO.selectCtKnowledgeCrctListTotCnt(searchVO);
	}

}
