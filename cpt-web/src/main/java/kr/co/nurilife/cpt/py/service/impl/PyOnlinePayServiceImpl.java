package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyOnlinePayService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.py.service.PyOnlinePayFlow;
import kr.co.nurilife.cpt.py.service.PyOnlinePayValidator;

/**
 * @Class Name : PyOnlinePayServiceImpl.java
 * @Description : 온라인납입 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     조은비         최초생성
 * @ 2022.09.20     이정민         CSR-2022-0679 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyOnlinePayService")
public class PyOnlinePayServiceImpl extends EgovAbstractServiceImpl implements PyOnlinePayService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayServiceImpl.class);

	/** PyOnlinePayMapper */
	@Resource(name = "pyOnlinePayMapper")
	private PyOnlinePayMapper pyOnlinePayMapper;

	@Resource(name = "pyOnlinePayProcMapper")
	private PyOnlinePayProcMapper pyOnlinePayProcMapper;

	/**
	 * 온라인납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyOnlinePay(PyOnlinePayVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PyOnlinePayFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PyOnlinePayValidator.check(vo);
		pyOnlinePayMapper.registPyOnlinePay(vo);
		return vo.getOnlinePayNo();
	}

	/**
	 * 온라인납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyOnlinePay(PyOnlinePayVO vo) throws Exception {
		PyOnlinePayVO saved = lock(vo);
		if (!PyOnlinePayFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PyOnlinePayFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PyOnlinePayValidator.check(vo);
		pyOnlinePayMapper.modifyPyOnlinePay(vo);
	}

	/**
	 * 온라인납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyOnlinePay(PyOnlinePayVO vo) throws Exception {
		PyOnlinePayVO saved = lock(vo);
		if (!PyOnlinePayFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PyOnlinePayFlow.RULE.stateName(saved.getStatCd()));
		}
		pyOnlinePayMapper.removePyOnlinePay(vo);
	}

	/**
	 * 온라인납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayVO
	 * @return 조회한 온라인납입
	 * @exception Exception
	 */
	@Override
	public PyOnlinePayVO retrievePyOnlinePay(PyOnlinePayVO vo) throws Exception {
		PyOnlinePayVO resultVO = pyOnlinePayMapper.retrievePyOnlinePay(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인납입 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyOnlinePayList(CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayMapper.retrievePyOnlinePayList(searchVO);
	}

	/**
	 * 온라인납입 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyOnlinePayListCnt(CmmDefaultVO searchVO) {
		return pyOnlinePayMapper.retrievePyOnlinePayListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PyOnlinePayVO lock(PyOnlinePayVO vo) throws Exception {
		PyOnlinePayVO saved = pyOnlinePayProcMapper.selectForUpdate(vo.getOnlinePayNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
