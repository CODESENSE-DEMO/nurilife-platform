package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileErrService;
import kr.co.nurilife.dws.st.service.StSourceFileErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StSourceFileErrServiceImpl.java
 * @Description : 원천파일 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     정수진         최초생성
 * @ 2021.10.27     조은비         CSR-2021-0489 검색조건 기본값 변경
 * @ 2023.03.02     한승우         CSR-2023-0450 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stSourceFileErrService")
public class StSourceFileErrServiceImpl extends EgovAbstractServiceImpl implements StSourceFileErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileErrServiceImpl.class);

	/** StSourceFileErrMapper */
	@Resource(name = "stSourceFileErrMapper")
	private StSourceFileErrMapper stSourceFileErrMapper;

	/**
	 * 원천파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStSourceFileErr(StSourceFileErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stSourceFileErrMapper.registStSourceFileErr(vo);
		return vo.getSrcFileNo();
	}

	/**
	 * 원천파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStSourceFileErr(StSourceFileErrVO vo) throws Exception {
		stSourceFileErrMapper.modifyStSourceFileErr(vo);
	}

	/**
	 * 원천파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStSourceFileErr(StSourceFileErrVO vo) throws Exception {
		stSourceFileErrMapper.removeStSourceFileErr(vo);
	}

	/**
	 * 원천파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileErrVO
	 * @return 조회한 원천파일 오류
	 * @exception Exception
	 */
	@Override
	public StSourceFileErrVO retrieveStSourceFileErr(StSourceFileErrVO vo) throws Exception {
		StSourceFileErrVO resultVO = stSourceFileErrMapper.retrieveStSourceFileErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천파일 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStSourceFileErrList(CmmDefaultVO searchVO) throws Exception {
		return stSourceFileErrMapper.retrieveStSourceFileErrList(searchVO);
	}

	/**
	 * 원천파일 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStSourceFileErrListCnt(CmmDefaultVO searchVO) {
		return stSourceFileErrMapper.retrieveStSourceFileErrListCnt(searchVO);
	}

}
