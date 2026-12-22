package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtService;
import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbCallbackTrgtServiceImpl.java
 * @Description : 콜백 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     김성훈         최초생성
 * @ 2015.04.16     한승우         CSR-2015-0046 권한 체크 추가
 * @ 2017.07.08     한승우         CSR-2017-0034 상품 개정 반영
 * @ 2021.03.15     오지은         CSR-2021-0379 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbCallbackTrgtService")
public class CbCallbackTrgtServiceImpl extends EgovAbstractServiceImpl implements CbCallbackTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackTrgtServiceImpl.class);

	/** CbCallbackTrgtDAO */
	@Resource(name = "cbCallbackTrgtDAO")
	private CbCallbackTrgtDAO cbCallbackTrgtDAO;

	/**
	 * 콜백 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbCallbackTrgtDAO.insertCbCallbackTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 콜백 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		cbCallbackTrgtDAO.updateCbCallbackTrgt(vo);
	}

	/**
	 * 콜백 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		cbCallbackTrgtDAO.deleteCbCallbackTrgt(vo);
	}

	/**
	 * 콜백 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackTrgtVO
	 * @return 조회한 콜백 처리대상
	 * @exception Exception
	 */
	@Override
	public CbCallbackTrgtVO selectCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		CbCallbackTrgtVO resultVO = cbCallbackTrgtDAO.selectCbCallbackTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜백 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbCallbackTrgtList(CmmDefaultVO searchVO) throws Exception {
		return cbCallbackTrgtDAO.selectCbCallbackTrgtList(searchVO);
	}

	/**
	 * 콜백 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbCallbackTrgtListTotCnt(CmmDefaultVO searchVO) {
		return cbCallbackTrgtDAO.selectCbCallbackTrgtListTotCnt(searchVO);
	}

}
