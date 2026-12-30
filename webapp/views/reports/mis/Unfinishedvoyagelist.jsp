<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	
	
	<link rel="stylesheet" data-ng-if="dashBoardBean.themesrc=='dark-unica'"
	href="css/dark-unica.css" type="text/css"></link>
<link rel="stylesheet"
	data-ng-if="dashBoardBean.themesrc=='sand-signika'"
	href="css/sand-signika.css" type="text/css"></link>
<link rel="stylesheet" data-ng-if="dashBoardBean.themesrc=='grid-light'"
	href="css/grid-light.css" type="text/css"></link>
	
	
	<style>
	
	

#container {
    height: 400px;
    
}
 .highcharts-figure, .highcharts-data-table table {
    min-width: 510px; 
    max-width: 1250px;
    margin: 1em auto;
}

.highcharts-data-table table {
    font-family: Verdana, sans-serif;
    border-collapse: collapse;
    border: 1px solid #EBEBEB;
    margin: 10px auto;
    text-align: center;
    width: 100%;
    max-width: 500px;
}
.highcharts-data-table caption {
    padding: 1em 0;
    font-size: 1.2em;
    color: #555;
}
.highcharts-data-table th {
	font-weight: 600;
    padding: 0.5em;
}
.highcharts-data-table td, .highcharts-data-table th, .highcharts-data-table caption {
    padding: 0.5em;
}
.highcharts-data-table thead tr, .highcharts-data-table tr:nth-child(even) {
    background: #f8f8f8;
}
.highcharts-data-table tr:hover {
    background: #f1f7ff;
}

 #grid{
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 50px;
  background-color: white;  
  padding:30px; 	
  width:100%; 
}  

#bold{
	  font-weight: bold;
	  padding:5px;
	  border:none;
	  border-collapse: none;	
}    

#bold1{
	 font-size:13px;
	/*  word-spacing: 10px; */
} 
#bold2{
	font-weight: normal;
}

 .ship{
	  display: block;
	  margin-left: 115px;
	  margin-right: 40px;
	  margin-top:78px;
 }     
 

#grid1{
	  border: 1px solid black;
	  border-collapse: collapse;
	  margin-top: 10px;
	  margin-right: 50%;
	  margin-left: 10%;
	  background-color: white; 
	  height:150px;
	  width:150px;
	  table-layout: auto;
 } 
  
#border{
	  border: 1px solid black;
	  border-collapse: collapse;
	  text-align:right;
}
 
#border2{
	  white-space:nowrap;
	  border: 1px solid black;
	  border-collapse: collapse;
}  

 #border3{
	  border: 1px solid black;
	  border-collapse: collapse;
}

#head{
	  background-color:#b9bfc6;
	  border: 1px solid black;
	  border-collapse: collapse;
}

/* button{
	 margin-right: 50%;
	 margin-left: 110%;
} */
#back{
    margin-left: 91%;
}
#Back1{
	 margin-left: 127%;
}
#Back2{
	 margin-left:642px;
}
#Back3{
	 margin-left:642px;
}
#Back4{
	 margin-left: 625px;
}
#Back5{
	 margin-left:565px;
}
#Back6{
	 margin-left:591px;
}
#Back7{
	 margin-left:603px;
}
#lable{
	 font-weight: bold;
	 font-size: 25px;
	 margin-left: 62px;
	 color:white;
	 background-color:black;
	 margin-bottom:-6px;
}
#lable1{
	 font-weight: bold;
	 font-size: 25px;
	 margin-left:46px;
	 color:white;
	 background-color:black;
	 margin-bottom:-6px;
}

#search{
	margin-left:26px;
}

 
#screen{
 	 min-height: 100%; 
 	 height: 100%;
 	 max-width:100%;
 	  
}
 #total{
	  border: 1px solid black;
	  border-collapse: collapse;  
	  text-align:right;
	  font-weight: bold;
}
tr:last-child { 
 background: #99ccff ; color: black; font-weight: bold; 
 }
#none{
	 background: white ;
}
 
