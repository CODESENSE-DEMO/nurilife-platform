package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileService;
import kr.co.nurilife.dws.st.service.StSourceFileVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.st.service.StSourceFileFlow;
import kr.co.nurilife.dws.st.service.StSourceFileValidator;

/**
 * @Class Name : StSourceFileServiceImpl.java
 * @Description : 원천파일 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     한승우         최초생성
 * @ 2021.05.23     신미경         CSR-2021-0783 검색조건 기본값 변경
 * @ 2024.01.17     박지영         CSR-2024-0282 권한 체크 추가
 * @ 2024.10.28     권혁진         CSR-2024-0809 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stSourceFileService")
public class StSourceFileServiceImpl extends EgovAbstractServiceImpl implements StSourceFileService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileServiceImpl.class);

	/** StSourceFileMapper */
	@Resource(name = "stSourceFileMapper")
	private StSourceFileMapper stSourceFileMapper;

	@Resource(name = "stSourceFileProcMapper")
	private StSourceFileProcMapper stSourceFileProcMapper;

	/**
	 * 원천파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StSourceFileVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registStSourceFile(StSourceFileVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(StSourceFileFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		StSourceFileValidator.check(vo);
		stSourceFileMapper.registStSourceFile(vo);
		return vo.getSrcFileNo();
	}

	/**
	 * 원천파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StSourceFileVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyStSourceFile(StSourceFileVO vo) throws Exception {
		StSourceFileVO saved = lock(vo);
		if (!StSourceFileFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(StSourceFileFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		StSourceFileValidator.check(vo);
		stSourceFileMapper.modifyStSourceFile(vo);
	}

	/**
	 * 원천파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StSourceFileVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeStSourceFile(StSourceFileVO vo) throws Exception {
		StSourceFileVO saved = lock(vo);
		if (!StSourceFileFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + StSourceFileFlow.RULE.stateName(saved.getStatCd()));
		}
		stSourceFileMapper.removeStSourceFile(vo);
	}

	/**
	 * 원천파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StSourceFileVO
	 * @return 조회한 원천파일
	 * @exception Exception
	 */
	@Override
	public StSourceFileVO retrieveStSourceFile(StSourceFileVO vo) throws Exception {
		StSourceFileVO resultVO = stSourceFileMapper.retrieveStSourceFile(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 원천파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveStSourceFileList(CmmDefaultVO searchVO) throws Exception {
		return stSourceFileMapper.retrieveStSourceFileList(searchVO);
	}

	/**
	 * 원천파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천파일 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveStSourceFileListCnt(CmmDefaultVO searchVO) {
		return stSourceFileMapper.retrieveStSourceFileListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private StSourceFileVO lock(StSourceFileVO vo) throws Exception {
		StSourceFileVO saved = stSourceFileProcMapper.selectForUpdate(vo.getSrcFileNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
