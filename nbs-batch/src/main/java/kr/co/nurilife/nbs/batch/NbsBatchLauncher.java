package kr.co.nurilife.nbs.batch;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Class Name : NbsBatchLauncher.java
 * @Description : 통합 배치 실행 진입점 (운영 스케줄러 Control-M 에서 쉘로 호출)
 *   java -jar nbs-batch.jar {JOB_ID|ALL} [기준일자 yyyyMMdd]
 */
public final class NbsBatchLauncher {

	private NbsBatchLauncher() {
	}

	public static void main(String[] args) throws Exception {
		String jobId = args.length > 0 ? args[0] : "ALL";
		String baseDt = args.length > 1 ? args[1] : new SimpleDateFormat("yyyyMMdd").format(new Date());
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("batch-context.xml");
		try {
			NbsUnifiedBatch batch = ctx.getBean("nbsUnifiedBatch", NbsUnifiedBatch.class);
			Map<String, Integer> result = batch.run(jobId, baseDt);
			System.out.println("RESULT " + result);
			System.exit(result.get("ERROR") > 0 ? 1 : 0);
		} finally {
			ctx.close();
		}
	}
}
