package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactContractMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactContractMonClsServiceImpl.java
 * @Description : 계약팩트 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     이정민         최초생성
 * @ 2021.12.06     윤태식         CSR-2021-0891 차세대 전환 대응
 * @ 2023.05.21     서준호         CSR-2023-0885 권한 체크 추가
 * @ 2024.03.18     임재현         CSR-2024-0056 차세대 전환 대응
 * @ 2024.06.17     신미경         CSR-2024-0330 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactContractMonClsService")
public class FtFactContractMonClsServiceImpl extends EgovAbstractServiceImpl implements FtFactContractMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractMonClsServiceImpl.class);

	/** FtFactContractMonClsMapper */
	@Resource(name = "ftFactContractMonClsMapper")
	private FtFactContractMonClsMapper ftFactContractMonClsMapper;

	/**
	 * 계약팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactContractMonClsMapper.registFtFactContractMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 계약팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception {
		ftFactContractMonClsMapper.modifyFtFactContractMonCls(vo);
	}

	/**
	 * 계약팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception {
		ftFactContractMonClsMapper.removeFtFactContractMonCls(vo);
	}

	/**
	 * 계약팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractMonClsVO
	 * @return 조회한 계약팩트 월마감
	 * @exception Exception
	 */
	@Override
	public FtFactContractMonClsVO retrieveFtFactContractMonCls(FtFactContractMonClsVO vo) throws Exception {
		FtFactContractMonClsVO resultVO = ftFactContractMonClsMapper.retrieveFtFactContractMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약팩트 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactContractMonClsList(CmmDefaultVO searchVO) throws Exception {
		return ftFactContractMonClsMapper.retrieveFtFactContractMonClsList(searchVO);
	}

	/**
	 * 계약팩트 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactContractMonClsListCnt(CmmDefaultVO searchVO) {
		return ftFactContractMonClsMapper.retrieveFtFactContractMonClsListCnt(searchVO);
	}

}
