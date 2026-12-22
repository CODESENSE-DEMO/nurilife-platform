package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionNotiService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpSubscriptionNotiServiceImpl.java
 * @Description : 보고서구독 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     박지영         최초생성
 * @ 2019.05.02     박지영         CSR-2019-0618 컬럼 추가에 따른 수정
 * @ 2022.07.10     최동욱         CSR-2022-0364 불필요 로그 정리
 * @ 2022.09.05     서준호         CSR-2022-0222 신규 상품 대응
 * @ 2024.07.02     한승우         CSR-2024-0065 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpSubscriptionNotiService")
public class RpSubscriptionNotiServiceImpl extends EgovAbstractServiceImpl implements RpSubscriptionNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionNotiServiceImpl.class);

	/** RpSubscriptionNotiMapper */
	@Resource(name = "rpSubscriptionNotiMapper")
	private RpSubscriptionNotiMapper rpSubscriptionNotiMapper;

	/**
	 * 보고서구독 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpSubscriptionNotiMapper.registRpSubscriptionNoti(vo);
		return vo.getSubscNo();
	}

	/**
	 * 보고서구독 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception {
		rpSubscriptionNotiMapper.modifyRpSubscriptionNoti(vo);
	}

	/**
	 * 보고서구독 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception {
		rpSubscriptionNotiMapper.removeRpSubscriptionNoti(vo);
	}

	/**
	 * 보고서구독 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionNotiVO
	 * @return 조회한 보고서구독 통지
	 * @exception Exception
	 */
	@Override
	public RpSubscriptionNotiVO retrieveRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception {
		RpSubscriptionNotiVO resultVO = rpSubscriptionNotiMapper.retrieveRpSubscriptionNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보고서구독 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpSubscriptionNotiList(CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionNotiMapper.retrieveRpSubscriptionNotiList(searchVO);
	}

	/**
	 * 보고서구독 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpSubscriptionNotiListCnt(CmmDefaultVO searchVO) {
		return rpSubscriptionNotiMapper.retrieveRpSubscriptionNotiListCnt(searchVO);
	}

}
