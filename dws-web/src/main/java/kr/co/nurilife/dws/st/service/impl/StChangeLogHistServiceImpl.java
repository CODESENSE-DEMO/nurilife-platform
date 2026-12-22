package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StChangeLogHistService;
import kr.co.nurilife.dws.st.service.StChangeLogHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StChangeLogHistServiceImpl.java
 * @Description : 변경분수집 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     신미경         최초생성
 * @ 2020.08.25     김성훈         CSR-2020-0702 권한 체크 추가
 * @ 2021.10.28     이정민         CSR-2021-0550 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stChangeLogHistService")
public class StChangeLogHistServiceImpl extends EgovAbstractServiceImpl implements StChangeLogHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogHistServiceImpl.class);

	/** StChangeLogHistMapper */
	@Resource(name = "stChangeLogHistMapper")
	private StChangeLogHistMapper stChangeLogHistMapper;

	/**
	 * 변경분수집 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStChangeLogHist(StChangeLogHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stChangeLogHistMapper.registStChangeLogHist(vo);
		return vo.getChangeLogNo();
	}

	/**
	 * 변경분수집 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStChangeLogHist(StChangeLogHistVO vo) throws Exception {
		stChangeLogHistMapper.modifyStChangeLogHist(vo);
	}

	/**
	 * 변경분수집 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStChangeLogHist(StChangeLogHistVO vo) throws Exception {
		stChangeLogHistMapper.removeStChangeLogHist(vo);
	}

	/**
	 * 변경분수집 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogHistVO
	 * @return 조회한 변경분수집 변경이력
	 * @exception Exception
	 */
	@Override
	public StChangeLogHistVO retrieveStChangeLogHist(StChangeLogHistVO vo) throws Exception {
		StChangeLogHistVO resultVO = stChangeLogHistMapper.retrieveStChangeLogHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 변경분수집 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStChangeLogHistList(CmmDefaultVO searchVO) throws Exception {
		return stChangeLogHistMapper.retrieveStChangeLogHistList(searchVO);
	}

	/**
	 * 변경분수집 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStChangeLogHistListCnt(CmmDefaultVO searchVO) {
		return stChangeLogHistMapper.retrieveStChangeLogHistListCnt(searchVO);
	}

}
