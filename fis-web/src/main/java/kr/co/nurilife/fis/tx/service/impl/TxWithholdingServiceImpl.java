package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingService;
import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.tx.service.TxWithholdingFlow;
import kr.co.nurilife.fis.tx.service.TxWithholdingValidator;

/**
 * @Class Name : TxWithholdingServiceImpl.java
 * @Description : 원천세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     신미경         최초생성
 * @ 2015.08.02     정수진         CSR-2015-0527 차세대 전환 대응
 * @ 2022.05.06     서준호         CSR-2022-0612 운영 오류 수정
 * @ 2024.01.21     김성훈         CSR-2024-0726 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txWithholdingService")
public class TxWithholdingServiceImpl extends EgovAbstractServiceImpl implements TxWithholdingService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingServiceImpl.class);

	/** TxWithholdingDAO */
	@Resource(name = "txWithholdingDAO")
	private TxWithholdingDAO txWithholdingDAO;

	@Resource(name = "txWithholdingProcMapper")
	private TxWithholdingProcMapper txWithholdingProcMapper;

	/**
	 * 원천세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxWithholding(TxWithholdingVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(TxWithholdingFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		TxWithholdingValidator.check(vo);
		txWithholdingDAO.insertTxWithholding(vo);
		return vo.getWithholdNo();
	}

	/**
	 * 원천세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxWithholding(TxWithholdingVO vo) throws Exception {
		TxWithholdingVO saved = lock(vo);
		if (!TxWithholdingFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(TxWithholdingFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		TxWithholdingValidator.check(vo);
		txWithholdingDAO.updateTxWithholding(vo);
	}

	/**
	 * 원천세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxWithholding(TxWithholdingVO vo) throws Exception {
		TxWithholdingVO saved = lock(vo);
		if (!TxWithholdingFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + TxWithholdingFlow.RULE.stateName(saved.getStatCd()));
		}
		txWithholdingDAO.deleteTxWithholding(vo);
	}

	/**
	 * 원천세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingVO
	 * @return 조회한 원천세
	 * @exception Exception
	 */
	@Override
	public TxWithholdingVO selectTxWithholding(TxWithholdingVO vo) throws Exception {
		TxWithholdingVO resultVO = txWithholdingDAO.selectTxWithholding(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxWithholdingList(CmmDefaultVO searchVO) throws Exception {
		return txWithholdingDAO.selectTxWithholdingList(searchVO);
	}

	/**
	 * 원천세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxWithholdingListTotCnt(CmmDefaultVO searchVO) {
		return txWithholdingDAO.selectTxWithholdingListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private TxWithholdingVO lock(TxWithholdingVO vo) throws Exception {
		TxWithholdingVO saved = txWithholdingProcMapper.selectForUpdate(vo.getWithholdNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
