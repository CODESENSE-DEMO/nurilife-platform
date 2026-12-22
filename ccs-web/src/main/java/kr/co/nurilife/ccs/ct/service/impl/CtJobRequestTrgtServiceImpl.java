package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtJobRequestTrgtServiceImpl.java
 * @Description : 업무의뢰 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     최동욱         최초생성
 * @ 2015.09.25     최동욱         CSR-2015-0324 성능 개선(인덱스 힌트 추가)
 * @ 2019.05.16     서준호         CSR-2019-0893 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctJobRequestTrgtService")
public class CtJobRequestTrgtServiceImpl extends EgovAbstractServiceImpl implements CtJobRequestTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestTrgtServiceImpl.class);

	/** CtJobRequestTrgtDAO */
	@Resource(name = "ctJobRequestTrgtDAO")
	private CtJobRequestTrgtDAO ctJobRequestTrgtDAO;

	/**
	 * 업무의뢰 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctJobRequestTrgtDAO.insertCtJobRequestTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 업무의뢰 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		ctJobRequestTrgtDAO.updateCtJobRequestTrgt(vo);
	}

	/**
	 * 업무의뢰 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		ctJobRequestTrgtDAO.deleteCtJobRequestTrgt(vo);
	}

	/**
	 * 업무의뢰 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestTrgtVO
	 * @return 조회한 업무의뢰 처리대상
	 * @exception Exception
	 */
	@Override
	public CtJobRequestTrgtVO selectCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception {
		CtJobRequestTrgtVO resultVO = ctJobRequestTrgtDAO.selectCtJobRequestTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 업무의뢰 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtJobRequestTrgtList(CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestTrgtDAO.selectCtJobRequestTrgtList(searchVO);
	}

	/**
	 * 업무의뢰 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtJobRequestTrgtListTotCnt(CmmDefaultVO searchVO) {
		return ctJobRequestTrgtDAO.selectCtJobRequestTrgtListTotCnt(searchVO);
	}

}
