package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.py.service.PyAutoTransferFlow;
import kr.co.nurilife.cpt.py.service.PyAutoTransferValidator;

/**
 * @Class Name : PyAutoTransferServiceImpl.java
 * @Description : 자동이체신청 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyAutoTransferService")
public class PyAutoTransferServiceImpl extends EgovAbstractServiceImpl implements PyAutoTransferService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferServiceImpl.class);

	/** PyAutoTransferMapper */
	@Resource(name = "pyAutoTransferMapper")
	private PyAutoTransferMapper pyAutoTransferMapper;

	@Resource(name = "pyAutoTransferProcMapper")
	private PyAutoTransferProcMapper pyAutoTransferProcMapper;

	/**
	 * 자동이체신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyAutoTransfer(PyAutoTransferVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PyAutoTransferFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PyAutoTransferValidator.check(vo);
		pyAutoTransferMapper.registPyAutoTransfer(vo);
		return vo.getAutoTransferNo();
	}

	/**
	 * 자동이체신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyAutoTransfer(PyAutoTransferVO vo) throws Exception {
		PyAutoTransferVO saved = lock(vo);
		if (!PyAutoTransferFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PyAutoTransferFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PyAutoTransferValidator.check(vo);
		pyAutoTransferMapper.modifyPyAutoTransfer(vo);
	}

	/**
	 * 자동이체신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyAutoTransfer(PyAutoTransferVO vo) throws Exception {
		PyAutoTransferVO saved = lock(vo);
		if (!PyAutoTransferFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PyAutoTransferFlow.RULE.stateName(saved.getStatCd()));
		}
		pyAutoTransferMapper.removePyAutoTransfer(vo);
	}

	/**
	 * 자동이체신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferVO
	 * @return 조회한 자동이체신청
	 * @exception Exception
	 */
	@Override
	public PyAutoTransferVO retrievePyAutoTransfer(PyAutoTransferVO vo) throws Exception {
		PyAutoTransferVO resultVO = pyAutoTransferMapper.retrievePyAutoTransfer(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자동이체신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyAutoTransferList(CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferMapper.retrievePyAutoTransferList(searchVO);
	}

	/**
	 * 자동이체신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyAutoTransferListCnt(CmmDefaultVO searchVO) {
		return pyAutoTransferMapper.retrievePyAutoTransferListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PyAutoTransferVO lock(PyAutoTransferVO vo) throws Exception {
		PyAutoTransferVO saved = pyAutoTransferProcMapper.selectForUpdate(vo.getAutoTransferNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