/* Extra large devices (large laptops and desktops, 1200px and up) */
@media only screen and (min-width: 1200px) {
  #grid {border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 22px;
  background-color: white;  
  padding:30px; 	
  width:106%;
  background: white;}
}
@media only screen and (min-width: 1300px) {
  #grid {border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 44px;
  background-color: white;  
  padding:30px; 	
  width:100%;}
  #filterinput{
  	margin-left: 5px;
  }
      
  
}
@media only screen and (min-width: 1400px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 113px;
  background-color: white;  
  padding:30px; 	
  width:91%; 
  background: white;}
  
  #filterinput{
  	margin-left: 215px;
  }
}
@media only screen and (min-width: 1500px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 201px;
  background-color: white;  
  padding:30px; 	
  width:81%; 
  background: white;}
  
   #filterinput{
  	margin-left: 160px;
  }
}
@media only screen and (min-width: 1600px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 201px;
  background-color: white;  
  padding:30px; 	
  width:81%; 
  background: white;}
}
@media only screen and (min-width: 1700px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 280px;
  background-color: white;  
  padding:30px; 	
  width:70%; 
  background: white;}
  
   #filterinput{
  	margin-left: 238px;
  }
  
}
@media only screen and (min-width: 1850px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 360px;
  background-color: white;  
  padding:30px; 	
  width:67%; 
  background: white;}
}
@media only screen and (min-width: 1950px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 352px;
  background-color: white;  
  padding:30px; 	
  width:68%; 
  background: white;}
}
@media only screen and (min-width: 2000px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 453px;
  background-color: white;  
  padding:30px; 	
  width:57%; 
  background: white;}
 #filterinput{
  	margin-left: 410px;
  } 
}
@media only screen and (min-width: 2200px) {
  #grid { 
  border: 1px solid black;
  height: 250px;
  margin-top: 30px;
  margin-bottom: 90px;
  margin-right: 90px;
  margin-left: 626px;
  background-color: white;  
  padding:30px; 	
  width:51%; 
  background: white;}
}

 
 
 
</style>
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="storageInvoiceReportForm">
				<div class="row" style="padding-right: 51px";>
					<div class="col-sm-12 col-md-12 col-lg-12"
						>

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Closing Date <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<!-- <div class="input-group input-append date"
											> -->
										<!-- 	<input type="text" class="form-control " name="closeDate" ng-change="closedatechange(unfinised.closeDate)"
												id="closeDate" ng-model="unfinised.closeDate"  
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span> -->
											<ng-bs3-datepicker ng-model="unfinised.closeDate" ng-change="closedatechange(unfinised.closeDate)"
											 name="closeDate" id="closeDate" friendly-name="From Date"
											id="closeDate" name="closeDate" validation="required" />
										<!-- </div> -->
									</div>
								</div>


							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
							<div class="form-group">
      <label class="control-label col-md-5"> Month/Year
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
         <selectivity list="monthList"
										property="unfinised.month"
										ng-model="unfinised.month" ng-blur="monyerchange(unfinised.month)" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm"></selectivity>
			              </div>
         </div>
         
         
         <div class="form-group" ng-if="!revenueflag">
										<label class="control-label col-md-5 ">Rob revenue Freeze</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttll" ng-model="unfinised.revenueflag">
											<i></i>
										</div>
									</div>
									
										<div class="form-group" ng-if="unfinised.revenueflag && revenueflag">
										<label class="control-label col-md-5 ">Rob revenue Freeze</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttlt" ng-model="unfinised.revenueflag" disabled=true>
											<i></i>
										</div>
									</div>
									
									
						<div class="form-group" ng-if="!flag">
										<label class="control-label col-md-5 ">Rob cost Freeze</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="unfinised.flag">
											<i></i>
										</div>
									</div>
									
										<div class="form-group" ng-if="unfinised.flag && flag">
										<label class="control-label col-md-5 ">Rob cost Freeze</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="unfinised.flag" disabled=true>
											<i></i>
										</div>
									</div>
									
									
								
							</fieldset>
						</div>
						
							<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
			<div class="form-group">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="companyList"
												ng-model="unfinised.company"
												property="unfinised.company" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="purchaseInvoiceForm"></selectivity>
										</div>
										</div>
										
											
						
								
							</fieldset>
						</div>
						
						
									
					<!-- 	<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
							
							<div class="form-group">
      <label class="control-label col-md-5"> Year
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
          <selectivity list="yearList"
										property="unfinised.year"
										ng-model="unfinised.year" id="year" name="year"
										validation="required" friendly-name="year"
										form-name="disbursementAccountForm"></selectivity>
			              </div>
         </div>
								
							</fieldset>
						</div> -->
					</div>
				</div>
				
				<div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
		<br>
      <span> &nbsp;&nbsp;&nbsp;*Selection by a company is applicable for viewing Rev/Cost Summary and posting JV.</b>.<b><br>
     </div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<button class="btn btn-success" ng-click="viewReport()">
		            	<i class="fa fa-search"></i>View Report
		           	</button>
		           		<button class="btn btn-success" ng-click="viewReportrevenuesummary()">
		            	<i class="fa fa-search"></i>View Revenue Summary
		           	</button>
		           	<button class="btn btn-success" ng-click="viewReportcostsummary()">
		            	<i class="fa fa-search"></i>View Cost Summary
		           	</button>
         <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagereport(unfinised)">
								<i class="fa fa-search"></i>Export Excel
							</button>
							</security:authorize>
						<%-- 	 <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagesummaryreport(unfinised)">
								<i class="fa fa-search"></i>Summary/Export Excel
							</button>
							</security:authorize> --%>
								 <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagesummaryreportrevenue(unfinised)">
								<i class="fa fa-search"></i>Summary/Export Excel Revenue
							</button>
							</security:authorize>
							 <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagesummaryreportcost(unfinised)">
								<i class="fa fa-search"></i>Summary/Export Excel Cost
							</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
							<a id="excelExportunfinised" style="display: none"
								ng-href={{unfinised.filePath}} download={{unfinised.fileName}}></a>
								<a id="excelExportunfinisedsummary" style="display: none"
								ng-href={{unfinised.filePath}} download={{unfinised.fileName}}></a>
								<a id="excelExportunfinisedsummaryrevenue" style="display: none"
								ng-href={{unfinised.filePath}} download={{unfinised.fileName}}></a>
