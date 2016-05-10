package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaLoanService;
import kr.co.nurilife.nbs.pa.service.PaLoanVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaLoanServiceImpl.java
 * @Description : 약관대출 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.13     신미경         최초생성
 * @ 2020.09.27     김성훈         CSR-2020-0852 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paLoanService")
public class PaLoanServiceImpl extends EgovAbstractServiceImpl implements PaLoanService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaLoanServiceImpl.class);

	/** PaLoanMapper */
	@Resource(name = "paLoanMapper")
	private PaLoanMapper paLoanMapper;

	/**
	 * 약관대출을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaLoanVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaLoan(PaLoanVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paLoanMapper.registPaLoan(vo);
		return vo.getContNo();
	}

	/**
	 * 약관대출을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaLoanVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaLoan(PaLoanVO vo) throws Exception {
		paLoanMapper.modifyPaLoan(vo);
	}

	/**
	 * 약관대출을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaLoanVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaLoan(PaLoanVO vo) throws Exception {
		paLoanMapper.removePaLoan(vo);
	}

	/**
	 * 약관대출을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLoanVO
	 * @return 조회한 약관대출
	 * @exception Exception
	 */
	@Override
	public PaLoanVO retrievePaLoan(PaLoanVO vo) throws Exception {
		PaLoanVO resultVO = paLoanMapper.retrievePaLoan(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 약관대출 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관대출 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaLoanList(CmmDefaultVO searchVO) throws Exception {
		return paLoanMapper.retrievePaLoanList(searchVO);
	}

	/**
	 * 약관대출 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관대출 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaLoanListCnt(CmmDefaultVO searchVO) {
		return paLoanMapper.retrievePaLoanListCnt(searchVO);
	}

}
