package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferHistService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyAutoTransferHistServiceImpl.java
 * @Description : 자동이체신청 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     한승우         최초생성
 * @ 2021.04.02     정수진         CSR-2021-0654 개인정보 마스킹 적용
 * @ 2022.03.12     권혁진         CSR-2022-0125 개인정보 마스킹 적용
 * @ 2023.10.27     오지은         CSR-2023-0492 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyAutoTransferHistService")
public class PyAutoTransferHistServiceImpl extends EgovAbstractServiceImpl implements PyAutoTransferHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferHistServiceImpl.class);

	/** PyAutoTransferHistMapper */
	@Resource(name = "pyAutoTransferHistMapper")
	private PyAutoTransferHistMapper pyAutoTransferHistMapper;

	/**
	 * 자동이체신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyAutoTransferHistMapper.registPyAutoTransferHist(vo);
		return vo.getAutoTransferNo();
	}

	/**
	 * 자동이체신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception {
		pyAutoTransferHistMapper.modifyPyAutoTransferHist(vo);
	}

	/**
	 * 자동이체신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception {
		pyAutoTransferHistMapper.removePyAutoTransferHist(vo);
	}

	/**
	 * 자동이체신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferHistVO
	 * @return 조회한 자동이체신청 변경이력
	 * @exception Exception
	 */
	@Override
	public PyAutoTransferHistVO retrievePyAutoTransferHist(PyAutoTransferHistVO vo) throws Exception {
		PyAutoTransferHistVO resultVO = pyAutoTransferHistMapper.retrievePyAutoTransferHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자동이체신청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyAutoTransferHistList(CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferHistMapper.retrievePyAutoTransferHistList(searchVO);
	}

	/**
	 * 자동이체신청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyAutoTransferHistListCnt(CmmDefaultVO searchVO) {
		return pyAutoTransferHistMapper.retrievePyAutoTransferHistListCnt(searchVO);
	}

}
