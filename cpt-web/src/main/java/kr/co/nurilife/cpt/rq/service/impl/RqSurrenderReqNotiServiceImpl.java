package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqNotiService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqSurrenderReqNotiServiceImpl.java
 * @Description : 해약신청 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     정수진         최초생성
 * @ 2019.07.22     오지은         CSR-2019-0525 차세대 전환 대응
 * @ 2020.06.25     임재현         CSR-2020-0771 검색조건 기본값 변경
 * @ 2021.03.15     권혁진         CSR-2021-0728 화면 항목 변경
 * @ 2022.12.06     신미경         CSR-2022-0616 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqSurrenderReqNotiService")
public class RqSurrenderReqNotiServiceImpl extends EgovAbstractServiceImpl implements RqSurrenderReqNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqNotiServiceImpl.class);

	/** RqSurrenderReqNotiMapper */
	@Resource(name = "rqSurrenderReqNotiMapper")
	private RqSurrenderReqNotiMapper rqSurrenderReqNotiMapper;

	/**
	 * 해약신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rqSurrenderReqNotiMapper.registRqSurrenderReqNoti(vo);
		return vo.getSurrReqNo();
	}

	/**
	 * 해약신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception {
		rqSurrenderReqNotiMapper.modifyRqSurrenderReqNoti(vo);
	}

	/**
	 * 해약신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception {
		rqSurrenderReqNotiMapper.removeRqSurrenderReqNoti(vo);
	}

	/**
	 * 해약신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return 조회한 해약신청 통지
	 * @exception Exception
	 */
	@Override
	public RqSurrenderReqNotiVO retrieveRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception {
		RqSurrenderReqNotiVO resultVO = rqSurrenderReqNotiMapper.retrieveRqSurrenderReqNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 해약신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqSurrenderReqNotiList(CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqNotiMapper.retrieveRqSurrenderReqNotiList(searchVO);
	}

	/**
	 * 해약신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqSurrenderReqNotiListCnt(CmmDefaultVO searchVO) {
		return rqSurrenderReqNotiMapper.retrieveRqSurrenderReqNotiListCnt(searchVO);
	}

}
