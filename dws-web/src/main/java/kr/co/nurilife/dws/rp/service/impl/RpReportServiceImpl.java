package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportService;
import kr.co.nurilife.dws.rp.service.RpReportVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.rp.service.RpReportFlow;
import kr.co.nurilife.dws.rp.service.RpReportValidator;

/**
 * @Class Name : RpReportServiceImpl.java
 * @Description : 정형보고서 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     조은비         최초생성
 * @ 2019.03.09     정수진         CSR-2019-0532 컬럼 추가에 따른 수정
 * @ 2019.04.03     임재현         CSR-2019-0868 성능 개선(인덱스 힌트 추가)
 * @ 2024.12.14     조은비         CSR-2024-0622 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpReportService")
public class RpReportServiceImpl extends EgovAbstractServiceImpl implements RpReportService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportServiceImpl.class);

	/** RpReportMapper */
	@Resource(name = "rpReportMapper")
	private RpReportMapper rpReportMapper;

	@Resource(name = "rpReportProcMapper")
	private RpReportProcMapper rpReportProcMapper;

	/**
	 * 정형보고서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpReport(RpReportVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RpReportFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RpReportValidator.check(vo);
		rpReportMapper.registRpReport(vo);
		return vo.getReportNo();
	}

	/**
	 * 정형보고서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpReport(RpReportVO vo) throws Exception {
		RpReportVO saved = lock(vo);
		if (!RpReportFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RpReportFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RpReportValidator.check(vo);
		rpReportMapper.modifyRpReport(vo);
	}

	/**
	 * 정형보고서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpReport(RpReportVO vo) throws Exception {
		RpReportVO saved = lock(vo);
		if (!RpReportFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RpReportFlow.RULE.stateName(saved.getStatCd()));
		}
		rpReportMapper.removeRpReport(vo);
	}

	/**
	 * 정형보고서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportVO
	 * @return 조회한 정형보고서
	 * @exception Exception
	 */
	@Override
	public RpReportVO retrieveRpReport(RpReportVO vo) throws Exception {
		RpReportVO resultVO = rpReportMapper.retrieveRpReport(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 정형보고서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpReportList(CmmDefaultVO searchVO) throws Exception {
		return rpReportMapper.retrieveRpReportList(searchVO);
	}

	/**
	 * 정형보고서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpReportListCnt(CmmDefaultVO searchVO) {
		return rpReportMapper.retrieveRpReportListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RpReportVO lock(RpReportVO vo) throws Exception {
		RpReportVO saved = rpReportProcMapper.selectForUpdate(vo.getReportNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
