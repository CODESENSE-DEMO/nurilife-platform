package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbOutCallTrgtService;
import kr.co.nurilife.ccs.cb.service.CbOutCallTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbOutCallTrgtServiceImpl.java
 * @Description : 아웃바운드콜 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     조은비         최초생성
 * @ 2014.01.24     서준호         CSR-2014-0871 조회조건 추가
 * @ 2024.06.06     최동욱         CSR-2024-0214 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbOutCallTrgtService")
public class CbOutCallTrgtServiceImpl extends EgovAbstractServiceImpl implements CbOutCallTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallTrgtServiceImpl.class);

	/** CbOutCallTrgtDAO */
	@Resource(name = "cbOutCallTrgtDAO")
	private CbOutCallTrgtDAO cbOutCallTrgtDAO;

	/**
	 * 아웃바운드콜 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbOutCallTrgtDAO.insertCbOutCallTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 아웃바운드콜 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		cbOutCallTrgtDAO.updateCbOutCallTrgt(vo);
	}

	/**
	 * 아웃바운드콜 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		cbOutCallTrgtDAO.deleteCbOutCallTrgt(vo);
	}

	/**
	 * 아웃바운드콜 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallTrgtVO
	 * @return 조회한 아웃바운드콜 처리대상
	 * @exception Exception
	 */
	@Override
	public CbOutCallTrgtVO selectCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception {
		CbOutCallTrgtVO resultVO = cbOutCallTrgtDAO.selectCbOutCallTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 아웃바운드콜 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbOutCallTrgtList(CmmDefaultVO searchVO) throws Exception {
		return cbOutCallTrgtDAO.selectCbOutCallTrgtList(searchVO);
	}

	/**
	 * 아웃바운드콜 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbOutCallTrgtListTotCnt(CmmDefaultVO searchVO) {
		return cbOutCallTrgtDAO.selectCbOutCallTrgtListTotCnt(searchVO);
	}

}
