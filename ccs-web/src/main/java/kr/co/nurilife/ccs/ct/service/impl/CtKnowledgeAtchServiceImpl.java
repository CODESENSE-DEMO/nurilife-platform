package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAtchService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtKnowledgeAtchServiceImpl.java
 * @Description : 지식정보 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     장혜린         최초생성
 * @ 2018.02.12     강민호         CSR-2018-0045 권한 체크 추가
 * @ 2022.04.19     김성훈         CSR-2022-0412 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctKnowledgeAtchService")
public class CtKnowledgeAtchServiceImpl extends EgovAbstractServiceImpl implements CtKnowledgeAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeAtchServiceImpl.class);

	/** CtKnowledgeAtchDAO */
	@Resource(name = "ctKnowledgeAtchDAO")
	private CtKnowledgeAtchDAO ctKnowledgeAtchDAO;

	/**
	 * 지식정보 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctKnowledgeAtchDAO.insertCtKnowledgeAtch(vo);
		return vo.getKnowNo();
	}

	/**
	 * 지식정보 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		ctKnowledgeAtchDAO.updateCtKnowledgeAtch(vo);
	}

	/**
	 * 지식정보 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		ctKnowledgeAtchDAO.deleteCtKnowledgeAtch(vo);
	}

	/**
	 * 지식정보 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAtchVO
	 * @return 조회한 지식정보 첨부
	 * @exception Exception
	 */
	@Override
	public CtKnowledgeAtchVO selectCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		CtKnowledgeAtchVO resultVO = ctKnowledgeAtchDAO.selectCtKnowledgeAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지식정보 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtKnowledgeAtchList(CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeAtchDAO.selectCtKnowledgeAtchList(searchVO);
	}

	/**
	 * 지식정보 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtKnowledgeAtchListTotCnt(CmmDefaultVO searchVO) {
		return ctKnowledgeAtchDAO.selectCtKnowledgeAtchListTotCnt(searchVO);
	}

}
