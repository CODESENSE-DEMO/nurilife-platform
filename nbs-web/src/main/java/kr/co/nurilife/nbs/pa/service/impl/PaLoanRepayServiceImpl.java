package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaLoanRepayService;
import kr.co.nurilife.nbs.pa.service.PaLoanRepayVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaLoanRepayServiceImpl.java
 * @Description : 대출상환 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.28     장혜린         최초생성
 * @ 2017.01.07     박지영         CSR-2017-0709 예외처리 보완
 * @ 2023.01.01     조은비         CSR-2023-0165 금감원 지적사항 반영
 * @ 2023.10.01     장혜린         CSR-2023-0384 컬럼 추가에 따른 수정
 * @ 2023.10.23     임재현         CSR-2023-0114 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paLoanRepayService")
public class PaLoanRepayServiceImpl extends EgovAbstractServiceImpl implements PaLoanRepayService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaLoanRepayServiceImpl.class);

	/** PaLoanRepayMapper */
	@Resource(name = "paLoanRepayMapper")
	private PaLoanRepayMapper paLoanRepayMapper;

	/**
	 * 대출상환을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaLoanRepayVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaLoanRepay(PaLoanRepayVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paLoanRepayMapper.registPaLoanRepay(vo);
		return vo.getContNo();
	}

	/**
	 * 대출상환을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaLoanRepayVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaLoanRepay(PaLoanRepayVO vo) throws Exception {
		paLoanRepayMapper.modifyPaLoanRepay(vo);
	}

	/**
	 * 대출상환을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaLoanRepayVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaLoanRepay(PaLoanRepayVO vo) throws Exception {
		paLoanRepayMapper.removePaLoanRepay(vo);
	}

	/**
	 * 대출상환을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLoanRepayVO
	 * @return 조회한 대출상환
	 * @exception Exception
	 */
	@Override
	public PaLoanRepayVO retrievePaLoanRepay(PaLoanRepayVO vo) throws Exception {
		PaLoanRepayVO resultVO = paLoanRepayMapper.retrievePaLoanRepay(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 대출상환 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출상환 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaLoanRepayList(CmmDefaultVO searchVO) throws Exception {
		return paLoanRepayMapper.retrievePaLoanRepayList(searchVO);
	}

	/**
	 * 대출상환 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출상환 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaLoanRepayListCnt(CmmDefaultVO searchVO) {
		return paLoanRepayMapper.retrievePaLoanRepayListCnt(searchVO);
	}

}
