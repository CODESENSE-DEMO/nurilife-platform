package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalAprvService;
import kr.co.nurilife.fis.fa.service.FaDisposalAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaDisposalAprvServiceImpl.java
 * @Description : 자산처분 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     조은비         최초생성
 * @ 2015.11.01     임재현         CSR-2015-0447 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faDisposalAprvService")
public class FaDisposalAprvServiceImpl extends EgovAbstractServiceImpl implements FaDisposalAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalAprvServiceImpl.class);

	/** FaDisposalAprvDAO */
	@Resource(name = "faDisposalAprvDAO")
	private FaDisposalAprvDAO faDisposalAprvDAO;

	/**
	 * 자산처분 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faDisposalAprvDAO.insertFaDisposalAprv(vo);
		return vo.getDisposalNo();
	}

	/**
	 * 자산처분 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		faDisposalAprvDAO.updateFaDisposalAprv(vo);
	}

	/**
	 * 자산처분 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		faDisposalAprvDAO.deleteFaDisposalAprv(vo);
	}

	/**
	 * 자산처분 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAprvVO
	 * @return 조회한 자산처분 결재
	 * @exception Exception
	 */
	@Override
	public FaDisposalAprvVO selectFaDisposalAprv(FaDisposalAprvVO vo) throws Exception {
		FaDisposalAprvVO resultVO = faDisposalAprvDAO.selectFaDisposalAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자산처분 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaDisposalAprvList(CmmDefaultVO searchVO) throws Exception {
		return faDisposalAprvDAO.selectFaDisposalAprvList(searchVO);
	}

	/**
	 * 자산처분 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaDisposalAprvListTotCnt(CmmDefaultVO searchVO) {
		return faDisposalAprvDAO.selectFaDisposalAprvListTotCnt(searchVO);
	}

}
