package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceNotiService;
import kr.co.nurilife.cpt.mb.service.MbDeviceNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbDeviceNotiServiceImpl.java
 * @Description : 등록기기 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     최동욱         최초생성
 * @ 2020.04.14     오지은         CSR-2020-0599 권한 체크 추가
 * @ 2021.10.20     서준호         CSR-2021-0771 화면 항목 변경
 * @ 2022.08.03     윤태식         CSR-2022-0482 성능 개선(인덱스 힌트 추가)
 * @ 2023.01.24     서준호         CSR-2023-0416 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbDeviceNotiService")
public class MbDeviceNotiServiceImpl extends EgovAbstractServiceImpl implements MbDeviceNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceNotiServiceImpl.class);

	/** MbDeviceNotiMapper */
	@Resource(name = "mbDeviceNotiMapper")
	private MbDeviceNotiMapper mbDeviceNotiMapper;

	/**
	 * 등록기기 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbDeviceNoti(MbDeviceNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbDeviceNotiMapper.registMbDeviceNoti(vo);
		return vo.getDeviceNo();
	}

	/**
	 * 등록기기 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbDeviceNoti(MbDeviceNotiVO vo) throws Exception {
		mbDeviceNotiMapper.modifyMbDeviceNoti(vo);
	}

	/**
	 * 등록기기 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbDeviceNoti(MbDeviceNotiVO vo) throws Exception {
		mbDeviceNotiMapper.removeMbDeviceNoti(vo);
	}

	/**
	 * 등록기기 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceNotiVO
	 * @return 조회한 등록기기 통지
	 * @exception Exception
	 */
	@Override
	public MbDeviceNotiVO retrieveMbDeviceNoti(MbDeviceNotiVO vo) throws Exception {
		MbDeviceNotiVO resultVO = mbDeviceNotiMapper.retrieveMbDeviceNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 등록기기 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbDeviceNotiList(CmmDefaultVO searchVO) throws Exception {
		return mbDeviceNotiMapper.retrieveMbDeviceNotiList(searchVO);
	}

	/**
	 * 등록기기 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbDeviceNotiListCnt(CmmDefaultVO searchVO) {
		return mbDeviceNotiMapper.retrieveMbDeviceNotiListCnt(searchVO);
	}

}
