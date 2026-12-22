package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqClaimReqNotiService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqClaimReqNotiServiceImpl.java
 * @Description : 보험금청구 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     정수진         최초생성
 * @ 2019.01.16     김성훈         CSR-2019-0437 불필요 로그 정리
 * @ 2020.06.27     김성훈         CSR-2020-0398 성능 개선(인덱스 힌트 추가)
 * @ 2020.07.02     윤태식         CSR-2020-0268 차세대 전환 대응
 * @ 2020.09.22     윤태식         CSR-2020-0682 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqClaimReqNotiService")
public class RqClaimReqNotiServiceImpl extends EgovAbstractServiceImpl implements RqClaimReqNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqNotiServiceImpl.class);

	/** RqClaimReqNotiMapper */
	@Resource(name = "rqClaimReqNotiMapper")
	private RqClaimReqNotiMapper rqClaimReqNotiMapper;

	/**
	 * 보험금청구 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqClaimReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqClaimReqNotiMapper.registRqClaimReqNoti(vo);
		return vo.getClaimReqNo();
	}

	/**
	 * 보험금청구 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqClaimReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception {
		rqClaimReqNotiMapper.modifyRqClaimReqNoti(vo);
	}

	/**
	 * 보험금청구 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqClaimReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception {
		rqClaimReqNotiMapper.removeRqClaimReqNoti(vo);
	}

	/**
	 * 보험금청구 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqNotiVO
	 * @return 조회한 보험금청구 통지
	 * @exception Exception
	 */
	@Override
	public RqClaimReqNotiVO retrieveRqClaimReqNoti(RqClaimReqNotiVO vo) throws Exception {
		RqClaimReqNotiVO resultVO = rqClaimReqNotiMapper.retrieveRqClaimReqNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금청구 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqClaimReqNotiList(CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqNotiMapper.retrieveRqClaimReqNotiList(searchVO);
	}

	/**
	 * 보험금청구 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqClaimReqNotiListCnt(CmmDefaultVO searchVO) {
		return rqClaimReqNotiMapper.retrieveRqClaimReqNotiListCnt(searchVO);
	}

}
