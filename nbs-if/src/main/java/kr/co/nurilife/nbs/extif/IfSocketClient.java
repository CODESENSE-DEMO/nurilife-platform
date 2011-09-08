package kr.co.nurilife.nbs.extif;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Class Name : IfSocketClient.java
 * @Description : 대외기관 TCP 전문 송수신 (동기, 1건 1연결)
 * <pre>
 * 운영 접속정보는 if-config.properties (기관별 VAN/전용선 IP)
 * 수신은 전문길이(앞 4byte)를 먼저 읽고 나머지를 읽는다.
 * </pre>
 */
public class IfSocketClient {

	private static final Logger LOGGER = LoggerFactory.getLogger(IfSocketClient.class);

	private final String host;
	private final int port;

	public IfSocketClient(String host, int port) {
		this.host = host;
		this.port = port;
	}

	public <T extends IfMsgBase> T sendAndReceive(IfMsgBase req, T res) throws IOException {
		Socket socket = new Socket(host, port);
		OutputStream out = socket.getOutputStream();
		byte[] reqBytes = req.encode();
		LOGGER.info("SEND " + req.getMsgCd() + " " + reqBytes.length + "byte");
		out.write(reqBytes);
		out.flush();

		DataInputStream in = new DataInputStream(socket.getInputStream());
		byte[] lenBytes = new byte[4];
		in.readFully(lenBytes);
		int total = Integer.parseInt(new String(lenBytes, IfFieldUtil.CHARSET).trim());
		byte[] all = new byte[total];
		System.arraycopy(lenBytes, 0, all, 0, 4);
		in.readFully(all, 4, total - 4);
		res.decode(all);
		LOGGER.info("RECV " + res.getMsgCd() + " resp=" + res.getRespCd());
		socket.close();
		return res;
	}
}
