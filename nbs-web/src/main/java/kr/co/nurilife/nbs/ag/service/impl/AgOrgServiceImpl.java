package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.ag.service.AgOrgService;
import kr.co.nurilife.nbs.ag.service.AgOrgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AgOrgServiceImpl.java
 * @Description : 모집조직 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.21     한승우         최초생성
 * @ 2018.05.08     윤태식         CSR-2018-0029 신규 상품 대응
 * @ 2019.05.05     권혁진         CSR-2019-0621 페이징 오류 수정
 * @ 2020.12.02     황보람         CSR-2020-0645 페이징 오류 수정
 * @ 2021.06.17     정수진         CSR-2021-0392 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("agOrgService")
public class AgOrgServiceImpl extends EgovAbstractServiceImpl implements AgOrgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgOrgServiceImpl.class);

	/** AgOrgMapper */
	@Resource(name = "agOrgMapper")
	private AgOrgMapper agOrgMapper;

	/**
	 * 모집조직을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgOrgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAgOrg(AgOrgVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		agOrgMapper.registAgOrg(vo);
		return vo.getOrgCd();
	}

	/**
	 * 모집조직을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgOrgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAgOrg(AgOrgVO vo) throws Exception {
		agOrgMapper.modifyAgOrg(vo);
	}

	/**
	 * 모집조직을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgOrgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAgOrg(AgOrgVO vo) throws Exception {
		agOrgMapper.removeAgOrg(vo);
	}

	/**
	 * 모집조직을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgOrgVO
	 * @return 조회한 모집조직
	 * @exception Exception
	 */
	@Override
	public AgOrgVO retrieveAgOrg(AgOrgVO vo) throws Exception {
		AgOrgVO resultVO = agOrgMapper.retrieveAgOrg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 모집조직 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집조직 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAgOrgList(CmmDefaultVO searchVO) throws Exception {
		return agOrgMapper.retrieveAgOrgList(searchVO);
	}

	/**
	 * 모집조직 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집조직 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAgOrgListCnt(CmmDefaultVO searchVO) {
		return agOrgMapper.retrieveAgOrgListCnt(searchVO);
	}

}
