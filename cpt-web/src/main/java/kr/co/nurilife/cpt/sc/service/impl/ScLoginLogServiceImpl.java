package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.sc.service.ScLoginLogFlow;
import kr.co.nurilife.cpt.sc.service.ScLoginLogValidator;

/**
 * @Class Name : ScLoginLogServiceImpl.java
 * @Description : 로그인기록 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     강민호         최초생성
 * @ 2023.01.07     이정민         CSR-2023-0880 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scLoginLogService")
public class ScLoginLogServiceImpl extends EgovAbstractServiceImpl implements ScLoginLogService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogServiceImpl.class);

	/** ScLoginLogMapper */
	@Resource(name = "scLoginLogMapper")
	private ScLoginLogMapper scLoginLogMapper;

	@Resource(name = "scLoginLogProcMapper")
	private ScLoginLogProcMapper scLoginLogProcMapper;

	/**
	 * 로그인기록을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScLoginLog(ScLoginLogVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ScLoginLogFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ScLoginLogValidator.check(vo);
		scLoginLogMapper.registScLoginLog(vo);
		return vo.getLoginLogNo();
	}

	/**
	 * 로그인기록을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScLoginLog(ScLoginLogVO vo) throws Exception {
		ScLoginLogVO saved = lock(vo);
		if (!ScLoginLogFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ScLoginLogFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ScLoginLogValidator.check(vo);
		scLoginLogMapper.modifyScLoginLog(vo);
	}

	/**
	 * 로그인기록을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScLoginLog(ScLoginLogVO vo) throws Exception {
		ScLoginLogVO saved = lock(vo);
		if (!ScLoginLogFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ScLoginLogFlow.RULE.stateName(saved.getStatCd()));
		}
		scLoginLogMapper.removeScLoginLog(vo);
	}

	/**
	 * 로그인기록을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogVO
	 * @return 조회한 로그인기록
	 * @exception Exception
	 */
	@Override
	public ScLoginLogVO retrieveScLoginLog(ScLoginLogVO vo) throws Exception {
		ScLoginLogVO resultVO = scLoginLogMapper.retrieveScLoginLog(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 로그인기록 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScLoginLogList(CmmDefaultVO searchVO) throws Exception {
		return scLoginLogMapper.retrieveScLoginLogList(searchVO);
	}

	/**
	 * 로그인기록 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScLoginLogListCnt(CmmDefaultVO searchVO) {
		return scLoginLogMapper.retrieveScLoginLogListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ScLoginLogVO lock(ScLoginLogVO vo) throws Exception {
		ScLoginLogVO saved = scLoginLogProcMapper.selectForUpdate(vo.getLoginLogNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
