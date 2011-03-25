package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwAuthorityService;
import kr.co.nurilife.nbs.uw.service.UwAuthorityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwAuthorityServiceImpl.java
 * @Description : 심사권한 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     김성훈         최초생성
 * @ 2012.08.07     황보람         CSR-2012-0539 금감원 지적사항 반영
 * @ 2020.11.06     박지영         CSR-2020-0385 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwAuthorityService")
public class UwAuthorityServiceImpl extends EgovAbstractServiceImpl implements UwAuthorityService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwAuthorityServiceImpl.class);

	/** UwAuthorityDAO */
	@Resource(name = "uwAuthorityDAO")
	private UwAuthorityDAO uwAuthorityDAO;

	/**
	 * 심사권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwAuthorityVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwAuthority(UwAuthorityVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwAuthorityDAO.insertUwAuthority(vo);
		return vo.getUwGradeCd();
	}

	/**
	 * 심사권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwAuthorityVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwAuthority(UwAuthorityVO vo) throws Exception {
		uwAuthorityDAO.updateUwAuthority(vo);
	}

	/**
	 * 심사권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwAuthorityVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwAuthority(UwAuthorityVO vo) throws Exception {
		uwAuthorityDAO.deleteUwAuthority(vo);
	}

	/**
	 * 심사권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwAuthorityVO
	 * @return 조회한 심사권한
	 * @exception Exception
	 */
	@Override
	public UwAuthorityVO selectUwAuthority(UwAuthorityVO vo) throws Exception {
		UwAuthorityVO resultVO = uwAuthorityDAO.selectUwAuthority(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 심사권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사권한 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwAuthorityList(CmmDefaultVO searchVO) throws Exception {
		return uwAuthorityDAO.selectUwAuthorityList(searchVO);
	}

	/**
	 * 심사권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사권한 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwAuthorityListTotCnt(CmmDefaultVO searchVO) {
		return uwAuthorityDAO.selectUwAuthorityListTotCnt(searchVO);
	}

}
