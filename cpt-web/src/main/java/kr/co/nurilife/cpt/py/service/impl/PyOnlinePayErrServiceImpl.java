package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyOnlinePayErrService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyOnlinePayErrServiceImpl.java
 * @Description : 온라인납입 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     이정민         최초생성
 * @ 2019.05.11     조은비         CSR-2019-0799 예외처리 보완
 * @ 2019.05.26     정수진         CSR-2019-0754 차세대 전환 대응
 * @ 2021.02.24     박지영         CSR-2021-0289 조회조건 추가
 * @ 2022.01.23     조은비         CSR-2022-0415 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyOnlinePayErrService")
public class PyOnlinePayErrServiceImpl extends EgovAbstractServiceImpl implements PyOnlinePayErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayErrServiceImpl.class);

	/** PyOnlinePayErrMapper */
	@Resource(name = "pyOnlinePayErrMapper")
	private PyOnlinePayErrMapper pyOnlinePayErrMapper;

	/**
	 * 온라인납입 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyOnlinePayErrMapper.registPyOnlinePayErr(vo);
		return vo.getOnlinePayNo();
	}

	/**
	 * 온라인납입 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception {
		pyOnlinePayErrMapper.modifyPyOnlinePayErr(vo);
	}

	/**
	 * 온라인납입 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception {
		pyOnlinePayErrMapper.removePyOnlinePayErr(vo);
	}

	/**
	 * 온라인납입 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayErrVO
	 * @return 조회한 온라인납입 오류
	 * @exception Exception
	 */
	@Override
	public PyOnlinePayErrVO retrievePyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception {
		PyOnlinePayErrVO resultVO = pyOnlinePayErrMapper.retrievePyOnlinePayErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인납입 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyOnlinePayErrList(CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayErrMapper.retrievePyOnlinePayErrList(searchVO);
	}

	/**
	 * 온라인납입 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyOnlinePayErrListCnt(CmmDefaultVO searchVO) {
		return pyOnlinePayErrMapper.retrievePyOnlinePayErrListCnt(searchVO);
	}

}
