package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowHistService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbIvrFlowHistServiceImpl.java
 * @Description : ARS시나리오 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     서준호         최초생성
 * @ 2014.09.06     윤태식         CSR-2014-0680 금감원 지적사항 반영
 * @ 2014.12.02     황보람         CSR-2014-0159 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbIvrFlowHistService")
public class CbIvrFlowHistServiceImpl extends EgovAbstractServiceImpl implements CbIvrFlowHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowHistServiceImpl.class);

	/** CbIvrFlowHistDAO */
	@Resource(name = "cbIvrFlowHistDAO")
	private CbIvrFlowHistDAO cbIvrFlowHistDAO;

	/**
	 * ARS시나리오 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbIvrFlowHistDAO.insertCbIvrFlowHist(vo);
		return vo.getIvrFlowNo();
	}

	/**
	 * ARS시나리오 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception {
		cbIvrFlowHistDAO.updateCbIvrFlowHist(vo);
	}

	/**
	 * ARS시나리오 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception {
		cbIvrFlowHistDAO.deleteCbIvrFlowHist(vo);
	}

	/**
	 * ARS시나리오 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowHistVO
	 * @return 조회한 ARS시나리오 변경이력
	 * @exception Exception
	 */
	@Override
	public CbIvrFlowHistVO selectCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception {
		CbIvrFlowHistVO resultVO = cbIvrFlowHistDAO.selectCbIvrFlowHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * ARS시나리오 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbIvrFlowHistList(CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowHistDAO.selectCbIvrFlowHistList(searchVO);
	}

	/**
	 * ARS시나리오 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbIvrFlowHistListTotCnt(CmmDefaultVO searchVO) {
		return cbIvrFlowHistDAO.selectCbIvrFlowHistListTotCnt(searchVO);
	}

}
