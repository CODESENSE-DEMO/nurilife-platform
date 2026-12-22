package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportService;
import kr.co.nurilife.fis.tx.service.TxVatReportVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.tx.service.TxVatReportFlow;
import kr.co.nurilife.fis.tx.service.TxVatReportValidator;

/**
 * @Class Name : TxVatReportServiceImpl.java
 * @Description : 부가세신고 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     황보람         최초생성
 * @ 2014.07.20     장혜린         CSR-2014-0756 상품 개정 반영
 * @ 2019.05.26     한승우         CSR-2019-0437 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txVatReportService")
public class TxVatReportServiceImpl extends EgovAbstractServiceImpl implements TxVatReportService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportServiceImpl.class);

	/** TxVatReportDAO */
	@Resource(name = "txVatReportDAO")
	private TxVatReportDAO txVatReportDAO;

	@Resource(name = "txVatReportProcMapper")
	private TxVatReportProcMapper txVatReportProcMapper;

	/**
	 * 부가세신고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxVatReport(TxVatReportVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(TxVatReportFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		TxVatReportValidator.check(vo);
		txVatReportDAO.insertTxVatReport(vo);
		return vo.getVatReportNo();
	}

	/**
	 * 부가세신고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxVatReport(TxVatReportVO vo) throws Exception {
		TxVatReportVO saved = lock(vo);
		if (!TxVatReportFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(TxVatReportFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		TxVatReportValidator.check(vo);
		txVatReportDAO.updateTxVatReport(vo);
	}

	/**
	 * 부가세신고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxVatReport(TxVatReportVO vo) throws Exception {
		TxVatReportVO saved = lock(vo);
		if (!TxVatReportFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + TxVatReportFlow.RULE.stateName(saved.getStatCd()));
		}
		txVatReportDAO.deleteTxVatReport(vo);
	}

	/**
	 * 부가세신고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportVO
	 * @return 조회한 부가세신고
	 * @exception Exception
	 */
	@Override
	public TxVatReportVO selectTxVatReport(TxVatReportVO vo) throws Exception {
		TxVatReportVO resultVO = txVatReportDAO.selectTxVatReport(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부가세신고 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxVatReportList(CmmDefaultVO searchVO) throws Exception {
		return txVatReportDAO.selectTxVatReportList(searchVO);
	}

	/**
	 * 부가세신고 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxVatReportListTotCnt(CmmDefaultVO searchVO) {
		return txVatReportDAO.selectTxVatReportListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private TxVatReportVO lock(TxVatReportVO vo) throws Exception {
		TxVatReportVO saved = txVatReportProcMapper.selectForUpdate(vo.getVatReportNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
