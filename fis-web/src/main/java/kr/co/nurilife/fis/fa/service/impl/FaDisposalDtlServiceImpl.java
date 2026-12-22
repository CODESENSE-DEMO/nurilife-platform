package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalDtlService;
import kr.co.nurilife.fis.fa.service.FaDisposalDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaDisposalDtlServiceImpl.java
 * @Description : 자산처분 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     권혁진         최초생성
 * @ 2015.02.13     정수진         CSR-2015-0132 성능 개선(인덱스 힌트 추가)
 * @ 2016.12.20     서준호         CSR-2016-0172 권한 체크 추가
 * @ 2024.10.12     조은비         CSR-2024-0595 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faDisposalDtlService")
public class FaDisposalDtlServiceImpl extends EgovAbstractServiceImpl implements FaDisposalDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalDtlServiceImpl.class);

	/** FaDisposalDtlDAO */
	@Resource(name = "faDisposalDtlDAO")
	private FaDisposalDtlDAO faDisposalDtlDAO;

	/**
	 * 자산처분 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faDisposalDtlDAO.insertFaDisposalDtl(vo);
		return vo.getDisposalNo();
	}

	/**
	 * 자산처분 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		faDisposalDtlDAO.updateFaDisposalDtl(vo);
	}

	/**
	 * 자산처분 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		faDisposalDtlDAO.deleteFaDisposalDtl(vo);
	}

	/**
	 * 자산처분 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalDtlVO
	 * @return 조회한 자산처분 상세
	 * @exception Exception
	 */
	@Override
	public FaDisposalDtlVO selectFaDisposalDtl(FaDisposalDtlVO vo) throws Exception {
		FaDisposalDtlVO resultVO = faDisposalDtlDAO.selectFaDisposalDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자산처분 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaDisposalDtlList(CmmDefaultVO searchVO) throws Exception {
		return faDisposalDtlDAO.selectFaDisposalDtlList(searchVO);
	}

	/**
	 * 자산처분 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaDisposalDtlListTotCnt(CmmDefaultVO searchVO) {
		return faDisposalDtlDAO.selectFaDisposalDtlListTotCnt(searchVO);
	}

}
