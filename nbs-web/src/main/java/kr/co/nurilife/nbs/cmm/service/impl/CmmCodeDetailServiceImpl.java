package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.service.CmmCodeDetailService;
import kr.co.nurilife.nbs.cmm.service.CmmCodeDetailVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmmCodeDetailServiceImpl.java
 * @Description : 공통상세코드 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     서준호         최초생성
 * @ 2012.04.14     김성훈         CSR-2012-0382 예외처리 보완
 * @ 2015.08.13     권혁진         CSR-2015-0727 페이징 오류 수정
 * @ 2017.06.27     신미경         CSR-2017-0185 상품 개정 반영
 * @ 2018.06.27     강민호         CSR-2018-0167 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmmCodeDetailService")
public class CmmCodeDetailServiceImpl extends EgovAbstractServiceImpl implements CmmCodeDetailService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmmCodeDetailServiceImpl.class);

	/** CmmCodeDetailDAO */
	@Resource(name = "cmmCodeDetailDAO")
	private CmmCodeDetailDAO cmmCodeDetailDAO;

	/**
	 * 공통상세코드을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmCodeDetailVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		cmmCodeDetailDAO.insertCmmCodeDetail(vo);
		return vo.getCodeId();
	}

	/**
	 * 공통상세코드을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmCodeDetailVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		cmmCodeDetailDAO.updateCmmCodeDetail(vo);
	}

	/**
	 * 공통상세코드을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmCodeDetailVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		cmmCodeDetailDAO.deleteCmmCodeDetail(vo);
	}

	/**
	 * 공통상세코드을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeDetailVO
	 * @return 조회한 공통상세코드
	 * @exception Exception
	 */
	@Override
	public CmmCodeDetailVO selectCmmCodeDetail(CmmCodeDetailVO vo) throws Exception {
		CmmCodeDetailVO resultVO = cmmCodeDetailDAO.selectCmmCodeDetail(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공통상세코드 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통상세코드 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCmmCodeDetailList(CmmDefaultVO searchVO) throws Exception {
		return cmmCodeDetailDAO.selectCmmCodeDetailList(searchVO);
	}

	/**
	 * 공통상세코드 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통상세코드 총 갯수
	 * @exception
	 */
	@Override
	public int selectCmmCodeDetailListTotCnt(CmmDefaultVO searchVO) {
		return cmmCodeDetailDAO.selectCmmCodeDetailListTotCnt(searchVO);
	}

}
