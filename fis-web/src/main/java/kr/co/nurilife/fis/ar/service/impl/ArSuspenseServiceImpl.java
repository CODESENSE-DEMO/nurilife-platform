package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseService;
import kr.co.nurilife.fis.ar.service.ArSuspenseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.ar.service.ArSuspenseFlow;
import kr.co.nurilife.fis.ar.service.ArSuspenseValidator;

/**
 * @Class Name : ArSuspenseServiceImpl.java
 * @Description : 가수금 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     임재현         최초생성
 * @ 2020.05.14     신미경         CSR-2020-0457 개인정보 마스킹 적용
 * @ 2020.08.18     정수진         CSR-2020-0445 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arSuspenseService")
public class ArSuspenseServiceImpl extends EgovAbstractServiceImpl implements ArSuspenseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseServiceImpl.class);

	/** ArSuspenseDAO */
	@Resource(name = "arSuspenseDAO")
	private ArSuspenseDAO arSuspenseDAO;

	@Resource(name = "arSuspenseProcMapper")
	private ArSuspenseProcMapper arSuspenseProcMapper;

	/**
	 * 가수금을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArSuspense(ArSuspenseVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ArSuspenseFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ArSuspenseValidator.check(vo);
		arSuspenseDAO.insertArSuspense(vo);
		return vo.getSuspNo();
	}

	/**
	 * 가수금을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArSuspense(ArSuspenseVO vo) throws Exception {
		ArSuspenseVO saved = lock(vo);
		if (!ArSuspenseFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ArSuspenseFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ArSuspenseValidator.check(vo);
		arSuspenseDAO.updateArSuspense(vo);
	}

	/**
	 * 가수금을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArSuspense(ArSuspenseVO vo) throws Exception {
		ArSuspenseVO saved = lock(vo);
		if (!ArSuspenseFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ArSuspenseFlow.RULE.stateName(saved.getStatCd()));
		}
		arSuspenseDAO.deleteArSuspense(vo);
	}

	/**
	 * 가수금을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseVO
	 * @return 조회한 가수금
	 * @exception Exception
	 */
	@Override
	public ArSuspenseVO selectArSuspense(ArSuspenseVO vo) throws Exception {
		ArSuspenseVO resultVO = arSuspenseDAO.selectArSuspense(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가수금 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArSuspenseList(CmmDefaultVO searchVO) throws Exception {
		return arSuspenseDAO.selectArSuspenseList(searchVO);
	}

	/**
	 * 가수금 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 총 갯수
	 * @exception
	 */
	@Override
	public int selectArSuspenseListTotCnt(CmmDefaultVO searchVO) {
		return arSuspenseDAO.selectArSuspenseListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ArSuspenseVO lock(ArSuspenseVO vo) throws Exception {
		ArSuspenseVO saved = arSuspenseProcMapper.selectForUpdate(vo.getSuspNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
