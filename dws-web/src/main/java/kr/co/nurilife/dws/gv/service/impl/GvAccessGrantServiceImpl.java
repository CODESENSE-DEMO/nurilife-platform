package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.gv.service.GvAccessGrantFlow;
import kr.co.nurilife.dws.gv.service.GvAccessGrantValidator;

/**
 * @Class Name : GvAccessGrantServiceImpl.java
 * @Description : 데이터권한 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     정수진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvAccessGrantService")
public class GvAccessGrantServiceImpl extends EgovAbstractServiceImpl implements GvAccessGrantService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantServiceImpl.class);

	/** GvAccessGrantMapper */
	@Resource(name = "gvAccessGrantMapper")
	private GvAccessGrantMapper gvAccessGrantMapper;

	@Resource(name = "gvAccessGrantProcMapper")
	private GvAccessGrantProcMapper gvAccessGrantProcMapper;

	/**
	 * 데이터권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvAccessGrant(GvAccessGrantVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(GvAccessGrantFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		GvAccessGrantValidator.check(vo);
		gvAccessGrantMapper.registGvAccessGrant(vo);
		return vo.getGrantNo();
	}

	/**
	 * 데이터권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvAccessGrant(GvAccessGrantVO vo) throws Exception {
		GvAccessGrantVO saved = lock(vo);
		if (!GvAccessGrantFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(GvAccessGrantFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		GvAccessGrantValidator.check(vo);
		gvAccessGrantMapper.modifyGvAccessGrant(vo);
	}

	/**
	 * 데이터권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvAccessGrant(GvAccessGrantVO vo) throws Exception {
		GvAccessGrantVO saved = lock(vo);
		if (!GvAccessGrantFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + GvAccessGrantFlow.RULE.stateName(saved.getStatCd()));
		}
		gvAccessGrantMapper.removeGvAccessGrant(vo);
	}

	/**
	 * 데이터권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantVO
	 * @return 조회한 데이터권한
	 * @exception Exception
	 */
	@Override
	public GvAccessGrantVO retrieveGvAccessGrant(GvAccessGrantVO vo) throws Exception {
		GvAccessGrantVO resultVO = gvAccessGrantMapper.retrieveGvAccessGrant(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 데이터권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvAccessGrantList(CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantMapper.retrieveGvAccessGrantList(searchVO);
	}

	/**
	 * 데이터권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvAccessGrantListCnt(CmmDefaultVO searchVO) {
		return gvAccessGrantMapper.retrieveGvAccessGrantListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private GvAccessGrantVO lock(GvAccessGrantVO vo) throws Exception {
		GvAccessGrantVO saved = gvAccessGrantProcMapper.selectForUpdate(vo.getGrantNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
