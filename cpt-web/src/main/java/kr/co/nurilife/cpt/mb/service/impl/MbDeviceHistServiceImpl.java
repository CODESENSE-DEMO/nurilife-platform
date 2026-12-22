package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceHistService;
import kr.co.nurilife.cpt.mb.service.MbDeviceHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbDeviceHistServiceImpl.java
 * @Description : 등록기기 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     한승우         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbDeviceHistService")
public class MbDeviceHistServiceImpl extends EgovAbstractServiceImpl implements MbDeviceHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceHistServiceImpl.class);

	/** MbDeviceHistMapper */
	@Resource(name = "mbDeviceHistMapper")
	private MbDeviceHistMapper mbDeviceHistMapper;

	/**
	 * 등록기기 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbDeviceHist(MbDeviceHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbDeviceHistMapper.registMbDeviceHist(vo);
		return vo.getDeviceNo();
	}

	/**
	 * 등록기기 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbDeviceHist(MbDeviceHistVO vo) throws Exception {
		mbDeviceHistMapper.modifyMbDeviceHist(vo);
	}

	/**
	 * 등록기기 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbDeviceHist(MbDeviceHistVO vo) throws Exception {
		mbDeviceHistMapper.removeMbDeviceHist(vo);
	}

	/**
	 * 등록기기 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceHistVO
	 * @return 조회한 등록기기 변경이력
	 * @exception Exception
	 */
	@Override
	public MbDeviceHistVO retrieveMbDeviceHist(MbDeviceHistVO vo) throws Exception {
		MbDeviceHistVO resultVO = mbDeviceHistMapper.retrieveMbDeviceHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 등록기기 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbDeviceHistList(CmmDefaultVO searchVO) throws Exception {
		return mbDeviceHistMapper.retrieveMbDeviceHistList(searchVO);
	}

	/**
	 * 등록기기 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbDeviceHistListCnt(CmmDefaultVO searchVO) {
		return mbDeviceHistMapper.retrieveMbDeviceHistListCnt(searchVO);
	}

}
