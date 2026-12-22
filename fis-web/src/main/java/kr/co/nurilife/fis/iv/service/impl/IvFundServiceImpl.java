package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvFundService;
import kr.co.nurilife.fis.iv.service.IvFundVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.iv.service.IvFundFlow;
import kr.co.nurilife.fis.iv.service.IvFundValidator;

/**
 * @Class Name : IvFundServiceImpl.java
 * @Description : 수익증권 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     오지은         최초생성
 * @ 2016.01.10     임재현         CSR-2016-0066 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivFundService")
public class IvFundServiceImpl extends EgovAbstractServiceImpl implements IvFundService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundServiceImpl.class);

	/** IvFundDAO */
	@Resource(name = "ivFundDAO")
	private IvFundDAO ivFundDAO;

	@Resource(name = "ivFundProcMapper")
	private IvFundProcMapper ivFundProcMapper;

	/**
	 * 수익증권을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvFund(IvFundVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(IvFundFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		IvFundValidator.check(vo);
		ivFundDAO.insertIvFund(vo);
		return vo.getFundNo();
	}

	/**
	 * 수익증권을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvFund(IvFundVO vo) throws Exception {
		IvFundVO saved = lock(vo);
		if (!IvFundFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(IvFundFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		IvFundValidator.check(vo);
		ivFundDAO.updateIvFund(vo);
	}

	/**
	 * 수익증권을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvFund(IvFundVO vo) throws Exception {
		IvFundVO saved = lock(vo);
		if (!IvFundFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + IvFundFlow.RULE.stateName(saved.getStatCd()));
		}
		ivFundDAO.deleteIvFund(vo);
	}

	/**
	 * 수익증권을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundVO
	 * @return 조회한 수익증권
	 * @exception Exception
	 */
	@Override
	public IvFundVO selectIvFund(IvFundVO vo) throws Exception {
		IvFundVO resultVO = ivFundDAO.selectIvFund(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익증권 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvFundList(CmmDefaultVO searchVO) throws Exception {
		return ivFundDAO.selectIvFundList(searchVO);
	}

	/**
	 * 수익증권 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvFundListTotCnt(CmmDefaultVO searchVO) {
		return ivFundDAO.selectIvFundListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private IvFundVO lock(IvFundVO vo) throws Exception {
		IvFundVO saved = ivFundProcMapper.selectForUpdate(vo.getFundNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
