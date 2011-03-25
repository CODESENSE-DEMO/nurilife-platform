package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.uw.service.UwMemoService;
import kr.co.nurilife.nbs.uw.service.UwMemoVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : UwMemoServiceImpl.java
 * @Description : 심사메모 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     한승우         최초생성
 * @ 2013.01.25     강민호         CSR-2013-0649 차세대 전환 대응
 * @ 2015.10.03     장혜린         CSR-2015-0013 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwMemoService")
public class UwMemoServiceImpl extends EgovAbstractServiceImpl implements UwMemoService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwMemoServiceImpl.class);

	/** UwMemoDAO */
	@Resource(name = "uwMemoDAO")
	private UwMemoDAO uwMemoDAO;

	/**
	 * 심사메모을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwMemoVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertUwMemo(UwMemoVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		uwMemoDAO.insertUwMemo(vo);
		return vo.getContNo();
	}

	/**
	 * 심사메모을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwMemoVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateUwMemo(UwMemoVO vo) throws Exception {
		uwMemoDAO.updateUwMemo(vo);
	}

	/**
	 * 심사메모을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwMemoVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteUwMemo(UwMemoVO vo) throws Exception {
		uwMemoDAO.deleteUwMemo(vo);
	}

	/**
	 * 심사메모을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwMemoVO
	 * @return 조회한 심사메모
	 * @exception Exception
	 */
	@Override
	public UwMemoVO selectUwMemo(UwMemoVO vo) throws Exception {
		UwMemoVO resultVO = uwMemoDAO.selectUwMemo(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 심사메모 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사메모 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectUwMemoList(CmmDefaultVO searchVO) throws Exception {
		return uwMemoDAO.selectUwMemoList(searchVO);
	}

	/**
	 * 심사메모 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사메모 총 갯수
	 * @exception
	 */
	@Override
	public int selectUwMemoListTotCnt(CmmDefaultVO searchVO) {
		return uwMemoDAO.selectUwMemoListTotCnt(searchVO);
	}

}
