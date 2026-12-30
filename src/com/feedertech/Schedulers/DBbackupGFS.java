package com.feedertech.Schedulers;

import java.io.File;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

@Component("DBbackupGFS")
public class DBbackupGFS extends MailUtility {


	public static void runScheduleJob() throws Exception {

		try {

			File folder = new File("/MARSA1/Dump/"); // /home/iwsfeedertech/Dump
			File[] listOfFiles = folder.listFiles();

			DateFormat dtf = new SimpleDateFormat("yyyyMMdd");
			Date now = new Date();
			String date = dtf.format(now);
			
			DateFormat HHf = new SimpleDateFormat("HH");
			Date now1 = new Date();
			String HH = HHf.format(now1);
			
			String ip;
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

			InetAddress addr;
			addr = InetAddress.getLocalHost();
			String systemName = addr.getHostName();
			
			DateFormat df = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
			Date dateobj = new Date();
			System.out.println(df.format(dateobj));
			String current = df.format(dateobj);
			

			Email email = new Email();
			StringBuffer st = new StringBuffer();
			int count = 0;
			boolean secondTime = false;
			boolean night = false;

			for (int i = 0; i < listOfFiles.length; i++) {
				if (listOfFiles[i].isFile()) {

					
					if (HH.equals("08")) {

						if (listOfFiles[i].getName().contains("gfsdb_" + date + "06")) {

							Path p = Paths.get(listOfFiles[i].getAbsolutePath());

							BasicFileAttributes view = Files.getFileAttributeView(p, BasicFileAttributeView.class).readAttributes();

							System.out.println("File " + listOfFiles[i].getName());
							System.out.println("size " + listOfFiles[i].length());

							Date d = new Date(view.lastAccessTime().toMillis());
							SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
							String formattedDate = formatter.format(d);
							System.out.println("created on " + formattedDate);


							st.append("<html><body>");

							st.append("<p>Dear All,<br><br>This is to notify the Database backup details.</p>"
									+ "<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
									+ "<TR style='background-color: #040447;color: white;'>"
									+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>FILE NAME</b></font></TD>"
									+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>SIZE (bytes)</b></font></TD>"
									+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>CREATED ON</b></font></TD>"
									+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>FILE PATH</b></font></TD>"
									+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>SYSTEM NAME</b></font></TD>"
									+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>IP ADDRESS</b></font></TD>" + "</TR>");
							st.append("<TR><TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + listOfFiles[i].getName()
									+ "</font></TD> " + "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + listOfFiles[i].length()
									+ "</font></TD> " + "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + formattedDate
									+ "</font></TD> " + "<TD align='center'  width='20%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + p + "</font></TD> "
									+ "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + systemName + "</font></TD> "
									+ "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + ip + "</font></TD> "
									+ "</TR></table><br><br><p>Regards,<br>IT Support.</p></body></html>");

							count++;

						}

					} else if (HH.equals("23")) {
						night = true;
						int avail = 0;
						boolean check = false;
						if (secondTime == false) {

							for (int j = 0; j < listOfFiles.length; j++) {
								secondTime = true;

								if (listOfFiles[j].getName().contains("gfsdb_" + date)) {
									check = true;
									
									Path p = Paths.get(listOfFiles[j].getAbsolutePath());

									BasicFileAttributes view = Files.getFileAttributeView(p, BasicFileAttributeView.class).readAttributes();

									System.out.println("File " + listOfFiles[j].getName());
									System.out.println("size " + listOfFiles[j].length());

									Date d = new Date(view.lastAccessTime().toMillis());
									SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
									String formattedDate = formatter.format(d);
									System.out.println("created on " + formattedDate);

									
									if (avail == 0) {
										st.append("<html><body>");

										st.append("<p>Dear All,<br><br>This is to notify the Database backup details.</p>"
												+ "<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
												+ "<TR style='background-color: #040447;color: white;'>"
												+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>FILE NAME</b></font></TD>"
												+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>SIZE (bytes)</b></font></TD>"
												+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>CREATED ON</b></font></TD>"
												+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>FILE PATH</b></font></TD>"
												+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>SYSTEM NAME</b></font></TD>"
												+ "<TD align='center' width='5%' height='35' ><FONT face=Verdana size=2 style='color: white;'><b>IP ADDRESS</b></font></TD>"
												+ "</TR>");
										avail++;
									}

									st.append("<TR><TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + listOfFiles[j].getName()
											+ "</font></TD> " + "<TD align='center'  width='10%' height='22'> <FONT  face=Verdana size=2 style='color: black;'>"
											+ listOfFiles[j].length() + "</font></TD> "
											+ "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + formattedDate + "</font></TD> "
											+ "<TD align='center'  width='20%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + p + "</font></TD> "
											+ "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + systemName + "</font></TD> "
											+ "<TD align='center'  width='10%' height='35'> <FONT  face=Verdana size=2 style='color: black;'>" + ip + "</font></TD> " + "</TR>");
								}

							}
							if (check == true) {
								st.append("</table><br><br><p>Regards,<br>IT Support.</p></body></html>");

								count++;

							}

						}

					}

				}

			}

			if (count > 0) {

				String from = "support@paragondynamics.in";
				if(night){
					String[] to = { "sgopes@gmail.com","support@paragondynamics.in" };
					email.setToEmailAddress(to);
				}else {
					String[] to = { "support@paragondynamics.in" };
					email.setToEmailAddress(to);
				}
				email.setFromEmailAddress(from);
				email.setSubject("Back - Up Details Notification - DB -"+ systemName + " - "+ current);
				email.setBodyHtml(st.toString());

				sendMail(email, "");

			} else {

				st.append("<html><body>");

				st.append("<p>Dear All,<br><br>This is to notify the Database backup details.<br>Database Backup Failed to Generate.</p></body></html>");
				st.append("<br><p>Regards,<br>IT Support.</p></body></html>");
				
				String from = "billingsupport@iwsline.com";
				
				if(night){
					String[] to = { "sgopes@gmail.com","support@paragondynamics.in" };
					email.setToEmailAddress(to);
				}else {
					String[] to = { "support@paragondynamics.in" };
					email.setToEmailAddress(to);
				}
				
				email.setFromEmailAddress(from);
				email.setSubject("Back - Up Details Notification - DB -"+ systemName + " - "+ current);
				email.setBodyHtml(st.toString());

				sendMail(email, "");

			}


		} catch (Exception e) {
			e.printStackTrace();
		}

	}



}
