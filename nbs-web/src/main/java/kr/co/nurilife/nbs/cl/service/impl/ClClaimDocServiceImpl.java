package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cl.service.ClClaimDocService;
import kr.co.nurilife.nbs.cl.service.ClClaimDocVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ClClaimDocServiceImpl.java
 * @Description : 청구서류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.24     윤태식         최초생성
 * @ 2017.05.07     권혁진         CSR-2017-0801 신규 상품 대응
 * @ 2022.04.19     임재현         CSR-2022-0581 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("clClaimDocService")
public class ClClaimDocServiceImpl extends EgovAbstractServiceImpl implements ClClaimDocService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClClaimDocServiceImpl.class);

	/** ClClaimDocMapper */
	@Resource(name = "clClaimDocMapper")
	private ClClaimDocMapper clClaimDocMapper;

	/**
	 * 청구서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClClaimDocVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registClClaimDoc(ClClaimDocVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		clClaimDocMapper.registClClaimDoc(vo);
		return vo.getClaimNo();
	}

	/**
	 * 청구서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClClaimDocVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyClClaimDoc(ClClaimDocVO vo) throws Exception {
		clClaimDocMapper.modifyClClaimDoc(vo);
	}

	/**
	 * 청구서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClClaimDocVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeClClaimDoc(ClClaimDocVO vo) throws Exception {
		clClaimDocMapper.removeClClaimDoc(vo);
	}

	/**
	 * 청구서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClClaimDocVO
	 * @return 조회한 청구서류
	 * @exception Exception
	 */
	@Override
	public ClClaimDocVO retrieveClClaimDoc(ClClaimDocVO vo) throws Exception {
		ClClaimDocVO resultVO = clClaimDocMapper.retrieveClClaimDoc(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 청구서류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청구서류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveClClaimDocList(CmmDefaultVO searchVO) throws Exception {
		return clClaimDocMapper.retrieveClClaimDocList(searchVO);
	}

	/**
	 * 청구서류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청구서류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveClClaimDocListCnt(CmmDefaultVO searchVO) {
		return clClaimDocMapper.retrieveClClaimDocListCnt(searchVO);
	}

}
