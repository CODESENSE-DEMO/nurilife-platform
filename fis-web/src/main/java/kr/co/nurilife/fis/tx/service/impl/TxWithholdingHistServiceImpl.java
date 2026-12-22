package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingHistService;
import kr.co.nurilife.fis.tx.service.TxWithholdingHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxWithholdingHistServiceImpl.java
 * @Description : 원천세 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     서준호         최초생성
 * @ 2014.12.25     조은비         CSR-2014-0374 개인정보 마스킹 적용
 * @ 2016.10.28     조은비         CSR-2016-0710 금감원 지적사항 반영
 * @ 2021.12.10     박지영         CSR-2021-0071 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txWithholdingHistService")
public class TxWithholdingHistServiceImpl extends EgovAbstractServiceImpl implements TxWithholdingHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingHistServiceImpl.class);

	/** TxWithholdingHistDAO */
	@Resource(name = "txWithholdingHistDAO")
	private TxWithholdingHistDAO txWithholdingHistDAO;

	/**
	 * 원천세 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txWithholdingHistDAO.insertTxWithholdingHist(vo);
		return vo.getWithholdNo();
	}

	/**
	 * 원천세 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		txWithholdingHistDAO.updateTxWithholdingHist(vo);
	}

	/**
	 * 원천세 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		txWithholdingHistDAO.deleteTxWithholdingHist(vo);
	}

	/**
	 * 원천세 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingHistVO
	 * @return 조회한 원천세 변경이력
	 * @exception Exception
	 */
	@Override
	public TxWithholdingHistVO selectTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		TxWithholdingHistVO resultVO = txWithholdingHistDAO.selectTxWithholdingHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천세 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxWithholdingHistList(CmmDefaultVO searchVO) throws Exception {
		return txWithholdingHistDAO.selectTxWithholdingHistList(searchVO);
	}

	/**
	 * 원천세 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxWithholdingHistListTotCnt(CmmDefaultVO searchVO) {
		return txWithholdingHistDAO.selectTxWithholdingHistListTotCnt(searchVO);
	}

}
