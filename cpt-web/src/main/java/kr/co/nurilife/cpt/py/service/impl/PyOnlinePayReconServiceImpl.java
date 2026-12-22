package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyOnlinePayReconService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PyOnlinePayReconServiceImpl.java
 * @Description : 온라인납입 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyOnlinePayReconService")
public class PyOnlinePayReconServiceImpl extends EgovAbstractServiceImpl implements PyOnlinePayReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayReconServiceImpl.class);

	/** PyOnlinePayReconMapper */
	@Resource(name = "pyOnlinePayReconMapper")
	private PyOnlinePayReconMapper pyOnlinePayReconMapper;

	/**
	 * 온라인납입 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pyOnlinePayReconMapper.registPyOnlinePayRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 온라인납입 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception {
		pyOnlinePayReconMapper.modifyPyOnlinePayRecon(vo);
	}

	/**
	 * 온라인납입 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception {
		pyOnlinePayReconMapper.removePyOnlinePayRecon(vo);
	}

	/**
	 * 온라인납입 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayReconVO
	 * @return 조회한 온라인납입 대사
	 * @exception Exception
	 */
	@Override
	public PyOnlinePayReconVO retrievePyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception {
		PyOnlinePayReconVO resultVO = pyOnlinePayReconMapper.retrievePyOnlinePayRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 온라인납입 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePyOnlinePayReconList(CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayReconMapper.retrievePyOnlinePayReconList(searchVO);
	}

	/**
	 * 온라인납입 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePyOnlinePayReconListCnt(CmmDefaultVO searchVO) {
		return pyOnlinePayReconMapper.retrievePyOnlinePayReconListCnt(searchVO);
	}

}
