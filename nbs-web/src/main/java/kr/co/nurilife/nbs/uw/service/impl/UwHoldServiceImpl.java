package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwHoldService;
import kr.co.nurilife.nbs.uw.service.UwHoldVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwHoldServiceImpl.java
 * @Description : 심사보류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     권혁진         최초생성
 * @ 2013.04.12     임재현         CSR-2013-0195 검색조건 기본값 변경
 * @ 2016.04.04     윤태식         CSR-2016-0501 금감원 지적사항 반영
 * @ 2020.04.15     최동욱         CSR-2020-0271 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwHoldService")
public class UwHoldServiceImpl extends EgovAbstractServiceImpl implements UwHoldService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwHoldServiceImpl.class);

	/** UwHoldDAO */
	@Resource(name = "uwHoldDAO")
	private UwHoldDAO uwHoldDAO;

	/**
	 * 심사보류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwHoldVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwHold(UwHoldVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwHoldDAO.insertUwHold(vo);
		return vo.getContNo();
	}

	/**
	 * 심사보류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwHoldVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwHold(UwHoldVO vo) throws Exception {
		uwHoldDAO.updateUwHold(vo);
	}

	/**
	 * 심사보류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwHoldVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwHold(UwHoldVO vo) throws Exception {
		uwHoldDAO.deleteUwHold(vo);
	}

	/**
	 * 심사보류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwHoldVO
	 * @return 조회한 심사보류
	 * @exception Exception
	 */
	@Override
	public UwHoldVO selectUwHold(UwHoldVO vo) throws Exception {
		UwHoldVO resultVO = uwHoldDAO.selectUwHold(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 심사보류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사보류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwHoldList(CmmDefaultVO searchVO) throws Exception {
		return uwHoldDAO.selectUwHoldList(searchVO);
	}

	/**
	 * 심사보류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사보류 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwHoldListTotCnt(CmmDefaultVO searchVO) {
		return uwHoldDAO.selectUwHoldListTotCnt(searchVO);
	}

}
