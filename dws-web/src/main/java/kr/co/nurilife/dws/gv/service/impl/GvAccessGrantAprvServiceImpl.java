package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantAprvService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvAccessGrantAprvServiceImpl.java
 * @Description : 데이터권한 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     정수진         최초생성
 * @ 2018.12.23     서준호         CSR-2018-0466 불필요 로그 정리
 * @ 2024.09.19     최동욱         CSR-2024-0141 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvAccessGrantAprvService")
public class GvAccessGrantAprvServiceImpl extends EgovAbstractServiceImpl implements GvAccessGrantAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantAprvServiceImpl.class);

	/** GvAccessGrantAprvMapper */
	@Resource(name = "gvAccessGrantAprvMapper")
	private GvAccessGrantAprvMapper gvAccessGrantAprvMapper;

	/**
	 * 데이터권한 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvAccessGrantAprvMapper.registGvAccessGrantAprv(vo);
		return vo.getGrantNo();
	}

	/**
	 * 데이터권한 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception {
		gvAccessGrantAprvMapper.modifyGvAccessGrantAprv(vo);
	}

	/**
	 * 데이터권한 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception {
		gvAccessGrantAprvMapper.removeGvAccessGrantAprv(vo);
	}

	/**
	 * 데이터권한 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantAprvVO
	 * @return 조회한 데이터권한 결재
	 * @exception Exception
	 */
	@Override
	public GvAccessGrantAprvVO retrieveGvAccessGrantAprv(GvAccessGrantAprvVO vo) throws Exception {
		GvAccessGrantAprvVO resultVO = gvAccessGrantAprvMapper.retrieveGvAccessGrantAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 데이터권한 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvAccessGrantAprvList(CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantAprvMapper.retrieveGvAccessGrantAprvList(searchVO);
	}

	/**
	 * 데이터권한 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvAccessGrantAprvListCnt(CmmDefaultVO searchVO) {
		return gvAccessGrantAprvMapper.retrieveGvAccessGrantAprvListCnt(searchVO);
	}

}
