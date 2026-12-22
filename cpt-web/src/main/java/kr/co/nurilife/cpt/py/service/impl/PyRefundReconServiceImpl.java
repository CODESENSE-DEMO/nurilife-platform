package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyRefundReconService;
import kr.co.nurilife.cpt.py.service.PyRefundReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyRefundReconServiceImpl.java
 * @Description : 환급금지급 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyRefundReconService")
public class PyRefundReconServiceImpl extends EgovAbstractServiceImpl implements PyRefundReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundReconServiceImpl.class);

	/** PyRefundReconMapper */
	@Resource(name = "pyRefundReconMapper")
	private PyRefundReconMapper pyRefundReconMapper;

	/**
	 * 환급금지급 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyRefundRecon(PyRefundReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyRefundReconMapper.registPyRefundRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 환급금지급 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyRefundRecon(PyRefundReconVO vo) throws Exception {
		pyRefundReconMapper.modifyPyRefundRecon(vo);
	}

	/**
	 * 환급금지급 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyRefundRecon(PyRefundReconVO vo) throws Exception {
		pyRefundReconMapper.removePyRefundRecon(vo);
	}

	/**
	 * 환급금지급 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundReconVO
	 * @return 조회한 환급금지급 대사
	 * @exception Exception
	 */
	@Override
	public PyRefundReconVO retrievePyRefundRecon(PyRefundReconVO vo) throws Exception {
		PyRefundReconVO resultVO = pyRefundReconMapper.retrievePyRefundRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환급금지급 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyRefundReconList(CmmDefaultVO searchVO) throws Exception {
		return pyRefundReconMapper.retrievePyRefundReconList(searchVO);
	}

	/**
	 * 환급금지급 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyRefundReconListCnt(CmmDefaultVO searchVO) {
		return pyRefundReconMapper.retrievePyRefundReconListCnt(searchVO);
	}

}
