package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceErrService;
import kr.co.nurilife.cpt.mb.service.MbDeviceErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbDeviceErrServiceImpl.java
 * @Description : 등록기기 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     장혜린         최초생성
 * @ 2021.05.19     황보람         CSR-2021-0051 조회조건 추가
 * @ 2024.02.14     윤태식         CSR-2024-0498 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbDeviceErrService")
public class MbDeviceErrServiceImpl extends EgovAbstractServiceImpl implements MbDeviceErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceErrServiceImpl.class);

	/** MbDeviceErrMapper */
	@Resource(name = "mbDeviceErrMapper")
	private MbDeviceErrMapper mbDeviceErrMapper;

	/**
	 * 등록기기 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbDeviceErr(MbDeviceErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbDeviceErrMapper.registMbDeviceErr(vo);
		return vo.getDeviceNo();
	}

	/**
	 * 등록기기 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbDeviceErr(MbDeviceErrVO vo) throws Exception {
		mbDeviceErrMapper.modifyMbDeviceErr(vo);
	}

	/**
	 * 등록기기 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbDeviceErr(MbDeviceErrVO vo) throws Exception {
		mbDeviceErrMapper.removeMbDeviceErr(vo);
	}

	/**
	 * 등록기기 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceErrVO
	 * @return 조회한 등록기기 오류
	 * @exception Exception
	 */
	@Override
	public MbDeviceErrVO retrieveMbDeviceErr(MbDeviceErrVO vo) throws Exception {
		MbDeviceErrVO resultVO = mbDeviceErrMapper.retrieveMbDeviceErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 등록기기 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbDeviceErrList(CmmDefaultVO searchVO) throws Exception {
		return mbDeviceErrMapper.retrieveMbDeviceErrList(searchVO);
	}

	/**
	 * 등록기기 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbDeviceErrListCnt(CmmDefaultVO searchVO) {
		return mbDeviceErrMapper.retrieveMbDeviceErrListCnt(searchVO);
	}

}
