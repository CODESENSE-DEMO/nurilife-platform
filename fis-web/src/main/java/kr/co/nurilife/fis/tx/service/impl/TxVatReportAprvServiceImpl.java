package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportAprvService;
import kr.co.nurilife.fis.tx.service.TxVatReportAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxVatReportAprvServiceImpl.java
 * @Description : 부가세신고 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     조은비         최초생성
 * @ 2015.08.01     임재현         CSR-2015-0513 예외처리 보완
 * @ 2017.01.23     서준호         CSR-2017-0324 화면 항목 변경
 * @ 2019.10.08     신미경         CSR-2019-0137 성능 개선(인덱스 힌트 추가)
 * @ 2023.03.22     김성훈         CSR-2023-0886 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txVatReportAprvService")
public class TxVatReportAprvServiceImpl extends EgovAbstractServiceImpl implements TxVatReportAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportAprvServiceImpl.class);

	/** TxVatReportAprvDAO */
	@Resource(name = "txVatReportAprvDAO")
	private TxVatReportAprvDAO txVatReportAprvDAO;

	/**
	 * 부가세신고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txVatReportAprvDAO.insertTxVatReportAprv(vo);
		return vo.getVatReportNo();
	}

	/**
	 * 부가세신고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		txVatReportAprvDAO.updateTxVatReportAprv(vo);
	}

	/**
	 * 부가세신고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		txVatReportAprvDAO.deleteTxVatReportAprv(vo);
	}

	/**
	 * 부가세신고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAprvVO
	 * @return 조회한 부가세신고 결재
	 * @exception Exception
	 */
	@Override
	public TxVatReportAprvVO selectTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		TxVatReportAprvVO resultVO = txVatReportAprvDAO.selectTxVatReportAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부가세신고 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxVatReportAprvList(CmmDefaultVO searchVO) throws Exception {
		return txVatReportAprvDAO.selectTxVatReportAprvList(searchVO);
	}

	/**
	 * 부가세신고 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxVatReportAprvListTotCnt(CmmDefaultVO searchVO) {
		return txVatReportAprvDAO.selectTxVatReportAprvListTotCnt(searchVO);
	}

}
