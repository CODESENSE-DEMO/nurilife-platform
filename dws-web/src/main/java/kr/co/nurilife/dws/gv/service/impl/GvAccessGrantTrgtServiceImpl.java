package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvAccessGrantTrgtServiceImpl.java
 * @Description : 데이터권한 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     조은비         최초생성
 * @ 2023.12.11     임재현         CSR-2023-0029 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvAccessGrantTrgtService")
public class GvAccessGrantTrgtServiceImpl extends EgovAbstractServiceImpl implements GvAccessGrantTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantTrgtServiceImpl.class);

	/** GvAccessGrantTrgtMapper */
	@Resource(name = "gvAccessGrantTrgtMapper")
	private GvAccessGrantTrgtMapper gvAccessGrantTrgtMapper;

	/**
	 * 데이터권한 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvAccessGrantTrgtMapper.registGvAccessGrantTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 데이터권한 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception {
		gvAccessGrantTrgtMapper.modifyGvAccessGrantTrgt(vo);
	}

	/**
	 * 데이터권한 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception {
		gvAccessGrantTrgtMapper.removeGvAccessGrantTrgt(vo);
	}

	/**
	 * 데이터권한 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantTrgtVO
	 * @return 조회한 데이터권한 처리대상
	 * @exception Exception
	 */
	@Override
	public GvAccessGrantTrgtVO retrieveGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception {
		GvAccessGrantTrgtVO resultVO = gvAccessGrantTrgtMapper.retrieveGvAccessGrantTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 데이터권한 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvAccessGrantTrgtList(CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantTrgtMapper.retrieveGvAccessGrantTrgtList(searchVO);
	}

	/**
	 * 데이터권한 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvAccessGrantTrgtListCnt(CmmDefaultVO searchVO) {
		return gvAccessGrantTrgtMapper.retrieveGvAccessGrantTrgtListCnt(searchVO);
	}

}
