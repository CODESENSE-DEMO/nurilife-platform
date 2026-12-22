package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileAtchService;
import kr.co.nurilife.dws.st.service.StSourceFileAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : StSourceFileAtchServiceImpl.java
 * @Description : 원천파일 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     한승우         최초생성
 * @ 2020.05.27     이정민         CSR-2020-0321 개인정보 마스킹 적용
 * @ 2023.06.06     조은비         CSR-2023-0693 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stSourceFileAtchService")
public class StSourceFileAtchServiceImpl extends EgovAbstractServiceImpl implements StSourceFileAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileAtchServiceImpl.class);

	/** StSourceFileAtchMapper */
	@Resource(name = "stSourceFileAtchMapper")
	private StSourceFileAtchMapper stSourceFileAtchMapper;

	/**
	 * 원천파일 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStSourceFileAtch(StSourceFileAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		stSourceFileAtchMapper.registStSourceFileAtch(vo);
		return vo.getSrcFileNo();
	}

	/**
	 * 원천파일 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStSourceFileAtch(StSourceFileAtchVO vo) throws Exception {
		stSourceFileAtchMapper.modifyStSourceFileAtch(vo);
	}

	/**
	 * 원천파일 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStSourceFileAtch(StSourceFileAtchVO vo) throws Exception {
		stSourceFileAtchMapper.removeStSourceFileAtch(vo);
	}

	/**
	 * 원천파일 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileAtchVO
	 * @return 조회한 원천파일 첨부
	 * @exception Exception
	 */
	@Override
	public StSourceFileAtchVO retrieveStSourceFileAtch(StSourceFileAtchVO vo) throws Exception {
		StSourceFileAtchVO resultVO = stSourceFileAtchMapper.retrieveStSourceFileAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천파일 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStSourceFileAtchList(CmmDefaultVO searchVO) throws Exception {
		return stSourceFileAtchMapper.retrieveStSourceFileAtchList(searchVO);
	}

	/**
	 * 원천파일 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStSourceFileAtchListCnt(CmmDefaultVO searchVO) {
		return stSourceFileAtchMapper.retrieveStSourceFileAtchListCnt(searchVO);
	}

}
