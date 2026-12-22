package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingMonClsService;
import kr.co.nurilife.fis.tx.service.TxWithholdingMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxWithholdingMonClsServiceImpl.java
 * @Description : 원천세 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     강민호         최초생성
 * @ 2021.02.02     신미경         CSR-2021-0715 차세대 전환 대응
 * @ 2023.07.15     권혁진         CSR-2023-0312 컬럼 추가에 따른 수정
 * @ 2024.08.19     김성훈         CSR-2024-0407 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txWithholdingMonClsService")
public class TxWithholdingMonClsServiceImpl extends EgovAbstractServiceImpl implements TxWithholdingMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingMonClsServiceImpl.class);

	/** TxWithholdingMonClsDAO */
	@Resource(name = "txWithholdingMonClsDAO")
	private TxWithholdingMonClsDAO txWithholdingMonClsDAO;

	/**
	 * 원천세 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txWithholdingMonClsDAO.insertTxWithholdingMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 원천세 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		txWithholdingMonClsDAO.updateTxWithholdingMonCls(vo);
	}

	/**
	 * 원천세 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		txWithholdingMonClsDAO.deleteTxWithholdingMonCls(vo);
	}

	/**
	 * 원천세 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingMonClsVO
	 * @return 조회한 원천세 월마감
	 * @exception Exception
	 */
	@Override
	public TxWithholdingMonClsVO selectTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception {
		TxWithholdingMonClsVO resultVO = txWithholdingMonClsDAO.selectTxWithholdingMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천세 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxWithholdingMonClsList(CmmDefaultVO searchVO) throws Exception {
		return txWithholdingMonClsDAO.selectTxWithholdingMonClsList(searchVO);
	}

	/**
	 * 원천세 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxWithholdingMonClsListTotCnt(CmmDefaultVO searchVO) {
		return txWithholdingMonClsDAO.selectTxWithholdingMonClsListTotCnt(searchVO);
	}

}
