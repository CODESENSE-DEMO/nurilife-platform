package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanHistService;
import kr.co.nurilife.fis.iv.service.IvLoanHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : IvLoanHistServiceImpl.java
 * @Description : 대출자산 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     한승우         최초생성
 * @ 2016.04.07     황보람         CSR-2016-0366 개인정보 마스킹 적용
 * @ 2018.11.13     한승우         CSR-2018-0082 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivLoanHistService")
public class IvLoanHistServiceImpl extends EgovAbstractServiceImpl implements IvLoanHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanHistServiceImpl.class);

	/** IvLoanHistDAO */
	@Resource(name = "ivLoanHistDAO")
	private IvLoanHistDAO ivLoanHistDAO;

	/**
	 * 대출자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvLoanHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertIvLoanHist(IvLoanHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ivLoanHistDAO.insertIvLoanHist(vo);
		return vo.getLoanNo();
	}

	/**
	 * 대출자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvLoanHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateIvLoanHist(IvLoanHistVO vo) throws Exception {
		ivLoanHistDAO.updateIvLoanHist(vo);
	}

	/**
	 * 대출자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvLoanHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteIvLoanHist(IvLoanHistVO vo) throws Exception {
		ivLoanHistDAO.deleteIvLoanHist(vo);
	}

	/**
	 * 대출자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanHistVO
	 * @return 조회한 대출자산 변경이력
	 * @exception Exception
	 */
	@Override
	public IvLoanHistVO selectIvLoanHist(IvLoanHistVO vo) throws Exception {
		IvLoanHistVO resultVO = ivLoanHistDAO.selectIvLoanHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 대출자산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectIvLoanHistList(CmmDefaultVO searchVO) throws Exception {
		return ivLoanHistDAO.selectIvLoanHistList(searchVO);
	}

	/**
	 * 대출자산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 대출자산 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectIvLoanHistListTotCnt(CmmDefaultVO searchVO) {
		return ivLoanHistDAO.selectIvLoanHistListTotCnt(searchVO);
	}

}
