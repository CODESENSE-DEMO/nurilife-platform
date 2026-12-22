package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvMetaColumnHistService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvMetaColumnHistServiceImpl.java
 * @Description : 컬럼메타 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     강민호         최초생성
 * @ 2021.03.02     조은비         CSR-2021-0222 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvMetaColumnHistService")
public class GvMetaColumnHistServiceImpl extends EgovAbstractServiceImpl implements GvMetaColumnHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnHistServiceImpl.class);

	/** GvMetaColumnHistMapper */
	@Resource(name = "gvMetaColumnHistMapper")
	private GvMetaColumnHistMapper gvMetaColumnHistMapper;

	/**
	 * 컬럼메타 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvMetaColumnHistMapper.registGvMetaColumnHist(vo);
		return vo.getMetaNo();
	}

	/**
	 * 컬럼메타 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception {
		gvMetaColumnHistMapper.modifyGvMetaColumnHist(vo);
	}

	/**
	 * 컬럼메타 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception {
		gvMetaColumnHistMapper.removeGvMetaColumnHist(vo);
	}

	/**
	 * 컬럼메타 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnHistVO
	 * @return 조회한 컬럼메타 변경이력
	 * @exception Exception
	 */
	@Override
	public GvMetaColumnHistVO retrieveGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception {
		GvMetaColumnHistVO resultVO = gvMetaColumnHistMapper.retrieveGvMetaColumnHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 컬럼메타 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvMetaColumnHistList(CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnHistMapper.retrieveGvMetaColumnHistList(searchVO);
	}

	/**
	 * 컬럼메타 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvMetaColumnHistListCnt(CmmDefaultVO searchVO) {
		return gvMetaColumnHistMapper.retrieveGvMetaColumnHistListCnt(searchVO);
	}

}
