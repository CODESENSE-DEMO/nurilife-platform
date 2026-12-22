package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyRefundNotiService;
import kr.co.nurilife.cpt.py.service.PyRefundNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyRefundNotiServiceImpl.java
 * @Description : 환급금지급 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyRefundNotiService")
public class PyRefundNotiServiceImpl extends EgovAbstractServiceImpl implements PyRefundNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundNotiServiceImpl.class);

	/** PyRefundNotiMapper */
	@Resource(name = "pyRefundNotiMapper")
	private PyRefundNotiMapper pyRefundNotiMapper;

	/**
	 * 환급금지급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyRefundNoti(PyRefundNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyRefundNotiMapper.registPyRefundNoti(vo);
		return vo.getRefundNo();
	}

	/**
	 * 환급금지급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyRefundNoti(PyRefundNotiVO vo) throws Exception {
		pyRefundNotiMapper.modifyPyRefundNoti(vo);
	}

	/**
	 * 환급금지급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyRefundNoti(PyRefundNotiVO vo) throws Exception {
		pyRefundNotiMapper.removePyRefundNoti(vo);
	}

	/**
	 * 환급금지급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundNotiVO
	 * @return 조회한 환급금지급 통지
	 * @exception Exception
	 */
	@Override
	public PyRefundNotiVO retrievePyRefundNoti(PyRefundNotiVO vo) throws Exception {
		PyRefundNotiVO resultVO = pyRefundNotiMapper.retrievePyRefundNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환급금지급 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyRefundNotiList(CmmDefaultVO searchVO) throws Exception {
		return pyRefundNotiMapper.retrievePyRefundNotiList(searchVO);
	}

	/**
	 * 환급금지급 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyRefundNotiListCnt(CmmDefaultVO searchVO) {
		return pyRefundNotiMapper.retrievePyRefundNotiListCnt(searchVO);
	}

}
