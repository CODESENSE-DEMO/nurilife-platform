package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtService;
import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbDeviceTrgtServiceImpl.java
 * @Description : 등록기기 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     한승우         최초생성
 * @ 2020.07.23     서준호         CSR-2020-0764 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbDeviceTrgtService")
public class MbDeviceTrgtServiceImpl extends EgovAbstractServiceImpl implements MbDeviceTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceTrgtServiceImpl.class);

	/** MbDeviceTrgtMapper */
	@Resource(name = "mbDeviceTrgtMapper")
	private MbDeviceTrgtMapper mbDeviceTrgtMapper;

	/**
	 * 등록기기 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbDeviceTrgtMapper.registMbDeviceTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 등록기기 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception {
		mbDeviceTrgtMapper.modifyMbDeviceTrgt(vo);
	}

	/**
	 * 등록기기 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception {
		mbDeviceTrgtMapper.removeMbDeviceTrgt(vo);
	}

	/**
	 * 등록기기 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceTrgtVO
	 * @return 조회한 등록기기 처리대상
	 * @exception Exception
	 */
	@Override
	public MbDeviceTrgtVO retrieveMbDeviceTrgt(MbDeviceTrgtVO vo) throws Exception {
		MbDeviceTrgtVO resultVO = mbDeviceTrgtMapper.retrieveMbDeviceTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 등록기기 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbDeviceTrgtList(CmmDefaultVO searchVO) throws Exception {
		return mbDeviceTrgtMapper.retrieveMbDeviceTrgtList(searchVO);
	}

	/**
	 * 등록기기 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbDeviceTrgtListCnt(CmmDefaultVO searchVO) {
		return mbDeviceTrgtMapper.retrieveMbDeviceTrgtListCnt(searchVO);
	}

}
