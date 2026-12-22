package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanCrctService;
import kr.co.nurilife.fis.iv.service.IvLoanCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvLoanCrctServiceImpl.java
 * @Description : 대출자산 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     정수진         최초생성
 * @ 2022.06.06     최동욱         CSR-2022-0565 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivLoanCrctService")
public class IvLoanCrctServiceImpl extends EgovAbstractServiceImpl implements IvLoanCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanCrctServiceImpl.class);

	/** IvLoanCrctDAO */
	@Resource(name = "ivLoanCrctDAO")
	private IvLoanCrctDAO ivLoanCrctDAO;

	/**
	 * 대출자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivLoanCrctDAO.insertIvLoanCrct(vo);
		return vo.getLoanNo();
	}

	/**
	 * 대출자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		ivLoanCrctDAO.updateIvLoanCrct(vo);
	}

	/**
	 * 대출자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		ivLoanCrctDAO.deleteIvLoanCrct(vo);
	}

	/**
	 * 대출자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanCrctVO
	 * @return 조회한 대출자산 정정
	 * @exception Exception
	 */
	@Override
	public IvLoanCrctVO selectIvLoanCrct(IvLoanCrctVO vo) throws Exception {
		IvLoanCrctVO resultVO = ivLoanCrctDAO.selectIvLoanCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 대출자산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvLoanCrctList(CmmDefaultVO searchVO) throws Exception {
		return ivLoanCrctDAO.selectIvLoanCrctList(searchVO);
	}

	/**
	 * 대출자산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvLoanCrctListTotCnt(CmmDefaultVO searchVO) {
		return ivLoanCrctDAO.selectIvLoanCrctListTotCnt(searchVO);
	}

}
