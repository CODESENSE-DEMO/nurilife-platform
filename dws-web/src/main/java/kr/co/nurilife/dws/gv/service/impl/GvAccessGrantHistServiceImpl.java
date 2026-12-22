package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantHistService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GvAccessGrantHistServiceImpl.java
 * @Description : 데이터권한 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     강민호         최초생성
 * @ 2019.07.03     신미경         CSR-2019-0440 화면 항목 변경
 * @ 2021.03.08     임재현         CSR-2021-0141 금감원 지적사항 반영
 * @ 2021.05.24     김성훈         CSR-2021-0676 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvAccessGrantHistService")
public class GvAccessGrantHistServiceImpl extends EgovAbstractServiceImpl implements GvAccessGrantHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantHistServiceImpl.class);

	/** GvAccessGrantHistMapper */
	@Resource(name = "gvAccessGrantHistMapper")
	private GvAccessGrantHistMapper gvAccessGrantHistMapper;

	/**
	 * 데이터권한 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GvAccessGrantHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		gvAccessGrantHistMapper.registGvAccessGrantHist(vo);
		return vo.getGrantNo();
	}

	/**
	 * 데이터권한 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GvAccessGrantHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception {
		gvAccessGrantHistMapper.modifyGvAccessGrantHist(vo);
	}

	/**
	 * 데이터권한 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GvAccessGrantHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception {
		gvAccessGrantHistMapper.removeGvAccessGrantHist(vo);
	}

	/**
	 * 데이터권한 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GvAccessGrantHistVO
	 * @return 조회한 데이터권한 변경이력
	 * @exception Exception
	 */
	@Override
	public GvAccessGrantHistVO retrieveGvAccessGrantHist(GvAccessGrantHistVO vo) throws Exception {
		GvAccessGrantHistVO resultVO = gvAccessGrantHistMapper.retrieveGvAccessGrantHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 데이터권한 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveGvAccessGrantHistList(CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantHistMapper.retrieveGvAccessGrantHistList(searchVO);
	}

	/**
	 * 데이터권한 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 데이터권한 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveGvAccessGrantHistListCnt(CmmDefaultVO searchVO) {
		return gvAccessGrantHistMapper.retrieveGvAccessGrantHistListCnt(searchVO);
	}

}
