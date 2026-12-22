package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalAtchService;
import kr.co.nurilife.fis.fa.service.FaDisposalAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaDisposalAtchServiceImpl.java
 * @Description : 자산처분 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     장혜린         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faDisposalAtchService")
public class FaDisposalAtchServiceImpl extends EgovAbstractServiceImpl implements FaDisposalAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalAtchServiceImpl.class);

	/** FaDisposalAtchDAO */
	@Resource(name = "faDisposalAtchDAO")
	private FaDisposalAtchDAO faDisposalAtchDAO;

	/**
	 * 자산처분 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faDisposalAtchDAO.insertFaDisposalAtch(vo);
		return vo.getDisposalNo();
	}

	/**
	 * 자산처분 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		faDisposalAtchDAO.updateFaDisposalAtch(vo);
	}

	/**
	 * 자산처분 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		faDisposalAtchDAO.deleteFaDisposalAtch(vo);
	}

	/**
	 * 자산처분 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalAtchVO
	 * @return 조회한 자산처분 첨부
	 * @exception Exception
	 */
	@Override
	public FaDisposalAtchVO selectFaDisposalAtch(FaDisposalAtchVO vo) throws Exception {
		FaDisposalAtchVO resultVO = faDisposalAtchDAO.selectFaDisposalAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자산처분 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaDisposalAtchList(CmmDefaultVO searchVO) throws Exception {
		return faDisposalAtchDAO.selectFaDisposalAtchList(searchVO);
	}

	/**
	 * 자산처분 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaDisposalAtchListTotCnt(CmmDefaultVO searchVO) {
		return faDisposalAtchDAO.selectFaDisposalAtchListTotCnt(searchVO);
	}

}