<a id="excelExportunfinisedsummarycost" style="display: none"
								ng-href={{unfinised.filePath}} download={{unfinised.fileName}}></a>
							</button>
						</div>
					</div>
					
					
					
						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="opExpensesGridrevenue"></table>
									<div id="opExpensesPage"></div>
								</div>
							</div>
						</div>
				
					<div class="row" >
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="opExpensesGridcost"></table>
									<div id="opExpensesPage"></div>
								</div>
							</div>
						</div>
						
						<div class="col-md-12 " style="text-align:center" ng-if="rev && !cost">
						<button class="btn btn-success" ng-click="saverevenuesum()">
		            	<i class="fa fa-search"></i>Post JV
		           	</button>
		           	</div>
		           	
		           		<div class="col-md-12 " style="text-align:center" ng-if="!rev && cost">
						<button class="btn btn-success" ng-click="savecossum()">
		            	<i class="fa fa-search"></i>Post JV
		           	</button>
		           	</div>
					
					<br><br><br><br><br>
					
					
					
					<figure class="highcharts-figure">
		           	  <div class="row">
		           	  
		           	  <div class="col-md-6 col-lg-6" id="container1"  
				 style="min-width: 580px; height: 270px; max-width: 2800px; margin: 0 auto;  width:100% ;margin-left:-40px"></div>
				 
				 <div class="col-md-4 col-lg-4" id="containerTable"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				<!--  <button  id="Back1" ng-click="backToContainer($event)">Back</button> -->
				  <label id="lable1">CM RevenueBilled</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTable1" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="containerTable1"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">CM RevenueAccural</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTable2" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="containerTable2"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">DF CMRevenueBilled</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTable3" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="containerTable3"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">DF CMRevenueAccural</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTable4" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			 
				 
		           	 </div>
		           	 
		           	 
		          	  </figure>
		           	 
		           	  </div>
		           	 
		           	 
		           	 
		           	 
		           	 
		           	 
		           	 <br><br><br>
		           	 
		           	 
		           	 
		      
		           	 	<figure class="highcharts-figure">
		           	  <div class="row">
		           	
		           	<div class="col-md-6 col-lg-6" id="container2"  
				style="min-width: 580px; height: 270px; max-width: 2800px; margin: 0 auto;  width:100% ;margin-left:-40px"></div>
				 
				 <div class="col-md-4 col-lg-4" id="showContainerTablecost1"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 <button  id="Back1" ng-click="backToContainer($event)">Back</button>
				  <label id="lable1">CharterCost</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTablecostcharter" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="showContainerTablecost2"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">Bunker</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTablebunker" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="showContainerTablecost3"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">Insurence</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTableinsurance" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="showContainerTablecost4"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">PortCost</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTableport" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			 
			 <div class="col-md-4 col-lg-4" id="showContainerTablecost5"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">AgencyCost</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTableagency" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
			 
			  <div class="col-md-4 col-lg-4" id="showContainerTablecost6"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">ShareJV</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTablesharejv" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>     
			 
			 <div class="col-md-4 col-lg-4" id="showContainerTablecost7"  
				style="min-width: 480px; height: 270px; max-width: 800px; margin: 0 auto; margin-top: -5%; margin-bottom:20%; margin-left:-22px;display:none;">
				 
				  <label id="lable1">SlotCost</label>
				<table  class="border" id="grid1" >
					 
					  <tr>					  	 
					    <th id="" >    </th>
					    <th id="head" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="values in costPeriod">{{values}}</th> 
 					  </tr>
					  <tr id="border1" data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in showContainerTableslot" >
					    <td id="border3">{{CM}}</td>
					    <td id="border">{{item.mon1}}</td>
					    <td id="border">{{item.mon2}}</td>
					    <td id="border">{{item.mon3}}</td>
					    <td id="border">{{item.mon4}}</td>
					    <td id="border">{{item.mon5}}</td>
					    <td id="border">{{item.mon6}}</td>
					    <td id="border">{{item.mon7}}</td>
					    <td id="border">{{item.mon8}}</td>
					    <td id="border">{{item.mon9}}</td>
					    <td id="border">{{item.mon10}}</td>
					    <td id="border">{{item.mon11}}</td> 
					     <td id="border">{{item.mon12}}</td>
					    <td id="total">   </td>
					    </tr>
					 
					   
				 </table>
			 </div>      
		        </div>	  
		           	  
		        </figure>    	  
			 
				 
		           	
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
				
				
				
				
				      <div class="panel panel-default panel-default-list" ng-if="revandcost" st-table="displayedCollection" st-safe-src="searchList" >
  <%@include file="/views/layout/panel-headerrev.jsp"%>
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
                                            
         	                                 <th class="sorting width_12" st-sort="company">VOYAGE</th>
											<th class="sorting width_12" st-sort="pol">POL</th>
											<th class="sorting width_12" st-sort="pod">POD</th>
											<th class="sorting width_12" st-sort="sailingdate">SAILING DATE</th>
											<th class="sorting width_12" st-sort="revenuebilled">REVENUE BILLED</th>
											<th class="sorting width_12" st-sort="podarrivaldate">POD ARRIVAL DATE</th>
										  <th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="noofdays">No of Days during the month</th>
										  <th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="noofdays">No of Days during the year</th>
											<th class="sorting width_12" st-sort="totaldays">Total Days</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Revenue for the CM</th>
										  <th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Revenue for the CY</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Unbilled Revenue for the CM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Unbilled Revenue for the CY</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Revenue for the NM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Revenue for the NY</th>
										    <th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Unbilled Revenue for the NM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Unbilled Revenue for the NY</th>
											<th class="sorting width_12" st-sort="averagerate">Actual Completed date</th>
											
											
											
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objrev in displayedCollection">
                                            
											<td >{{objrev.voyage_id}}</td>
											<td >{{objrev.pol}}</td>
											<td >{{objrev.pod}}</td>
											<td >{{objrev.sailing_dt}}</td>
											<td >{{objrev.sumrev}}</td>
											<td >{{objrev.pod_eta}}</td>
											<td >{{objrev.cy_duration_in_days}}</td>
											<td >{{objrev.duration_in_days}}</td>
											<td >{{objrev.sumcyrev}}</td>
											<td >{{objrev.sumcyunbill}}</td>
											<td >{{objrev.sumnyrev}}</td>
											<td >{{objrev.nyunbill}}</td>
											<td >{{objrev.voyage_completion_dt}}</td>
											
											  
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div>

   <div class="panel panel-default panel-default-list" ng-if="revandcost" st-table="displayedCollection1" st-safe-src="costList">
  <%@include file="/views/layout/panel-headercost.jsp"%>
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
                                            
         	                                 <th class="sorting width_18" st-sort="company">VOYAGE</th>
											<th class="sorting width_10" st-sort="pol">POL</th>
											<th class="sorting width_10" st-sort="pod">POD</th>
											<th class="sorting width_20" st-sort="loadings laden">POL ARRIVAL DATE</th>
											<th class="sorting width_20" st-sort="loading mty">POD ARRIVAL DATE</th>
											<th class="sorting width_8" st-sort="loading mty">Transit Days+ Port stay</th>
											<th class="sorting width_8" ng-if="unfinised.month=='1'" st-sort="loadings teus">Days during the FM</th>
											<th class="sorting width_8" ng-if="unfinised.month=='2'" st-sort="loadings teus">Days during the FY</th>
											<th class="sorting width_8" st-sort="rate">ROB @ POL</th>
											<th class="sorting width_8" st-sort="averagerate">ROB @ POD</th>
											<th class="sorting width_12" st-sort="averagerate">FOIL CONS</th>
											<th class="sorting width_12" st-sort="averagerate">perday consumption</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">BUNKER CM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">BUNKER CY</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">BUNKER NM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">BUNKER NY</th>
										   <th class="sorting width_10" st-sort="averagerate">PORT COST @ POL</th>
										  <th class="sorting width_10" st-sort="averagerate">AGF COST @ POL</th>
										<th class="sorting width_8" st-sort="averagerate">OTHER COST @POL</th>
										 <th class="sorting width_8" st-sort="averagerate">INSURANCE</th>
											<th class="sorting width_12" st-sort="averagerate">CHIRE</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">TOTAL COST CM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">TOTAL COST CY</th>
										    <th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">TOTAL COST NM</th>
							                <th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">TOTAL COST NY</th>
											
											
											
											
											
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objcost in displayedCollection1">
                                            
											<td >{{objcost.voyage_id}}</td>
											<td >{{objcost.pol}}</td>
											<td >{{objcost.pod}}</td>
											<td >{{objcost.pol_arrival_dt}}</td>
											<td >{{objcost.pod_arrival_dt}}</td>
											<td >{{objcost.transit_and_port_stay}}</td>
											<td >{{objcost.duration_ny}}</td>
											<td >{{objcost.pol_rob}}</td>
											<td >{{objcost.pod_rob}}</td>
											<td >{{objcost.foil_consumption}}</td>
											<td >{{objcost.perday_consumption}}</td>
											<td >{{objcost.bunker_cy}}</td>
											<td >{{objcost.bunker_ny}}</td>
											<td >{{objcost.port_cost}}</td>
											<td >{{objcost.agency_cost}}</td>
											<td >{{objcost.other_cost}}</td>
											<td >{{objcost.insurance_cost}}</td>
											<td >{{objcost.charter_cost}}</td>
											<td >{{objcost.total_cost_cy}}</td>
											<td >{{objcost.total_cost_ny}}</td>
											
											
											
											  
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div>

			</form>
		</div>
		
	</div>
</div>


