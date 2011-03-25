package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwRuleMstService;
import kr.co.nurilife.nbs.uw.service.UwRuleMstVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwRuleMstServiceImpl.java
 * @Description : 심사룰마스터 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     박지영         최초생성
 * @ 2017.11.11     최동욱         CSR-2017-0202 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwRuleMstService")
public class UwRuleMstServiceImpl extends EgovAbstractServiceImpl implements UwRuleMstService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwRuleMstServiceImpl.class);

	/** UwRuleMstDAO */
	@Resource(name = "uwRuleMstDAO")
	private UwRuleMstDAO uwRuleMstDAO;

	/**
	 * 심사룰마스터을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwRuleMstVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwRuleMst(UwRuleMstVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwRuleMstDAO.insertUwRuleMst(vo);
		return vo.getRuleVer();
	}

	/**
	 * 심사룰마스터을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwRuleMstVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwRuleMst(UwRuleMstVO vo) throws Exception {
		uwRuleMstDAO.updateUwRuleMst(vo);
	}

	/**
	 * 심사룰마스터을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwRuleMstVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwRuleMst(UwRuleMstVO vo) throws Exception {
		uwRuleMstDAO.deleteUwRuleMst(vo);
	}

	/**
	 * 심사룰마스터을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwRuleMstVO
	 * @return 조회한 심사룰마스터
	 * @exception Exception
	 */
	@Override
	public UwRuleMstVO selectUwRuleMst(UwRuleMstVO vo) throws Exception {
		UwRuleMstVO resultVO = uwRuleMstDAO.selectUwRuleMst(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 심사룰마스터 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사룰마스터 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwRuleMstList(CmmDefaultVO searchVO) throws Exception {
		return uwRuleMstDAO.selectUwRuleMstList(searchVO);
	}

	/**
	 * 심사룰마스터 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사룰마스터 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwRuleMstListTotCnt(CmmDefaultVO searchVO) {
		return uwRuleMstDAO.selectUwRuleMstListTotCnt(searchVO);
	}

}
