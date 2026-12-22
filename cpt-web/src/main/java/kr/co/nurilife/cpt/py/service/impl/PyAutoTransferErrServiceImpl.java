package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferErrService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyAutoTransferErrServiceImpl.java
 * @Description : 자동이체신청 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     황보람         최초생성
 * @ 2022.11.14     서준호         CSR-2022-0443 성능 개선(인덱스 힌트 추가)
 * @ 2023.01.25     권혁진         CSR-2023-0491 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyAutoTransferErrService")
public class PyAutoTransferErrServiceImpl extends EgovAbstractServiceImpl implements PyAutoTransferErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferErrServiceImpl.class);

	/** PyAutoTransferErrMapper */
	@Resource(name = "pyAutoTransferErrMapper")
	private PyAutoTransferErrMapper pyAutoTransferErrMapper;

	/**
	 * 자동이체신청 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyAutoTransferErrMapper.registPyAutoTransferErr(vo);
		return vo.getAutoTransferNo();
	}

	/**
	 * 자동이체신청 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception {
		pyAutoTransferErrMapper.modifyPyAutoTransferErr(vo);
	}

	/**
	 * 자동이체신청 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception {
		pyAutoTransferErrMapper.removePyAutoTransferErr(vo);
	}

	/**
	 * 자동이체신청 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferErrVO
	 * @return 조회한 자동이체신청 오류
	 * @exception Exception
	 */
	@Override
	public PyAutoTransferErrVO retrievePyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception {
		PyAutoTransferErrVO resultVO = pyAutoTransferErrMapper.retrievePyAutoTransferErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자동이체신청 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyAutoTransferErrList(CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferErrMapper.retrievePyAutoTransferErrList(searchVO);
	}

	/**
	 * 자동이체신청 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyAutoTransferErrListCnt(CmmDefaultVO searchVO) {
		return pyAutoTransferErrMapper.retrievePyAutoTransferErrListCnt(searchVO);
	}

}
