package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrService;
import kr.co.nurilife.fis.rs.service.RsIbnrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.rs.service.RsIbnrFlow;
import kr.co.nurilife.fis.rs.service.RsIbnrValidator;

/**
 * @Class Name : RsIbnrServiceImpl.java
 * @Description : 미보고발생손해액 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     윤태식         최초생성
 * @ 2019.09.07     최동욱         CSR-2019-0722 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsIbnrService")
public class RsIbnrServiceImpl extends EgovAbstractServiceImpl implements RsIbnrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrServiceImpl.class);

	/** RsIbnrDAO */
	@Resource(name = "rsIbnrDAO")
	private RsIbnrDAO rsIbnrDAO;

	@Resource(name = "rsIbnrProcMapper")
	private RsIbnrProcMapper rsIbnrProcMapper;

	/**
	 * 미보고발생손해액을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsIbnr(RsIbnrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RsIbnrFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RsIbnrValidator.check(vo);
		rsIbnrDAO.insertRsIbnr(vo);
		return vo.getIbnrNo();
	}

	/**
	 * 미보고발생손해액을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsIbnr(RsIbnrVO vo) throws Exception {
		RsIbnrVO saved = lock(vo);
		if (!RsIbnrFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RsIbnrFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RsIbnrValidator.check(vo);
		rsIbnrDAO.updateRsIbnr(vo);
	}

	/**
	 * 미보고발생손해액을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsIbnr(RsIbnrVO vo) throws Exception {
		RsIbnrVO saved = lock(vo);
		if (!RsIbnrFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RsIbnrFlow.RULE.stateName(saved.getStatCd()));
		}
		rsIbnrDAO.deleteRsIbnr(vo);
	}

	/**
	 * 미보고발생손해액을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrVO
	 * @return 조회한 미보고발생손해액
	 * @exception Exception
	 */
	@Override
	public RsIbnrVO selectRsIbnr(RsIbnrVO vo) throws Exception {
		RsIbnrVO resultVO = rsIbnrDAO.selectRsIbnr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미보고발생손해액 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsIbnrList(CmmDefaultVO searchVO) throws Exception {
		return rsIbnrDAO.selectRsIbnrList(searchVO);
	}

	/**
	 * 미보고발생손해액 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsIbnrListTotCnt(CmmDefaultVO searchVO) {
		return rsIbnrDAO.selectRsIbnrListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RsIbnrVO lock(RsIbnrVO vo) throws Exception {
		RsIbnrVO saved = rsIbnrProcMapper.selectForUpdate(vo.getIbnrNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
