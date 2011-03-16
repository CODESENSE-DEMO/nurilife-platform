package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.sy.service.SyUserService;
import kr.co.nurilife.nbs.sy.service.SyUserVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyUserServiceImpl.java
 * @Description : 사용자 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     오지은         최초생성
 * @ 2013.02.21     서준호         CSR-2013-0618 컬럼 추가에 따른 수정
 * @ 2019.01.20     김성훈         CSR-2019-0864 화면 항목 변경
 * @ 2024.01.26     윤태식         CSR-2024-0822 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("syUserService")
public class SyUserServiceImpl extends EgovAbstractServiceImpl implements SyUserService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyUserServiceImpl.class);

	/** SyUserDAO */
	@Resource(name = "syUserDAO")
	private SyUserDAO syUserDAO;

	/**
	 * 사용자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyUserVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSyUser(SyUserVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		syUserDAO.insertSyUser(vo);
		return vo.getUserId();
	}

	/**
	 * 사용자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyUserVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSyUser(SyUserVO vo) throws Exception {
		syUserDAO.updateSyUser(vo);
	}

	/**
	 * 사용자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyUserVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSyUser(SyUserVO vo) throws Exception {
		syUserDAO.deleteSyUser(vo);
	}

	/**
	 * 사용자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyUserVO
	 * @return 조회한 사용자
	 * @exception Exception
	 */
	@Override
	public SyUserVO selectSyUser(SyUserVO vo) throws Exception {
		SyUserVO resultVO = syUserDAO.selectSyUser(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 사용자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 사용자 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSyUserList(CmmDefaultVO searchVO) throws Exception {
		return syUserDAO.selectSyUserList(searchVO);
	}

	/**
	 * 사용자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 사용자 총 갯수
	 * @exception
	 */
	@Override
	public int selectSyUserListTotCnt(CmmDefaultVO searchVO) {
		return syUserDAO.selectSyUserListTotCnt(searchVO);
	}

}
