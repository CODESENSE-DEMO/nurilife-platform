package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeAtchService;
import kr.co.nurilife.cpt.bd.service.BdNoticeAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdNoticeAtchServiceImpl.java
 * @Description : 공지사항 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     이정민         최초생성
 * @ 2023.07.03     한승우         CSR-2023-0061 차세대 전환 대응
 * @ 2023.07.27     이정민         CSR-2023-0155 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdNoticeAtchService")
public class BdNoticeAtchServiceImpl extends EgovAbstractServiceImpl implements BdNoticeAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeAtchServiceImpl.class);

	/** BdNoticeAtchMapper */
	@Resource(name = "bdNoticeAtchMapper")
	private BdNoticeAtchMapper bdNoticeAtchMapper;

	/**
	 * 공지사항 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdNoticeAtch(BdNoticeAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdNoticeAtchMapper.registBdNoticeAtch(vo);
		return vo.getNoticeNo();
	}

	/**
	 * 공지사항 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdNoticeAtch(BdNoticeAtchVO vo) throws Exception {
		bdNoticeAtchMapper.modifyBdNoticeAtch(vo);
	}

	/**
	 * 공지사항 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdNoticeAtch(BdNoticeAtchVO vo) throws Exception {
		bdNoticeAtchMapper.removeBdNoticeAtch(vo);
	}

	/**
	 * 공지사항 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeAtchVO
	 * @return 조회한 공지사항 첨부
	 * @exception Exception
	 */
	@Override
	public BdNoticeAtchVO retrieveBdNoticeAtch(BdNoticeAtchVO vo) throws Exception {
		BdNoticeAtchVO resultVO = bdNoticeAtchMapper.retrieveBdNoticeAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 공지사항 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdNoticeAtchList(CmmDefaultVO searchVO) throws Exception {
		return bdNoticeAtchMapper.retrieveBdNoticeAtchList(searchVO);
	}

	/**
	 * 공지사항 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdNoticeAtchListCnt(CmmDefaultVO searchVO) {
		return bdNoticeAtchMapper.retrieveBdNoticeAtchListCnt(searchVO);
	}

}
