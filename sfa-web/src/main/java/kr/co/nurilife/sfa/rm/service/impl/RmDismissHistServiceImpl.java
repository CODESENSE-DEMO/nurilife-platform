package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissHistService;
import kr.co.nurilife.sfa.rm.service.RmDismissHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmDismissHistServiceImpl.java
 * @Description : 해촉 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     이정민         최초생성
 * @ 2016.05.18     강민호         CSR-2016-0618 금감원 지적사항 반영
 * @ 2016.12.28     최동욱         CSR-2016-0077 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmDismissHistService")
public class RmDismissHistServiceImpl extends EgovAbstractServiceImpl implements RmDismissHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissHistServiceImpl.class);

	/** RmDismissHistMapper */
	@Resource(name = "rmDismissHistMapper")
	private RmDismissHistMapper rmDismissHistMapper;

	/**
	 * 해촉 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmDismissHist(RmDismissHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmDismissHistMapper.registRmDismissHist(vo);
		return vo.getDismissNo();
	}

	/**
	 * 해촉 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmDismissHist(RmDismissHistVO vo) throws Exception {
		rmDismissHistMapper.modifyRmDismissHist(vo);
	}

	/**
	 * 해촉 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmDismissHist(RmDismissHistVO vo) throws Exception {
		rmDismissHistMapper.removeRmDismissHist(vo);
	}

	/**
	 * 해촉 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissHistVO
	 * @return 조회한 해촉 변경이력
	 * @exception Exception
	 */
	@Override
	public RmDismissHistVO retrieveRmDismissHist(RmDismissHistVO vo) throws Exception {
		RmDismissHistVO resultVO = rmDismissHistMapper.retrieveRmDismissHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해촉 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmDismissHistList(CmmDefaultVO searchVO) throws Exception {
		return rmDismissHistMapper.retrieveRmDismissHistList(searchVO);
	}

	/**
	 * 해촉 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmDismissHistListCnt(CmmDefaultVO searchVO) {
		return rmDismissHistMapper.retrieveRmDismissHistListCnt(searchVO);
	}

}
