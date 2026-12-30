**Feedertech**

To run the application:
-------------------
 .Right click the project
 .Select Maven - > Update Project(Check Update Dependencies)
 .Select Run As -> Maven Build ... ->Enter tomcat7:run in goals to run the application in Tomcat
 .Access the deployed web application at: http://localhost:8080
 .You can change the port in pom.xml

Guide Lines
-----------
1.Commit code and resolve merge conflicts daily before leaving(If there is any error in your code please commit the code upto the part without error)
2.Daily morning take code update from cvs and resolve merge conflicts
3.Before commiting code to cvs please format the code(refer the pictures in this folder for javascript and html formatting - java code will be formatted automatically)
3.1.To format a sql query paste the query in sql developer and press ctrl + shift + f7 then choose java string litreal 2 in popup shown.It will provide formatted sql query.Paste in Query Util.
4.Do not write css and script inside jsp files
5.Do not paste js or any other files in random places( css files should be in css folder,js files hould be in js folder and create sub folders for your scripts and styles)
7.Class name should be in camel case with first letter in caps like (MyClassName) not like (myClsssname)
8.Js and jsp file names  should be in camel case with first letter in small like (vesselMaster) not like (vellselMaster or VesselMaster)
9.Use named param jdbc template
10.Do not add pages in pages folder
11.Use - symbol in state name instead of .symbol
12.Text field number should be right aligned
13.To debug in tomcat7:run
	 Go to Run -> Run Configuration -> Select The Run Configuration For tomcat7:run and choose JRE Tab enter following values
	-Dport=8080
	-Xnoagent -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=8000

	 Go to Debug -> Remote Java Application --> Attach port 8080

14. username E001 password feeder
15.If new files added in loginscripts,loginstyles,styles,scripts jsp files - please change wro.xml file when you are going to build a war
16.Modified native libs - smart table,angular validation
17.Validation rules and creating custom rules
https://github.com/ghiscoding/angular-validation/wiki/Regular-Expression-Pattern
https://github.com/ghiscoding/angular-validation/wiki/Regular-Expression-Pattern

Reference
---------
http://192.168.5.61/feedertech/
https://code.google.com/p/wro4j/wiki/Installation

17.Strictly Catch Data cess Exception and throw Custom Exception
git reset .classpath  .cvsignore .gitignore pom.xml .project webapp/WEB-INF/web.xml config/context.xml resources/spring/contextconfig.xml resources/spring/dbconfig.xml resources/spring/mongoconfig.xml

npm init
npm install grunt grunt-contrib-concat grunt-contrib-uglify grunt-concat-css grunt-contrib-cssmin --save-dev
grunt