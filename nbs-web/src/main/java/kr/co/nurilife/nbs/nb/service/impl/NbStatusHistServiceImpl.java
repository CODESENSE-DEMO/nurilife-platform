package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbStatusHistService;
import kr.co.nurilife.nbs.nb.service.NbStatusHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbStatusHistServiceImpl.java
 * @Description : 청약상태이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.24     서준호         최초생성
 * @ 2014.03.21     조은비         CSR-2014-0527 불필요 로그 정리
 * @ 2014.11.05     정수진         CSR-2014-0085 개인정보 마스킹 적용
 * @ 2022.11.19     강민호         CSR-2022-0726 불필요 로그 정리
 * @ 2023.07.17     정수진         CSR-2023-0613 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbStatusHistService")
public class NbStatusHistServiceImpl extends EgovAbstractServiceImpl implements NbStatusHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbStatusHistServiceImpl.class);

	/** NbStatusHistDAO */
	@Resource(name = "nbStatusHistDAO")
	private NbStatusHistDAO nbStatusHistDAO;

	/**
	 * 청약상태이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbStatusHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbStatusHist(NbStatusHistVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbStatusHistDAO.insertNbStatusHist(vo);
		return vo.getContNo();
	}

	/**
	 * 청약상태이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbStatusHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbStatusHist(NbStatusHistVO vo) throws Exception {
		nbStatusHistDAO.updateNbStatusHist(vo);
	}

	/**
	 * 청약상태이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbStatusHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbStatusHist(NbStatusHistVO vo) throws Exception {
		nbStatusHistDAO.deleteNbStatusHist(vo);
	}

	/**
	 * 청약상태이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbStatusHistVO
	 * @return 조회한 청약상태이력
	 * @exception Exception
	 */
	@Override
	public NbStatusHistVO selectNbStatusHist(NbStatusHistVO vo) throws Exception {
		NbStatusHistVO resultVO = nbStatusHistDAO.selectNbStatusHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 청약상태이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약상태이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbStatusHistList(CmmDefaultVO searchVO) throws Exception {
		return nbStatusHistDAO.selectNbStatusHistList(searchVO);
	}

	/**
	 * 청약상태이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약상태이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbStatusHistListTotCnt(CmmDefaultVO searchVO) {
		return nbStatusHistDAO.selectNbStatusHistListTotCnt(searchVO);
	}

}
