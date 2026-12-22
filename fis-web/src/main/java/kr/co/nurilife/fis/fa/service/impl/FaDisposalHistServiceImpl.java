package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalHistService;
import kr.co.nurilife.fis.fa.service.FaDisposalHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaDisposalHistServiceImpl.java
 * @Description : 자산처분 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     장혜린         최초생성
 * @ 2017.04.14     장혜린         CSR-2017-0190 컬럼 추가에 따른 수정
 * @ 2018.06.25     권혁진         CSR-2018-0598 개인정보 마스킹 적용
 * @ 2019.03.25     김성훈         CSR-2019-0218 금감원 지적사항 반영
 * @ 2024.12.04     김성훈         CSR-2024-0567 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faDisposalHistService")
public class FaDisposalHistServiceImpl extends EgovAbstractServiceImpl implements FaDisposalHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalHistServiceImpl.class);

	/** FaDisposalHistDAO */
	@Resource(name = "faDisposalHistDAO")
	private FaDisposalHistDAO faDisposalHistDAO;

	/**
	 * 자산처분 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faDisposalHistDAO.insertFaDisposalHist(vo);
		return vo.getDisposalNo();
	}

	/**
	 * 자산처분 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		faDisposalHistDAO.updateFaDisposalHist(vo);
	}

	/**
	 * 자산처분 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		faDisposalHistDAO.deleteFaDisposalHist(vo);
	}

	/**
	 * 자산처분 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalHistVO
	 * @return 조회한 자산처분 변경이력
	 * @exception Exception
	 */
	@Override
	public FaDisposalHistVO selectFaDisposalHist(FaDisposalHistVO vo) throws Exception {
		FaDisposalHistVO resultVO = faDisposalHistDAO.selectFaDisposalHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자산처분 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaDisposalHistList(CmmDefaultVO searchVO) throws Exception {
		return faDisposalHistDAO.selectFaDisposalHistList(searchVO);
	}

	/**
	 * 자산처분 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaDisposalHistListTotCnt(CmmDefaultVO searchVO) {
		return faDisposalHistDAO.selectFaDisposalHistListTotCnt(searchVO);
	}

}
