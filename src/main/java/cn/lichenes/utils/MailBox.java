package cn.lichenes.utils;

import com.sun.mail.util.MailSSLSocketFactory;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.security.GeneralSecurityException;
import java.util.Properties;

public class MailBox {
	
	public static String getCode(String email) {
		String random = null;
		Properties props = new Properties();
		props.setProperty("mail.debug", "true");
		props.setProperty("mail.smtp.auth", "true"); //发送服务器需要身份验证
		props.setProperty("mail.host", "smtp.qq.com");//发送邮件服务器的主机名
		props.setProperty("mail.transport.protocol", "smtp");
		MailSSLSocketFactory msf;
		try {
			random = Utils.getVerification();
			msf = new MailSSLSocketFactory();
			msf.setTrustAllHosts(true);
			props.put("mail.smtp.ssl.enable", "true");
			props.put("mail.smtp.ssl.socketFactory", msf);
			Session session = Session.getInstance(props, new javax.mail.Authenticator(){
				protected PasswordAuthentication getPasswordAuthentication(){
					return new PasswordAuthentication("", "jdetyvlkkmnldjfg");   //用户名密码验证（取得的授权）
				}
			});
			MimeMessage message = new MimeMessage(session);//开启ssl加密（并不是所有的邮箱服务器都需要，但是qq邮箱服务器是必须的）
			message.setSubject("注册验证码");
			message.setText("这是来自于www.lichenes.cn的注册验证码："+random);
			message.setFrom("");
			Transport transport = session.getTransport();  //此类的功能是发送邮件 又会话获得实例
			transport.connect();
			transport.sendMessage(message, new Address[]{new InternetAddress(email)});
			transport.close();
			return random;
		} catch (GeneralSecurityException e) {
			e.printStackTrace();
		} catch (MessagingException e) {
			e.printStackTrace();
		}
		return random;
	}
}
