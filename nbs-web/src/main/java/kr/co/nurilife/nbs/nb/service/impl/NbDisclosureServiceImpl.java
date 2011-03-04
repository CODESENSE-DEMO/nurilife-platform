package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbDisclosureService;
import kr.co.nurilife.nbs.nb.service.NbDisclosureVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbDisclosureServiceImpl.java
 * @Description : 고지사항 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     윤태식         최초생성
 * @ 2012.08.02     신미경         CSR-2012-0559 권한 체크 추가
 * @ 2015.05.03     신미경         CSR-2015-0859 권한 체크 추가
 * @ 2020.09.12     최동욱         CSR-2020-0277 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbDisclosureService")
public class NbDisclosureServiceImpl extends EgovAbstractServiceImpl implements NbDisclosureService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbDisclosureServiceImpl.class);

	/** NbDisclosureDAO */
	@Resource(name = "nbDisclosureDAO")
	private NbDisclosureDAO nbDisclosureDAO;

	/**
	 * 고지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbDisclosureVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbDisclosure(NbDisclosureVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbDisclosureDAO.insertNbDisclosure(vo);
		return vo.getContNo();
	}

	/**
	 * 고지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbDisclosureVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbDisclosure(NbDisclosureVO vo) throws Exception {
		nbDisclosureDAO.updateNbDisclosure(vo);
	}

	/**
	 * 고지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbDisclosureVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbDisclosure(NbDisclosureVO vo) throws Exception {
		nbDisclosureDAO.deleteNbDisclosure(vo);
	}

	/**
	 * 고지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDisclosureVO
	 * @return 조회한 고지사항
	 * @exception Exception
	 */
	@Override
	public NbDisclosureVO selectNbDisclosure(NbDisclosureVO vo) throws Exception {
		NbDisclosureVO resultVO = nbDisclosureDAO.selectNbDisclosure(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지사항 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbDisclosureList(CmmDefaultVO searchVO) throws Exception {
		return nbDisclosureDAO.selectNbDisclosureList(searchVO);
	}

	/**
	 * 고지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지사항 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbDisclosureListTotCnt(CmmDefaultVO searchVO) {
		return nbDisclosureDAO.selectNbDisclosureListTotCnt(searchVO);
	}

}
