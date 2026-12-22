package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferNotiService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyAutoTransferNotiServiceImpl.java
 * @Description : 자동이체신청 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     권혁진         최초생성
 * @ 2022.07.10     이정민         CSR-2022-0556 개인정보 마스킹 적용
 * @ 2023.01.19     황보람         CSR-2023-0403 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyAutoTransferNotiService")
public class PyAutoTransferNotiServiceImpl extends EgovAbstractServiceImpl implements PyAutoTransferNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferNotiServiceImpl.class);

	/** PyAutoTransferNotiMapper */
	@Resource(name = "pyAutoTransferNotiMapper")
	private PyAutoTransferNotiMapper pyAutoTransferNotiMapper;

	/**
	 * 자동이체신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyAutoTransferNotiMapper.registPyAutoTransferNoti(vo);
		return vo.getAutoTransferNo();
	}

	/**
	 * 자동이체신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception {
		pyAutoTransferNotiMapper.modifyPyAutoTransferNoti(vo);
	}

	/**
	 * 자동이체신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception {
		pyAutoTransferNotiMapper.removePyAutoTransferNoti(vo);
	}

	/**
	 * 자동이체신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferNotiVO
	 * @return 조회한 자동이체신청 통지
	 * @exception Exception
	 */
	@Override
	public PyAutoTransferNotiVO retrievePyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception {
		PyAutoTransferNotiVO resultVO = pyAutoTransferNotiMapper.retrievePyAutoTransferNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자동이체신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyAutoTransferNotiList(CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferNotiMapper.retrievePyAutoTransferNotiList(searchVO);
	}

	/**
	 * 자동이체신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyAutoTransferNotiListCnt(CmmDefaultVO searchVO) {
		return pyAutoTransferNotiMapper.retrievePyAutoTransferNotiListCnt(searchVO);
	}

}
