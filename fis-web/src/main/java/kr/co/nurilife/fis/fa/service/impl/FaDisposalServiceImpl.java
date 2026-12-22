package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalService;
import kr.co.nurilife.fis.fa.service.FaDisposalVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.fa.service.FaDisposalFlow;
import kr.co.nurilife.fis.fa.service.FaDisposalValidator;

/**
 * @Class Name : FaDisposalServiceImpl.java
 * @Description : 자산처분 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     서준호         최초생성
 * @ 2019.02.23     박지영         CSR-2019-0627 화면 항목 변경
 * @ 2020.04.05     오지은         CSR-2020-0061 차세대 전환 대응
 * @ 2023.03.01     신미경         CSR-2023-0111 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faDisposalService")
public class FaDisposalServiceImpl extends EgovAbstractServiceImpl implements FaDisposalService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalServiceImpl.class);

	/** FaDisposalDAO */
	@Resource(name = "faDisposalDAO")
	private FaDisposalDAO faDisposalDAO;

	@Resource(name = "faDisposalProcMapper")
	private FaDisposalProcMapper faDisposalProcMapper;

	/**
	 * 자산처분을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaDisposalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaDisposal(FaDisposalVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(FaDisposalFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		FaDisposalValidator.check(vo);
		faDisposalDAO.insertFaDisposal(vo);
		return vo.getDisposalNo();
	}

	/**
	 * 자산처분을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaDisposalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaDisposal(FaDisposalVO vo) throws Exception {
		FaDisposalVO saved = lock(vo);
		if (!FaDisposalFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(FaDisposalFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		FaDisposalValidator.check(vo);
		faDisposalDAO.updateFaDisposal(vo);
	}

	/**
	 * 자산처분을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaDisposalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaDisposal(FaDisposalVO vo) throws Exception {
		FaDisposalVO saved = lock(vo);
		if (!FaDisposalFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + FaDisposalFlow.RULE.stateName(saved.getStatCd()));
		}
		faDisposalDAO.deleteFaDisposal(vo);
	}

	/**
	 * 자산처분을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaDisposalVO
	 * @return 조회한 자산처분
	 * @exception Exception
	 */
	@Override
	public FaDisposalVO selectFaDisposal(FaDisposalVO vo) throws Exception {
		FaDisposalVO resultVO = faDisposalDAO.selectFaDisposal(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 자산처분 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaDisposalList(CmmDefaultVO searchVO) throws Exception {
		return faDisposalDAO.selectFaDisposalList(searchVO);
	}

	/**
	 * 자산처분 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자산처분 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaDisposalListTotCnt(CmmDefaultVO searchVO) {
		return faDisposalDAO.selectFaDisposalListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private FaDisposalVO lock(FaDisposalVO vo) throws Exception {
		FaDisposalVO saved = faDisposalProcMapper.selectForUpdate(vo.getDisposalNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
