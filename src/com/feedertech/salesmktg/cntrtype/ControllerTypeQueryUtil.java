package com.feedertech.salesmktg.cntrtype;

public class ControllerTypeQueryUtil {

	public final static String GETCONTAINERREQUEST =

	"Select CONTAINER_TYPE_ID,CONTAINER_TYPE,GROUP_ID,DESCRIPTION " + "from CONTAINER_TYPE";

	public final static String INSERTCONTAINERTYPE =

	"insert into CONTAINER_TYPE" + "(CONTAINER_TYPE_ID,CONTAINER_TYPE,GROUP_ID,DESCRIPTION)" + "values" + "(?,?,?,?)";

	public final static String UPDATECONTAINERTYPE =

	"Update CONTAINER_TYPE set CONTAINER_TYPE =? ,GROUP_ID=?,DESCRIPTION=? where  CONTAINER_TYPE_ID = ?";

	public static String DELETECONTAINERTYP = " delete from CONTAINER_TYPE where CONTAINER_TYPE_ID = ? ";

	public static String SELECTCONTAINERTYP = "Select count(CONTAINER_TYPE_ID) from CONTAINER_TYPE where CONTAINER_TYPE =? and CONTAINER_TYPE_ID!= ? ";

	public static String SELECTCONTAINERTYP1 = " Select CONTAINER_TYPE_ID,CONTAINER_TYPE,GROUP_ID,DESCRIPTION from CONTAINER_TYPE where CONTAINER_TYPE_ID =?";
	public static String audit = " Select CONTAINER_TYPE_ID,CONTAINER_TYPE,GROUP_ID,DESCRIPTION from CONTAINER_TYPE where CONTAINER_TYPE_ID =?";
	public static String getId = "select max(CONTAINER_TYPE_ID)+1 from CONTAINER_TYPE";

}
