package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingReconService;
import kr.co.nurilife.fis.tx.service.TxWithholdingReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxWithholdingReconServiceImpl.java
 * @Description : 원천세 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     정수진         최초생성
 * @ 2013.05.16     김성훈         CSR-2013-0022 개인정보 마스킹 적용
 * @ 2016.01.15     박지영         CSR-2016-0590 신규 상품 대응
 * @ 2023.01.17     박지영         CSR-2023-0522 불필요 로그 정리
 * @ 2023.04.11     오지은         CSR-2023-0626 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txWithholdingReconService")
public class TxWithholdingReconServiceImpl extends EgovAbstractServiceImpl implements TxWithholdingReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingReconServiceImpl.class);

	/** TxWithholdingReconDAO */
	@Resource(name = "txWithholdingReconDAO")
	private TxWithholdingReconDAO txWithholdingReconDAO;

	/**
	 * 원천세 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txWithholdingReconDAO.insertTxWithholdingRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 원천세 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		txWithholdingReconDAO.updateTxWithholdingRecon(vo);
	}

	/**
	 * 원천세 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		txWithholdingReconDAO.deleteTxWithholdingRecon(vo);
	}

	/**
	 * 원천세 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingReconVO
	 * @return 조회한 원천세 대사
	 * @exception Exception
	 */
	@Override
	public TxWithholdingReconVO selectTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		TxWithholdingReconVO resultVO = txWithholdingReconDAO.selectTxWithholdingRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천세 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxWithholdingReconList(CmmDefaultVO searchVO) throws Exception {
		return txWithholdingReconDAO.selectTxWithholdingReconList(searchVO);
	}

	/**
	 * 원천세 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxWithholdingReconListTotCnt(CmmDefaultVO searchVO) {
		return txWithholdingReconDAO.selectTxWithholdingReconListTotCnt(searchVO);
	}

}
