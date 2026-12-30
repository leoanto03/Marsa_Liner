package com.feedertech.master.user;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.stereotype.Component;

import com.feedertech.common.auditlog.AuditLogService;

@Component
public class UserLogoutSuccessHandler extends SimpleUrlLogoutSuccessHandler {

	@Autowired
	AuditLogService auditLogService;
	
	@Autowired
	UserMasterService userMasterService;

	@Override
	public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
			throws IOException, ServletException {
System.out.println("LogOut3");
try {
	System.out.println("LogOut4");
		if (authentication != null) {
			System.out.println("LogOut5");
			UserDetail userDetail = (UserDetail) authentication.getPrincipal();
		//	auditLogService.insertSessionLog(authentication.getName(), request.getHeader("X-FORWARDED-FOR"), "Logout");
			userMasterService.insertUserLogIp(userDetail, "LOGOUT");
			System.out.println("LogOut6");
		}
		System.out.println("LogOut7");
//		ServletContext context = request.getServletContext();
//		String audioFilePath = context.getRealPath("/img/Bye.mp3");
//		File audioFile = new File(audioFilePath);
//		   Media hit = new Media(audioFile.toURI().toString());
//	        MediaPlayer mediaPlayer = new MediaPlayer(hit);
//	        mediaPlayer.play();
		/*AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
		AudioFormat format = audioStream.getFormat();
		 
		DataLine.Info info = new DataLine.Info(Clip.class, format);
		Clip audioClip = (Clip) AudioSystem.getLine(info);
		audioClip.open(audioStream);
		audioClip.start();
		audioClip.close();
		audioStream.close();*/
	        System.out.println("LogOut8");
		super.onLogoutSuccess(request, response, authentication);
		System.out.println("LogOut9");
}catch (Exception e) {
	// TODO: handle exception
	e.printStackTrace();
}
	}
}