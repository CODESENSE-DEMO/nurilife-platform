package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadHistService;
import kr.co.nurilife.sfa.ld.service.LdLeadHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdLeadHistServiceImpl.java
 * @Description : 가망고객 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     권혁진         최초생성
 * @ 2017.11.07     윤태식         CSR-2017-0300 성능 개선(인덱스 힌트 추가)
 * @ 2017.11.19     권혁진         CSR-2017-0760 상품 개정 반영
 * @ 2018.06.12     신미경         CSR-2018-0751 정렬순서 변경
 * @ 2020.12.23     김성훈         CSR-2020-0405 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldLeadHistService")
public class LdLeadHistServiceImpl extends EgovAbstractServiceImpl implements LdLeadHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadHistServiceImpl.class);

	/** LdLeadHistMapper */
	@Resource(name = "ldLeadHistMapper")
	private LdLeadHistMapper ldLeadHistMapper;

	/**
	 * 가망고객 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdLeadHist(LdLeadHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ldLeadHistMapper.registLdLeadHist(vo);
		return vo.getLeadNo();
	}

	/**
	 * 가망고객 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdLeadHist(LdLeadHistVO vo) throws Exception {
		ldLeadHistMapper.modifyLdLeadHist(vo);
	}

	/**
	 * 가망고객 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdLeadHist(LdLeadHistVO vo) throws Exception {
		ldLeadHistMapper.removeLdLeadHist(vo);
	}

	/**
	 * 가망고객 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadHistVO
	 * @return 조회한 가망고객 변경이력
	 * @exception Exception
	 */
	@Override
	public LdLeadHistVO retrieveLdLeadHist(LdLeadHistVO vo) throws Exception {
		LdLeadHistVO resultVO = ldLeadHistMapper.retrieveLdLeadHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가망고객 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdLeadHistList(CmmDefaultVO searchVO) throws Exception {
		return ldLeadHistMapper.retrieveLdLeadHistList(searchVO);
	}

	/**
	 * 가망고객 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdLeadHistListCnt(CmmDefaultVO searchVO) {
		return ldLeadHistMapper.retrieveLdLeadHistListCnt(searchVO);
	}

}
