package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbDocumentService;
import kr.co.nurilife.nbs.nb.service.NbDocumentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbDocumentServiceImpl.java
 * @Description : 구비서류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     신미경         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbDocumentService")
public class NbDocumentServiceImpl extends EgovAbstractServiceImpl implements NbDocumentService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbDocumentServiceImpl.class);

	/** NbDocumentDAO */
	@Resource(name = "nbDocumentDAO")
	private NbDocumentDAO nbDocumentDAO;

	/**
	 * 구비서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbDocumentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbDocument(NbDocumentVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbDocumentDAO.insertNbDocument(vo);
		return vo.getContNo();
	}

	/**
	 * 구비서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbDocumentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbDocument(NbDocumentVO vo) throws Exception {
		nbDocumentDAO.updateNbDocument(vo);
	}

	/**
	 * 구비서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbDocumentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbDocument(NbDocumentVO vo) throws Exception {
		nbDocumentDAO.deleteNbDocument(vo);
	}

	/**
	 * 구비서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDocumentVO
	 * @return 조회한 구비서류
	 * @exception Exception
	 */
	@Override
	public NbDocumentVO selectNbDocument(NbDocumentVO vo) throws Exception {
		NbDocumentVO resultVO = nbDocumentDAO.selectNbDocument(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 구비서류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 구비서류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbDocumentList(CmmDefaultVO searchVO) throws Exception {
		return nbDocumentDAO.selectNbDocumentList(searchVO);
	}

	/**
	 * 구비서류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 구비서류 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbDocumentListTotCnt(CmmDefaultVO searchVO) {
		return nbDocumentDAO.selectNbDocumentListTotCnt(searchVO);
	}

}
