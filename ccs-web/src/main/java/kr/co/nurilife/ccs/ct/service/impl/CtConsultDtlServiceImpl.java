package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultDtlService;
import kr.co.nurilife.ccs.ct.service.CtConsultDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtConsultDtlServiceImpl.java
 * @Description : 상담이력 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     한승우         최초생성
 * @ 2015.07.21     서준호         CSR-2015-0840 개인정보 마스킹 적용
 * @ 2015.12.05     임재현         CSR-2015-0838 불필요 로그 정리
 * @ 2020.10.05     이정민         CSR-2020-0514 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctConsultDtlService")
public class CtConsultDtlServiceImpl extends EgovAbstractServiceImpl implements CtConsultDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultDtlServiceImpl.class);

	/** CtConsultDtlDAO */
	@Resource(name = "ctConsultDtlDAO")
	private CtConsultDtlDAO ctConsultDtlDAO;

	/**
	 * 상담이력 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctConsultDtlDAO.insertCtConsultDtl(vo);
		return vo.getConsultNo();
	}

	/**
	 * 상담이력 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		ctConsultDtlDAO.updateCtConsultDtl(vo);
	}

	/**
	 * 상담이력 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		ctConsultDtlDAO.deleteCtConsultDtl(vo);
	}

	/**
	 * 상담이력 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultDtlVO
	 * @return 조회한 상담이력 상세
	 * @exception Exception
	 */
	@Override
	public CtConsultDtlVO selectCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		CtConsultDtlVO resultVO = ctConsultDtlDAO.selectCtConsultDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담이력 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtConsultDtlList(CmmDefaultVO searchVO) throws Exception {
		return ctConsultDtlDAO.selectCtConsultDtlList(searchVO);
	}

	/**
	 * 상담이력 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtConsultDtlListTotCnt(CmmDefaultVO searchVO) {
		return ctConsultDtlDAO.selectCtConsultDtlListTotCnt(searchVO);
	}

}
