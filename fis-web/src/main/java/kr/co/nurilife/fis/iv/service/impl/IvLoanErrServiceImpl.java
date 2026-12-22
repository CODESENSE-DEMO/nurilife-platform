package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanErrService;
import kr.co.nurilife.fis.iv.service.IvLoanErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvLoanErrServiceImpl.java
 * @Description : 대출자산 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     강민호         최초생성
 * @ 2021.05.11     오지은         CSR-2021-0092 페이징 오류 수정
 * @ 2023.12.02     윤태식         CSR-2023-0285 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivLoanErrService")
public class IvLoanErrServiceImpl extends EgovAbstractServiceImpl implements IvLoanErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanErrServiceImpl.class);

	/** IvLoanErrDAO */
	@Resource(name = "ivLoanErrDAO")
	private IvLoanErrDAO ivLoanErrDAO;

	/**
	 * 대출자산 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvLoanErr(IvLoanErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivLoanErrDAO.insertIvLoanErr(vo);
		return vo.getLoanNo();
	}

	/**
	 * 대출자산 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvLoanErr(IvLoanErrVO vo) throws Exception {
		ivLoanErrDAO.updateIvLoanErr(vo);
	}

	/**
	 * 대출자산 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvLoanErr(IvLoanErrVO vo) throws Exception {
		ivLoanErrDAO.deleteIvLoanErr(vo);
	}

	/**
	 * 대출자산 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanErrVO
	 * @return 조회한 대출자산 오류
	 * @exception Exception
	 */
	@Override
	public IvLoanErrVO selectIvLoanErr(IvLoanErrVO vo) throws Exception {
		IvLoanErrVO resultVO = ivLoanErrDAO.selectIvLoanErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 대출자산 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvLoanErrList(CmmDefaultVO searchVO) throws Exception {
		return ivLoanErrDAO.selectIvLoanErrList(searchVO);
	}

	/**
	 * 대출자산 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvLoanErrListTotCnt(CmmDefaultVO searchVO) {
		return ivLoanErrDAO.selectIvLoanErrListTotCnt(searchVO);
	}

}
