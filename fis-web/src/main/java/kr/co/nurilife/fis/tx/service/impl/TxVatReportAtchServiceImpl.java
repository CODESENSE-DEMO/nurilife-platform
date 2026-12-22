package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportAtchService;
import kr.co.nurilife.fis.tx.service.TxVatReportAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxVatReportAtchServiceImpl.java
 * @Description : 부가세신고 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txVatReportAtchService")
public class TxVatReportAtchServiceImpl extends EgovAbstractServiceImpl implements TxVatReportAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportAtchServiceImpl.class);

	/** TxVatReportAtchDAO */
	@Resource(name = "txVatReportAtchDAO")
	private TxVatReportAtchDAO txVatReportAtchDAO;

	/**
	 * 부가세신고 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txVatReportAtchDAO.insertTxVatReportAtch(vo);
		return vo.getVatReportNo();
	}

	/**
	 * 부가세신고 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		txVatReportAtchDAO.updateTxVatReportAtch(vo);
	}

	/**
	 * 부가세신고 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		txVatReportAtchDAO.deleteTxVatReportAtch(vo);
	}

	/**
	 * 부가세신고 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAtchVO
	 * @return 조회한 부가세신고 첨부
	 * @exception Exception
	 */
	@Override
	public TxVatReportAtchVO selectTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		TxVatReportAtchVO resultVO = txVatReportAtchDAO.selectTxVatReportAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부가세신고 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxVatReportAtchList(CmmDefaultVO searchVO) throws Exception {
		return txVatReportAtchDAO.selectTxVatReportAtchList(searchVO);
	}

	/**
	 * 부가세신고 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxVatReportAtchListTotCnt(CmmDefaultVO searchVO) {
		return txVatReportAtchDAO.selectTxVatReportAtchListTotCnt(searchVO);
	}

}
