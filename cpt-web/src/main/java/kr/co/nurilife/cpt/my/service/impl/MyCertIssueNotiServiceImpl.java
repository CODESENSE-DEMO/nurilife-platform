package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueNotiService;
import kr.co.nurilife.cpt.my.service.MyCertIssueNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyCertIssueNotiServiceImpl.java
 * @Description : 증명서발급 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     신미경         최초생성
 * @ 2023.10.12     권혁진         CSR-2023-0820 불필요 로그 정리
 * @ 2024.05.22     최동욱         CSR-2024-0330 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myCertIssueNotiService")
public class MyCertIssueNotiServiceImpl extends EgovAbstractServiceImpl implements MyCertIssueNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueNotiServiceImpl.class);

	/** MyCertIssueNotiMapper */
	@Resource(name = "myCertIssueNotiMapper")
	private MyCertIssueNotiMapper myCertIssueNotiMapper;

	/**
	 * 증명서발급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myCertIssueNotiMapper.registMyCertIssueNoti(vo);
		return vo.getCertNo();
	}

	/**
	 * 증명서발급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception {
		myCertIssueNotiMapper.modifyMyCertIssueNoti(vo);
	}

	/**
	 * 증명서발급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception {
		myCertIssueNotiMapper.removeMyCertIssueNoti(vo);
	}

	/**
	 * 증명서발급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueNotiVO
	 * @return 조회한 증명서발급 통지
	 * @exception Exception
	 */
	@Override
	public MyCertIssueNotiVO retrieveMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception {
		MyCertIssueNotiVO resultVO = myCertIssueNotiMapper.retrieveMyCertIssueNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 증명서발급 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyCertIssueNotiList(CmmDefaultVO searchVO) throws Exception {
		return myCertIssueNotiMapper.retrieveMyCertIssueNotiList(searchVO);
	}

	/**
	 * 증명서발급 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyCertIssueNotiListCnt(CmmDefaultVO searchVO) {
		return myCertIssueNotiMapper.retrieveMyCertIssueNotiListCnt(searchVO);
	}

}
