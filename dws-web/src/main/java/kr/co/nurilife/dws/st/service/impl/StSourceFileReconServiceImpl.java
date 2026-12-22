package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileReconService;
import kr.co.nurilife.dws.st.service.StSourceFileReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StSourceFileReconServiceImpl.java
 * @Description : 원천파일 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     황보람         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stSourceFileReconService")
public class StSourceFileReconServiceImpl extends EgovAbstractServiceImpl implements StSourceFileReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileReconServiceImpl.class);

	/** StSourceFileReconMapper */
	@Resource(name = "stSourceFileReconMapper")
	private StSourceFileReconMapper stSourceFileReconMapper;

	/**
	 * 원천파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStSourceFileRecon(StSourceFileReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stSourceFileReconMapper.registStSourceFileRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 원천파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStSourceFileRecon(StSourceFileReconVO vo) throws Exception {
		stSourceFileReconMapper.modifyStSourceFileRecon(vo);
	}

	/**
	 * 원천파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStSourceFileRecon(StSourceFileReconVO vo) throws Exception {
		stSourceFileReconMapper.removeStSourceFileRecon(vo);
	}

	/**
	 * 원천파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileReconVO
	 * @return 조회한 원천파일 대사
	 * @exception Exception
	 */
	@Override
	public StSourceFileReconVO retrieveStSourceFileRecon(StSourceFileReconVO vo) throws Exception {
		StSourceFileReconVO resultVO = stSourceFileReconMapper.retrieveStSourceFileRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천파일 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStSourceFileReconList(CmmDefaultVO searchVO) throws Exception {
		return stSourceFileReconMapper.retrieveStSourceFileReconList(searchVO);
	}

	/**
	 * 원천파일 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStSourceFileReconListCnt(CmmDefaultVO searchVO) {
		return stSourceFileReconMapper.retrieveStSourceFileReconListCnt(searchVO);
	}

}
