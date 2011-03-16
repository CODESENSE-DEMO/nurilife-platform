package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.sy.service.SyAuthService;
import kr.co.nurilife.nbs.sy.service.SyAuthVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : SyAuthServiceImpl.java
 * @Description : 권한 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     장혜린         최초생성
 * @ 2012.10.20     오지은         CSR-2012-0900 권한 체크 추가
 * @ 2022.04.06     황보람         CSR-2022-0672 화면 항목 변경
 * @ 2022.05.03     조은비         CSR-2022-0422 차세대 전환 대응
 * @ 2023.03.25     이정민         CSR-2023-0730 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("syAuthService")
public class SyAuthServiceImpl extends EgovAbstractServiceImpl implements SyAuthService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SyAuthServiceImpl.class);

	/** SyAuthDAO */
	@Resource(name = "syAuthDAO")
	private SyAuthDAO syAuthDAO;

	/**
	 * 권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyAuthVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSyAuth(SyAuthVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		syAuthDAO.insertSyAuth(vo);
		return vo.getAuthCd();
	}

	/**
	 * 권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyAuthVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSyAuth(SyAuthVO vo) throws Exception {
		syAuthDAO.updateSyAuth(vo);
	}

	/**
	 * 권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyAuthVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSyAuth(SyAuthVO vo) throws Exception {
		syAuthDAO.deleteSyAuth(vo);
	}

	/**
	 * 권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyAuthVO
	 * @return 조회한 권한
	 * @exception Exception
	 */
	@Override
	public SyAuthVO selectSyAuth(SyAuthVO vo) throws Exception {
		SyAuthVO resultVO = syAuthDAO.selectSyAuth(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 권한 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSyAuthList(CmmDefaultVO searchVO) throws Exception {
		return syAuthDAO.selectSyAuthList(searchVO);
	}

	/**
	 * 권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 권한 총 갯수
	 * @exception
	 */
	@Override
	public int selectSyAuthListTotCnt(CmmDefaultVO searchVO) {
		return syAuthDAO.selectSyAuthListTotCnt(searchVO);
	}

}
