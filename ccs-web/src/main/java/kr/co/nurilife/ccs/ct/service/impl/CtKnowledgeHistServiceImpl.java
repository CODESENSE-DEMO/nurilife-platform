package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeHistService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtKnowledgeHistServiceImpl.java
 * @Description : 지식정보 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     신미경         최초생성
 * @ 2015.05.27     권혁진         CSR-2015-0772 페이징 오류 수정
 * @ 2021.10.16     최동욱         CSR-2021-0664 정렬순서 변경
 * @ 2022.04.22     장혜린         CSR-2022-0790 차세대 전환 대응
 * @ 2024.08.17     윤태식         CSR-2024-0275 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctKnowledgeHistService")
public class CtKnowledgeHistServiceImpl extends EgovAbstractServiceImpl implements CtKnowledgeHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeHistServiceImpl.class);

	/** CtKnowledgeHistDAO */
	@Resource(name = "ctKnowledgeHistDAO")
	private CtKnowledgeHistDAO ctKnowledgeHistDAO;

	/**
	 * 지식정보 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctKnowledgeHistDAO.insertCtKnowledgeHist(vo);
		return vo.getKnowNo();
	}

	/**
	 * 지식정보 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		ctKnowledgeHistDAO.updateCtKnowledgeHist(vo);
	}

	/**
	 * 지식정보 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		ctKnowledgeHistDAO.deleteCtKnowledgeHist(vo);
	}

	/**
	 * 지식정보 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeHistVO
	 * @return 조회한 지식정보 변경이력
	 * @exception Exception
	 */
	@Override
	public CtKnowledgeHistVO selectCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		CtKnowledgeHistVO resultVO = ctKnowledgeHistDAO.selectCtKnowledgeHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지식정보 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtKnowledgeHistList(CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeHistDAO.selectCtKnowledgeHistList(searchVO);
	}

	/**
	 * 지식정보 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtKnowledgeHistListTotCnt(CmmDefaultVO searchVO) {
		return ctKnowledgeHistDAO.selectCtKnowledgeHistListTotCnt(searchVO);
	}

}
