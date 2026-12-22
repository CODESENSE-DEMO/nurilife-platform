package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactAgentService;
import kr.co.nurilife.dws.ft.service.FtFactAgentVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.ft.service.FtFactAgentFlow;
import kr.co.nurilife.dws.ft.service.FtFactAgentValidator;

/**
 * @Class Name : FtFactAgentServiceImpl.java
 * @Description : 설계사실적팩트 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     황보람         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactAgentService")
public class FtFactAgentServiceImpl extends EgovAbstractServiceImpl implements FtFactAgentService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentServiceImpl.class);

	/** FtFactAgentMapper */
	@Resource(name = "ftFactAgentMapper")
	private FtFactAgentMapper ftFactAgentMapper;

	@Resource(name = "ftFactAgentProcMapper")
	private FtFactAgentProcMapper ftFactAgentProcMapper;

	/**
	 * 설계사실적팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactAgent(FtFactAgentVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(FtFactAgentFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		FtFactAgentValidator.check(vo);
		ftFactAgentMapper.registFtFactAgent(vo);
		return vo.getFactAgentNo();
	}

	/**
	 * 설계사실적팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactAgent(FtFactAgentVO vo) throws Exception {
		FtFactAgentVO saved = lock(vo);
		if (!FtFactAgentFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(FtFactAgentFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		FtFactAgentValidator.check(vo);
		ftFactAgentMapper.modifyFtFactAgent(vo);
	}

	/**
	 * 설계사실적팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactAgent(FtFactAgentVO vo) throws Exception {
		FtFactAgentVO saved = lock(vo);
		if (!FtFactAgentFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + FtFactAgentFlow.RULE.stateName(saved.getStatCd()));
		}
		ftFactAgentMapper.removeFtFactAgent(vo);
	}

	/**
	 * 설계사실적팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentVO
	 * @return 조회한 설계사실적팩트
	 * @exception Exception
	 */
	@Override
	public FtFactAgentVO retrieveFtFactAgent(FtFactAgentVO vo) throws Exception {
		FtFactAgentVO resultVO = ftFactAgentMapper.retrieveFtFactAgent(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 설계사실적팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactAgentList(CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentMapper.retrieveFtFactAgentList(searchVO);
	}

	/**
	 * 설계사실적팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactAgentListCnt(CmmDefaultVO searchVO) {
		return ftFactAgentMapper.retrieveFtFactAgentListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private FtFactAgentVO lock(FtFactAgentVO vo) throws Exception {
		FtFactAgentVO saved = ftFactAgentProcMapper.selectForUpdate(vo.getFactAgentNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
