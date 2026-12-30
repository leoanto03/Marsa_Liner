<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.equi-align {
	margin: 0 !important;
	line-height: 30px !important;
}

.textareath {
	resize: vertical;
	max-height: 124px;
}
.ngdialog.ngdialog-theme-default{
	padding-top: 80px;
}
.ngdialog.ngdialog-theme-default .ngdialog-close{
	right: 8px;
}
.toast-message{
margin-left: 9px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="OffHireForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel </label>
								<div class="col-md-3 inputGroupContainer">
									<selectivity list="vesselList" property="vesselCode"
										id="vessel_id"></selectivity>
								</div>
							</div>
							 <security:authorize access="hasRole('${form_code}_${upload}')">
							<div class="form-group">
								<label class="col-md-5 control-label"> Upload Month End
									Report </label>
								<div class="col-md-5">
									<div class="input-group">
										<div id="image-holder"></div>
										<input type="file" class="form-control" name="importReport"
											ng-model="importReport" id="importReport"
											onchange="angular.element(this).scope().uploadFile(this)"
											accept=".xls,.xlsx" /> <br>
									</div>

									<!-- <a id="fileExport" class="link"
										href="{{OffHireDate.uploadPhoto}}">
										<button class="col-md-4" ng-click="fileDownload()">Sample</button>
									</a> --> <br>

								</div>
							</div>
							<div class="row">
						<div class="col-md-12 text-center">
					
							<button class="btn btn-success"
								ng-click="importMonthEndReport(importReport);">
								<i class="fa fa-save"></i> Upload
							</button>
							<a ng-if="templateId == 'monthEndReportTemp1Id'" href="/assets/docs/Template-1.xlsx" class="btn btn-success">Download Sample Excel</a>
														<a ng-if="templateId == 'monthEndReportTemp2Id'" href="/assets/docs/Template-2.xlsx" class="btn btn-success">Download sample excel file</a>
							
														<a ng-if="templateId == 'monthEndReportTemp3Id'" href="/assets/docs/Template-3.xlsx" class="btn btn-success">Download sample excel file</a>
							
														<a ng-if="templateId == 'monthEndReportTemp4Id'" href="/assets/docs/Template-4.xlsx" class="btn btn-success">Download sample excel file</a>
							

	
						</div>
					</div></security:authorize>
						</fieldset>
					</div>
				</div>
				<br>
			</form>
			<br>
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection" >
	  <div class="panel-heading panel-heading-list  font-bold">
  
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>
<div class="panel-body float-left padding-0" style="overflow-x: auto;overflow-x: scroll;width: 100%;" >
  <div class="table-responsive ">
 <table class="table table-striped table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	     <tr>
	    	<th ></th>
	    	<th colspan="3" class="text-center" >Passage</th>
	     	<th colspan="3" class="text-center" >Manoevering</th>
	     	<th colspan="3" class="text-center"></th>
	     	  	<th colspan="4" class="text-center">LUCKOIL NAVIGO 6 SO</th>
	     	  	  	<th colspan="4" class="text-center">LUKOIL NAVIGO 70-MCL</th>
	     	  	  	  	<th colspan="4" class="text-center">NAVIGO TPEO 30/30</th>
	     	<th class="text-center"></th>
	     	<th></th>
	     </tr>
						<tr>
							<th class="">MONT	</th>
							<th class="">Hrs</th>
							<th class="" >Fuel</th>
							<th class="" >Rate</th>
							<th class="">Hrs</th>
							<th class="" >Fuel</th>
							<th class="">Rate</th>
							<th class="">Distance</th>
							<th class="">Speed</th>
							<th class="">Slip</th>
							<th class="" >USED</th>
							<th class="">RCVD</th>
							<th class="" >ROB</th>
							<th class="" >RATE</th>
							<th class="" >USED</th>
							<th class="" >RCVD</th>
							<th class="" >ROB</th>
							<th class="" >RATE</th>
							<th class="" >USED</th>
							<th class="" >RCVD</th>
							<th class="" >ROB</th>
							<th class="" >RATE</th>
							<th class="">A/E R.HRS</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="monthEndReport in displayedCollection">
							<td class=" ">{{monthEndReport.month}}</td>
							<td class=" ">{{monthEndReport.passageHrs | number:2}}</td>
							<td class=" " >{{monthEndReport.passageFuel | number:2}}</td>
							<td class=" ">{{monthEndReport.passageRate | number:2}}</td>
							<td class=" ">{{monthEndReport.manoeveringHrs | number:2}}</td>
							<td class=" ">{{monthEndReport.manoeveringFuel | number:2}}</td>
							<td class=" ">{{monthEndReport.manoeveringRate | number:2}}</td>
							<td class=" ">{{monthEndReport.distance}}</td>
							<td class=" ">{{monthEndReport.speed | number:2}}</td>
							<td class=" ">{{monthEndReport.slip | number:2}}</td>
							<td class=" ">{{monthEndReport.loLukoilNavigo6soUsed}}</td>
							<td class=" ">{{monthEndReport.loLukoilNavigo6soRcvd}}</td>
							<td class=" ">{{monthEndReport.loLukoilNavigo6soRob}}</td>
							<td class=" ">{{monthEndReport.loLukoilNavigo6soRate | number:2}}</td>
							<td class=" " >{{monthEndReport.loLukoilNavigo70MclUsed}}</td>
							<td class=" " >{{monthEndReport.loLukoilNavigo70MclRcvd}}</td>
							<td class=" " >{{monthEndReport.loLukoilNavigo70MclRob}}</td>
							<td class=" " >{{monthEndReport.loLukoilNavigo70MclRate | number:2}}</td>
							<td class=" " >{{monthEndReport.loNavigoTpeo3030Used}}</td>
							<td class=" " >{{monthEndReport.loNavigoTpeo3030Rcvd}}</td>
							<td class=" " >{{monthEndReport.loNavigoTpeo3030Rob}}</td>
							<td class=" " >{{monthEndReport.loNavigoTpeo3030Rate | number:2}}</td>
							<td class=" ">{{monthEndReport.aeRHours | number:2}}</td>
							<td class=" td-actions text-center">
								    <%--  <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
        						 	<span>
         								 <i class="fa fa-pencil	 text-success text" data-ng-click="editRow(monthEndReport.monthEndReportDtlId)"></i>
         							</span>
        				<%-- 		</security:authorize> --%>
   							     <security:authorize access="hasRole('${form_code}_${delete}')">
        						 	<span>
         								 <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(monthEndReport.monthEndReportDtlId,$index)"></i>
         							</span>
        						</security:authorize>
      						 </td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		</div>

	</div>
</div>
</div>
<script type="text/ng-template" id="monthEndReportErrSummary">
<div  class="toast-top-right" aria-live="polite" role="alert" >
		<div class="" style="margin: 0 auto; width: 100%" id="errId">
			<div  ng-bind-html="errHtml" style="overflow-y:scroll;max-height:500px;min-height:200px;padding-bottom:7px;"></div>
		</div>
	</div>
</script>