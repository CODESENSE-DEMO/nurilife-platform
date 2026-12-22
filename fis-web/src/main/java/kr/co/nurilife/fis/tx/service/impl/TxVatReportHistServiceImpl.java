package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportHistService;
import kr.co.nurilife.fis.tx.service.TxVatReportHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxVatReportHistServiceImpl.java
 * @Description : 부가세신고 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     장혜린         최초생성
 * @ 2013.07.14     황보람         CSR-2013-0848 화면 항목 변경
 * @ 2013.09.13     신미경         CSR-2013-0043 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txVatReportHistService")
public class TxVatReportHistServiceImpl extends EgovAbstractServiceImpl implements TxVatReportHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportHistServiceImpl.class);

	/** TxVatReportHistDAO */
	@Resource(name = "txVatReportHistDAO")
	private TxVatReportHistDAO txVatReportHistDAO;

	/**
	 * 부가세신고 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txVatReportHistDAO.insertTxVatReportHist(vo);
		return vo.getVatReportNo();
	}

	/**
	 * 부가세신고 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		txVatReportHistDAO.updateTxVatReportHist(vo);
	}

	/**
	 * 부가세신고 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		txVatReportHistDAO.deleteTxVatReportHist(vo);
	}

	/**
	 * 부가세신고 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportHistVO
	 * @return 조회한 부가세신고 변경이력
	 * @exception Exception
	 */
	@Override
	public TxVatReportHistVO selectTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		TxVatReportHistVO resultVO = txVatReportHistDAO.selectTxVatReportHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 부가세신고 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxVatReportHistList(CmmDefaultVO searchVO) throws Exception {
		return txVatReportHistDAO.selectTxVatReportHistList(searchVO);
	}

	/**
	 * 부가세신고 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxVatReportHistListTotCnt(CmmDefaultVO searchVO) {
		return txVatReportHistDAO.selectTxVatReportHistListTotCnt(searchVO);
	}

}
