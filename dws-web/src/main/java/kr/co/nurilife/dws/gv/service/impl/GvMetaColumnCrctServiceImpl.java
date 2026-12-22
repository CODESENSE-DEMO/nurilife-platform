package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvMetaColumnCrctService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvMetaColumnCrctServiceImpl.java
 * @Description : 컬럼메타 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     강민호         최초생성
 * @ 2020.07.16     조은비         CSR-2020-0725 불필요 로그 정리
 * @ 2021.10.21     강민호         CSR-2021-0744 권한 체크 추가
 * @ 2024.11.03     임재현         CSR-2024-0688 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvMetaColumnCrctService")
public class GvMetaColumnCrctServiceImpl extends EgovAbstractServiceImpl implements GvMetaColumnCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnCrctServiceImpl.class);

	/** GvMetaColumnCrctMapper */
	@Resource(name = "gvMetaColumnCrctMapper")
	private GvMetaColumnCrctMapper gvMetaColumnCrctMapper;

	/**
	 * 컬럼메타 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvMetaColumnCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvMetaColumnCrctMapper.registGvMetaColumnCrct(vo);
		return vo.getMetaNo();
	}

	/**
	 * 컬럼메타 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvMetaColumnCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception {
		gvMetaColumnCrctMapper.modifyGvMetaColumnCrct(vo);
	}

	/**
	 * 컬럼메타 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvMetaColumnCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception {
		gvMetaColumnCrctMapper.removeGvMetaColumnCrct(vo);
	}

	/**
	 * 컬럼메타 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvMetaColumnCrctVO
	 * @return 조회한 컬럼메타 정정
	 * @exception Exception
	 */
	@Override
	public GvMetaColumnCrctVO retrieveGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception {
		GvMetaColumnCrctVO resultVO = gvMetaColumnCrctMapper.retrieveGvMetaColumnCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 컬럼메타 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvMetaColumnCrctList(CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnCrctMapper.retrieveGvMetaColumnCrctList(searchVO);
	}

	/**
	 * 컬럼메타 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 컬럼메타 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvMetaColumnCrctListCnt(CmmDefaultVO searchVO) {
		return gvMetaColumnCrctMapper.retrieveGvMetaColumnCrctListCnt(searchVO);
	}

}
