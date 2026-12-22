package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactClaimMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactClaimMonClsServiceImpl.java
 * @Description : 보험금팩트 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     박지영         최초생성
 * @ 2020.05.25     황보람         CSR-2020-0035 조회조건 추가
 * @ 2023.04.09     정수진         CSR-2023-0412 정렬순서 변경
 * @ 2023.06.20     오지은         CSR-2023-0816 운영 오류 수정
 * @ 2024.12.18     임재현         CSR-2024-0149 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactClaimMonClsService")
public class FtFactClaimMonClsServiceImpl extends EgovAbstractServiceImpl implements FtFactClaimMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimMonClsServiceImpl.class);

	/** FtFactClaimMonClsMapper */
	@Resource(name = "ftFactClaimMonClsMapper")
	private FtFactClaimMonClsMapper ftFactClaimMonClsMapper;

	/**
	 * 보험금팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactClaimMonClsMapper.registFtFactClaimMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 보험금팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception {
		ftFactClaimMonClsMapper.modifyFtFactClaimMonCls(vo);
	}

	/**
	 * 보험금팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception {
		ftFactClaimMonClsMapper.removeFtFactClaimMonCls(vo);
	}

	/**
	 * 보험금팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimMonClsVO
	 * @return 조회한 보험금팩트 월마감
	 * @exception Exception
	 */
	@Override
	public FtFactClaimMonClsVO retrieveFtFactClaimMonCls(FtFactClaimMonClsVO vo) throws Exception {
		FtFactClaimMonClsVO resultVO = ftFactClaimMonClsMapper.retrieveFtFactClaimMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactClaimMonClsList(CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimMonClsMapper.retrieveFtFactClaimMonClsList(searchVO);
	}

	/**
	 * 보험금팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactClaimMonClsListCnt(CmmDefaultVO searchVO) {
		return ftFactClaimMonClsMapper.retrieveFtFactClaimMonClsListCnt(searchVO);
	}

}
