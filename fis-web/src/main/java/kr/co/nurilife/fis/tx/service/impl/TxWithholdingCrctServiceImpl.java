package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingCrctService;
import kr.co.nurilife.fis.tx.service.TxWithholdingCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxWithholdingCrctServiceImpl.java
 * @Description : 원천세 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     박지영         최초생성
 * @ 2023.08.26     신미경         CSR-2023-0685 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txWithholdingCrctService")
public class TxWithholdingCrctServiceImpl extends EgovAbstractServiceImpl implements TxWithholdingCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingCrctServiceImpl.class);

	/** TxWithholdingCrctDAO */
	@Resource(name = "txWithholdingCrctDAO")
	private TxWithholdingCrctDAO txWithholdingCrctDAO;

	/**
	 * 원천세 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txWithholdingCrctDAO.insertTxWithholdingCrct(vo);
		return vo.getWithholdNo();
	}

	/**
	 * 원천세 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		txWithholdingCrctDAO.updateTxWithholdingCrct(vo);
	}

	/**
	 * 원천세 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		txWithholdingCrctDAO.deleteTxWithholdingCrct(vo);
	}

	/**
	 * 원천세 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingCrctVO
	 * @return 조회한 원천세 정정
	 * @exception Exception
	 */
	@Override
	public TxWithholdingCrctVO selectTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		TxWithholdingCrctVO resultVO = txWithholdingCrctDAO.selectTxWithholdingCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천세 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxWithholdingCrctList(CmmDefaultVO searchVO) throws Exception {
		return txWithholdingCrctDAO.selectTxWithholdingCrctList(searchVO);
	}

	/**
	 * 원천세 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxWithholdingCrctListTotCnt(CmmDefaultVO searchVO) {
		return txWithholdingCrctDAO.selectTxWithholdingCrctListTotCnt(searchVO);
	}

}
