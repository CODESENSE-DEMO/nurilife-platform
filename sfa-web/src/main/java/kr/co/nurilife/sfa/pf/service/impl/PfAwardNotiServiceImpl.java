package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardNotiService;
import kr.co.nurilife.sfa.pf.service.PfAwardNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfAwardNotiServiceImpl.java
 * @Description : 시상 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     서준호         최초생성
 * @ 2018.08.07     박지영         CSR-2018-0690 상품 개정 반영
 * @ 2019.08.18     서준호         CSR-2019-0200 개인정보 마스킹 적용
 * @ 2023.08.18     오지은         CSR-2023-0558 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfAwardNotiService")
public class PfAwardNotiServiceImpl extends EgovAbstractServiceImpl implements PfAwardNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardNotiServiceImpl.class);

	/** PfAwardNotiMapper */
	@Resource(name = "pfAwardNotiMapper")
	private PfAwardNotiMapper pfAwardNotiMapper;

	/**
	 * 시상 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfAwardNoti(PfAwardNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfAwardNotiMapper.registPfAwardNoti(vo);
		return vo.getAwardNo();
	}

	/**
	 * 시상 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfAwardNoti(PfAwardNotiVO vo) throws Exception {
		pfAwardNotiMapper.modifyPfAwardNoti(vo);
	}

	/**
	 * 시상 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfAwardNoti(PfAwardNotiVO vo) throws Exception {
		pfAwardNotiMapper.removePfAwardNoti(vo);
	}

	/**
	 * 시상 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardNotiVO
	 * @return 조회한 시상 통지
	 * @exception Exception
	 */
	@Override
	public PfAwardNotiVO retrievePfAwardNoti(PfAwardNotiVO vo) throws Exception {
		PfAwardNotiVO resultVO = pfAwardNotiMapper.retrievePfAwardNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시상 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfAwardNotiList(CmmDefaultVO searchVO) throws Exception {
		return pfAwardNotiMapper.retrievePfAwardNotiList(searchVO);
	}

	/**
	 * 시상 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfAwardNotiListCnt(CmmDefaultVO searchVO) {
		return pfAwardNotiMapper.retrievePfAwardNotiListCnt(searchVO);
	}

}
