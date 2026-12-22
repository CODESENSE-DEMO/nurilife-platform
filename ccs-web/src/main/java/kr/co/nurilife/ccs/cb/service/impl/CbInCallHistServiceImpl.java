package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallHistService;
import kr.co.nurilife.ccs.cb.service.CbInCallHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbInCallHistServiceImpl.java
 * @Description : 인바운드콜 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     장혜린         최초생성
 * @ 2018.06.28     강민호         CSR-2018-0027 컬럼 추가에 따른 수정
 * @ 2019.10.05     서준호         CSR-2019-0726 신규 상품 대응
 * @ 2021.05.06     박지영         CSR-2021-0820 운영 오류 수정
 * @ 2022.09.04     권혁진         CSR-2022-0030 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbInCallHistService")
public class CbInCallHistServiceImpl extends EgovAbstractServiceImpl implements CbInCallHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallHistServiceImpl.class);

	/** CbInCallHistDAO */
	@Resource(name = "cbInCallHistDAO")
	private CbInCallHistDAO cbInCallHistDAO;

	/**
	 * 인바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbInCallHist(CbInCallHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbInCallHistDAO.insertCbInCallHist(vo);
		return vo.getCallNo();
	}

	/**
	 * 인바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbInCallHist(CbInCallHistVO vo) throws Exception {
		cbInCallHistDAO.updateCbInCallHist(vo);
	}

	/**
	 * 인바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbInCallHist(CbInCallHistVO vo) throws Exception {
		cbInCallHistDAO.deleteCbInCallHist(vo);
	}

	/**
	 * 인바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallHistVO
	 * @return 조회한 인바운드콜 변경이력
	 * @exception Exception
	 */
	@Override
	public CbInCallHistVO selectCbInCallHist(CbInCallHistVO vo) throws Exception {
		CbInCallHistVO resultVO = cbInCallHistDAO.selectCbInCallHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인바운드콜 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbInCallHistList(CmmDefaultVO searchVO) throws Exception {
		return cbInCallHistDAO.selectCbInCallHistList(searchVO);
	}

	/**
	 * 인바운드콜 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbInCallHistListTotCnt(CmmDefaultVO searchVO) {
		return cbInCallHistDAO.selectCbInCallHistListTotCnt(searchVO);
	}

}
