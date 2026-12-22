package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvMetaColumnAtchService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvMetaColumnAtchServiceImpl.java
 * @Description : 컬럼메타 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     오지은         최초생성
 * @ 2021.05.12     권혁진         CSR-2021-0137 페이징 오류 수정
 * @ 2024.05.01     김성훈         CSR-2024-0652 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvMetaColumnAtchService")
public class GvMetaColumnAtchServiceImpl extends EgovAbstractServiceImpl implements GvMetaColumnAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnAtchServiceImpl.class);

	/** GvMetaColumnAtchMapper */
	@Resource(name = "gvMetaColumnAtchMapper")
	private GvMetaColumnAtchMapper gvMetaColumnAtchMapper;

	/**
	 * 컬럼메타 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvMetaColumnAtchMapper.registGvMetaColumnAtch(vo);
		return vo.getMetaNo();
	}

	/**
	 * 컬럼메타 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception {
		gvMetaColumnAtchMapper.modifyGvMetaColumnAtch(vo);
	}

	/**
	 * 컬럼메타 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception {
		gvMetaColumnAtchMapper.removeGvMetaColumnAtch(vo);
	}

	/**
	 * 컬럼메타 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnAtchVO
	 * @return 조회한 컬럼메타 첨부
	 * @exception Exception
	 */
	@Override
	public GvMetaColumnAtchVO retrieveGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception {
		GvMetaColumnAtchVO resultVO = gvMetaColumnAtchMapper.retrieveGvMetaColumnAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 컬럼메타 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvMetaColumnAtchList(CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnAtchMapper.retrieveGvMetaColumnAtchList(searchVO);
	}

	/**
	 * 컬럼메타 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvMetaColumnAtchListCnt(CmmDefaultVO searchVO) {
		return gvMetaColumnAtchMapper.retrieveGvMetaColumnAtchListCnt(searchVO);
	}

}
