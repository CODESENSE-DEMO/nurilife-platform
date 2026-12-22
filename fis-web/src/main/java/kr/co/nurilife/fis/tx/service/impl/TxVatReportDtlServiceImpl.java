package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportDtlService;
import kr.co.nurilife.fis.tx.service.TxVatReportDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxVatReportDtlServiceImpl.java
 * @Description : 부가세신고 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     임재현         최초생성
 * @ 2024.02.10     한승우         CSR-2024-0155 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txVatReportDtlService")
public class TxVatReportDtlServiceImpl extends EgovAbstractServiceImpl implements TxVatReportDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportDtlServiceImpl.class);

	/** TxVatReportDtlDAO */
	@Resource(name = "txVatReportDtlDAO")
	private TxVatReportDtlDAO txVatReportDtlDAO;

	/**
	 * 부가세신고 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txVatReportDtlDAO.insertTxVatReportDtl(vo);
		return vo.getVatReportNo();
	}

	/**
	 * 부가세신고 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		txVatReportDtlDAO.updateTxVatReportDtl(vo);
	}

	/**
	 * 부가세신고 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		txVatReportDtlDAO.deleteTxVatReportDtl(vo);
	}

	/**
	 * 부가세신고 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportDtlVO
	 * @return 조회한 부가세신고 상세
	 * @exception Exception
	 */
	@Override
	public TxVatReportDtlVO selectTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		TxVatReportDtlVO resultVO = txVatReportDtlDAO.selectTxVatReportDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부가세신고 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxVatReportDtlList(CmmDefaultVO searchVO) throws Exception {
		return txVatReportDtlDAO.selectTxVatReportDtlList(searchVO);
	}

	/**
	 * 부가세신고 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxVatReportDtlListTotCnt(CmmDefaultVO searchVO) {
		return txVatReportDtlDAO.selectTxVatReportDtlListTotCnt(searchVO);
	}

}
