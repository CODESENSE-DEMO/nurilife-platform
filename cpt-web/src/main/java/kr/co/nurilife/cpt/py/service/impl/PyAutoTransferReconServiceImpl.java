package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferReconService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyAutoTransferReconServiceImpl.java
 * @Description : 자동이체신청 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     황보람         최초생성
 * @ 2020.05.13     황보람         CSR-2020-0870 화면 항목 변경
 * @ 2021.09.21     윤태식         CSR-2021-0666 예외처리 보완
 * @ 2023.06.24     박지영         CSR-2023-0120 개인정보 마스킹 적용
 * @ 2023.08.03     이정민         CSR-2023-0665 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyAutoTransferReconService")
public class PyAutoTransferReconServiceImpl extends EgovAbstractServiceImpl implements PyAutoTransferReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferReconServiceImpl.class);

	/** PyAutoTransferReconMapper */
	@Resource(name = "pyAutoTransferReconMapper")
	private PyAutoTransferReconMapper pyAutoTransferReconMapper;

	/**
	 * 자동이체신청 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyAutoTransferReconMapper.registPyAutoTransferRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 자동이체신청 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception {
		pyAutoTransferReconMapper.modifyPyAutoTransferRecon(vo);
	}

	/**
	 * 자동이체신청 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception {
		pyAutoTransferReconMapper.removePyAutoTransferRecon(vo);
	}

	/**
	 * 자동이체신청 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferReconVO
	 * @return 조회한 자동이체신청 대사
	 * @exception Exception
	 */
	@Override
	public PyAutoTransferReconVO retrievePyAutoTransferRecon(PyAutoTransferReconVO vo) throws Exception {
		PyAutoTransferReconVO resultVO = pyAutoTransferReconMapper.retrievePyAutoTransferRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자동이체신청 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyAutoTransferReconList(CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferReconMapper.retrievePyAutoTransferReconList(searchVO);
	}

	/**
	 * 자동이체신청 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyAutoTransferReconListCnt(CmmDefaultVO searchVO) {
		return pyAutoTransferReconMapper.retrievePyAutoTransferReconListCnt(searchVO);
	}

}
