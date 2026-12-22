package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractReconService;
import kr.co.nurilife.dws.ft.service.FtFactContractReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactContractReconServiceImpl.java
 * @Description : 계약팩트 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     권혁진         최초생성
 * @ 2018.09.16     정수진         CSR-2018-0253 검색조건 기본값 변경
 * @ 2019.01.05     황보람         CSR-2019-0458 검색조건 기본값 변경
 * @ 2019.02.08     한승우         CSR-2019-0829 차세대 전환 대응
 * @ 2021.05.27     권혁진         CSR-2021-0476 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactContractReconService")
public class FtFactContractReconServiceImpl extends EgovAbstractServiceImpl implements FtFactContractReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractReconServiceImpl.class);

	/** FtFactContractReconMapper */
	@Resource(name = "ftFactContractReconMapper")
	private FtFactContractReconMapper ftFactContractReconMapper;

	/**
	 * 계약팩트 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactContractRecon(FtFactContractReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactContractReconMapper.registFtFactContractRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 계약팩트 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactContractRecon(FtFactContractReconVO vo) throws Exception {
		ftFactContractReconMapper.modifyFtFactContractRecon(vo);
	}

	/**
	 * 계약팩트 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactContractRecon(FtFactContractReconVO vo) throws Exception {
		ftFactContractReconMapper.removeFtFactContractRecon(vo);
	}

	/**
	 * 계약팩트 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractReconVO
	 * @return 조회한 계약팩트 대사
	 * @exception Exception
	 */
	@Override
	public FtFactContractReconVO retrieveFtFactContractRecon(FtFactContractReconVO vo) throws Exception {
		FtFactContractReconVO resultVO = ftFactContractReconMapper.retrieveFtFactContractRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약팩트 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactContractReconList(CmmDefaultVO searchVO) throws Exception {
		return ftFactContractReconMapper.retrieveFtFactContractReconList(searchVO);
	}

	/**
	 * 계약팩트 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactContractReconListCnt(CmmDefaultVO searchVO) {
		return ftFactContractReconMapper.retrieveFtFactContractReconListCnt(searchVO);
	}

}
