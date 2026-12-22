package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyRefundErrService;
import kr.co.nurilife.cpt.py.service.PyRefundErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyRefundErrServiceImpl.java
 * @Description : 환급금지급 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     정수진         최초생성
 * @ 2022.05.25     윤태식         CSR-2022-0171 검색조건 기본값 변경
 * @ 2024.03.24     윤태식         CSR-2024-0375 화면 항목 변경
 * @ 2024.10.09     정수진         CSR-2024-0038 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyRefundErrService")
public class PyRefundErrServiceImpl extends EgovAbstractServiceImpl implements PyRefundErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundErrServiceImpl.class);

	/** PyRefundErrMapper */
	@Resource(name = "pyRefundErrMapper")
	private PyRefundErrMapper pyRefundErrMapper;

	/**
	 * 환급금지급 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyRefundErr(PyRefundErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyRefundErrMapper.registPyRefundErr(vo);
		return vo.getRefundNo();
	}

	/**
	 * 환급금지급 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyRefundErr(PyRefundErrVO vo) throws Exception {
		pyRefundErrMapper.modifyPyRefundErr(vo);
	}

	/**
	 * 환급금지급 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyRefundErr(PyRefundErrVO vo) throws Exception {
		pyRefundErrMapper.removePyRefundErr(vo);
	}

	/**
	 * 환급금지급 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundErrVO
	 * @return 조회한 환급금지급 오류
	 * @exception Exception
	 */
	@Override
	public PyRefundErrVO retrievePyRefundErr(PyRefundErrVO vo) throws Exception {
		PyRefundErrVO resultVO = pyRefundErrMapper.retrievePyRefundErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환급금지급 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyRefundErrList(CmmDefaultVO searchVO) throws Exception {
		return pyRefundErrMapper.retrievePyRefundErrList(searchVO);
	}

	/**
	 * 환급금지급 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyRefundErrListCnt(CmmDefaultVO searchVO) {
		return pyRefundErrMapper.retrievePyRefundErrListCnt(searchVO);
	}

}
