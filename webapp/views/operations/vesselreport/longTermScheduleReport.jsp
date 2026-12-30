<style>
.level_class2{
	background:#6ca5ee ;
	color: #fff;
	font-size:15px;
	font-weight:bold;
}
.level_class1,.level_class1:hover{
background: #e58b90 ;
	color: #fff;
	font-size:15px;
	font-weight:bold;	
}
.level_class3{
background: #79c07c ;
	color: #fff;
	font-size:15px;
}
.lts-scroll { overflow: auto; max-height: 70vh; margin-bottom: 15px; }
.lts-table { border-collapse: collapse; white-space: nowrap; font-size: 12px; }
.lts-table th, .lts-table td { border: 1px solid #cfd6dd; padding: 4px 8px; text-align: center; }
.lts-table th { background: #e8f3e8; }
.lts-table thead { position: sticky; top: 0; }
.lts-table .lts-w { background: #ffff00; }
.lts-table .lts-e { background: #0080ff; }
.lts-table .lts-next { color: #0000ff; }
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  				<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
  				
<form class="form-horizontal" name="finalloadingSummaryList" >
   
   
    <div class="row book-widget-row">
   <br/>
   
   <div class="col-sm-12 col-md-6 ol-lg-4">
   		<fieldset>
   		
   		<div class="form-group form-group-label-left">
        <label class="col-md-3 col-md-offset-1 control-label ">Service<span style="color: red;">*</span></label>
        <div class="col-md-7">
        <!-- <selectivity  list="sectorList" property="sector" name="sector"  id="sector" object="longTermScheduleReport.sector"> -->
        
         <select id="sector" multiple="multiple"  name="sector" ng-model="longTermScheduleReport.sector"
      ng-options="option.sectorName for option in sectorList" data-dropdownmultiselect>    
        <option data-ng-repeat="option in sectorList" value="{{getpolId(option)}}" data-ng-bind-template="{{option.sector}}"></option>
     </select>  
        </div>
       </div>
							<div class="form-group form-group-label-left">
								<label class="col-md-3 col-md-offset-1 control-label">Report<span style="color: red;">*</span></label>
								<div class="col-md-7" style="padding-top: 8px;">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class="radiobox style-0"
											ng-model="longTermScheduleReport.reportOption" value="V" name="reportOption"><i></i>Schedule (Vertical)
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class="radiobox style-0"
											ng-model="longTermScheduleReport.reportOption" value="H" checked="checked" name="reportOption"><i></i>Schedule (Horizontal)
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class="radiobox style-0"
											ng-model="longTermScheduleReport.reportOption" value="VP" name="reportOption"><i></i>Vessel Position
										</label>
									</div>
								</div>
							</div>
							<div class="form-group form-group-label-left" ng-show="longTermScheduleReport.reportOption != 'VP'">
								<label class="col-md-3 col-md-offset-1 control-label"> Report Type</label>
									<div class="col-md-7" style="padding-top: 8px;">
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng-model="longTermScheduleReport.reportType"
												value="Y" checked="checked" id="reportType" name="reportType"><i></i>Separate
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng-model="longTermScheduleReport.reportType" 
												 value="N" id="reportType" name="reportType"><i></i> Consolidated
											</label>
										</div>
									</div>
							</div>
	 </fieldset>
      </div>
   
  
   <div class="col-sm-12 col-md-6 ol-lg-4">
   <fieldset ng-show="longTermScheduleReport.reportOption != 'VP'">
   
																		

									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">From Date<span style="color: red;">*</span></label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="tb_fromDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="longTermScheduleReport.fromDate"
													name="fromDate" id="fromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>

									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-3 col-md-offset-1">To Date<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="longTermScheduleReport.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           							

                  							
       
       </fieldset>
    </div>      
  
   </div>		
						
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
           							<!-- <button class="btn btn-primary" ng-click="submit()">
            								<i class="fa fa-search"> View Report</i>
           							</button> -->
									<button class="btn btn-success" type="button"
										data-ng-click="viewReport()" ng-disabled="viewLoading">
										<span class="fa fa-search"> View Report</span>
									</button>
									<button class="btn btn-primary" type="button"
										data-ng-click="exportReport()">
										<span class="fa fa-file-excel-o"> Export Excel</span>
									</button>
									<button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" id="send_mail"  ng-click="sendMail();"  type="button">
										        <i class="fa fa-envelope"></i>
										        Publish & Send Mail
										      </button>
									<button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"> </i>Reset
						           </button>
         						 </div>
        						 </div>
       					</div>
   </form>

<div ng-if="viewLoading" class="text-center padding-bottom-10"><i class="fa fa-spinner fa-spin"></i> Loading report...</div>

<div ng-if="reportView" style="padding: 0 15px 15px;">
	<!-- Schedule (Vertical) -->
	<div ng-if="reportView.reportOption == 'V'" ng-repeat="table in reportView.data">
		<h4>{{table.title}}</h4>
		<div class="lts-scroll">
			<table class="lts-table">
				<thead>
					<tr><th ng-repeat="col in table.columns track by $index">{{col.service || ' '}}</th></tr>
					<tr><th ng-repeat="col in table.columns track by $index">{{col.label}}</th></tr>
					<tr><th ng-repeat="col in table.columns track by $index">{{col.service ? col.operator : 'Vessel Operator'}}</th></tr>
				</thead>
				<tbody>
					<tr ng-repeat="row in table.rows track by $index">
						<td ng-repeat="value in row track by $index" ng-class="legClass(value)">{{cellText(value)}}</td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>

	<!-- Schedule (Horizontal) -->
	<div ng-if="reportView.reportOption == 'H'" ng-repeat="group in reportView.data">
		<h4>{{group.title}}</h4>
		<div class="lts-scroll">
			<table class="lts-table" ng-repeat="voyage in group.voyages track by $index" style="margin-bottom: 12px;">
				<tr>
					<th>{{voyage.voyage}}</th>
					<th ng-repeat="call in voyage.calls track by $index" ng-class="legClass(call.legStatus)">{{cellText(call.port)}}</th>
				</tr>
				<tr><th>ETA</th><td ng-repeat="call in voyage.calls track by $index">{{call.eta || '-'}}</td></tr>
				<tr><th>ETB</th><td ng-repeat="call in voyage.calls track by $index">{{call.etb || '-'}}</td></tr>
				<tr><th>ETD</th><td ng-repeat="call in voyage.calls track by $index">{{call.etd || '-'}}</td></tr>
			</table>
		</div>
	</div>

	<!-- Vessel Position -->
	<div ng-if="reportView.reportOption == 'VP'" class="lts-scroll">
		<table class="lts-table">
			<thead>
				<tr>
					<th>Vessel / Voyage</th><th>PORT / ANCHORAGE</th><th colspan="2">SCHEDULE</th><th>Current Location</th>
					<th>Next Port</th><th colspan="2">SCHEDULE</th><th>Planned Activity</th>
				</tr>
			</thead>
			<tbody ng-repeat="v in reportView.data track by $index">
				<tr ng-repeat="line in v.lines track by $index">
					<td ng-if="$first" rowspan="4">{{v.vessel}}</td>
					<td ng-if="$first" rowspan="4">{{v.port}}</td>
					<td>{{line.label}}</td>
					<td>{{line.value}}</td>
					<td ng-if="$first" rowspan="4">{{v.location}}</td>
					<td ng-if="$first" rowspan="4"><b>{{v.nextPort}}</b></td>
					<td>{{line.nextLabel}}</td>
					<td>{{line.nextValue}}</td>
					<td ng-if="$first" rowspan="4">{{v.activity}}</td>
				</tr>
			</tbody>
		</table>
	</div>
</div>
 					
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>

<script type="text/ng-template" id="myModalContent">
<div class="modal-header mail-header h4">Send Mail To The Customer</div>
<div class="col-md-12 m-t-sm">
<div class="col-xs-8">
			<label class="col-md-5 control-label">Report</label>
			<div class="col-md-7 padding-bottom-10">
				<label class="control-label">{{mailReportName}}</label>
			</div>
			<label class="col-md-5 control-label">Service</label>
			<div class="col-md-7 padding-bottom-10">
				<label   class="control-label">{{mailRequest.sector}}</label>
			</div>
</div>

<div class="col-xs-4" ng-if="employeeList.length && employeeList[0].typeofMails == 'country'">
    <label class="col-md-5 control-label">Country</label>
    <div class="col-md-7 padding-bottom-10">
       <select class="form-control input-sm"
        ng-model="mailData.selectedCountry"
         ng-options="c.id as c.text for c in countryList">
    <option value="">Select Country</option>
</select>
    </div>
</div>
	</div>
<div class="panel panel-default panel-default-list"
     st-table="displayedCollection"
     st-safe-src="employeeList">

		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox"
                           ng-model="selectAll"
                           ng-change="toggleSelectAll(selectAll)"> <i></i>
							</label></th>
            				<th class="width_30 text-center">Email Id</th>
							<th class="width_30 text-center">Country</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
          <tr ng-repeat="objEmployeeList in filteredEmployees = (displayedCollection | filter:countryFilter) track by $index">
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]" ng-model="objEmployeeList.checked"  ng-change="onRowSelectionChange()" class="bulk-delete">
              <i></i>
             </label>
            </td>
            <td class="width_30 text-center">
            	<input type="text" ng-model="objEmployeeList.emailId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
 
            </td>

<td class="width_30 text-center">
    <span class="text-info font-bold">
        {{getCountryName(objEmployeeList.countryCode)}}
    </span>
</td>

           </tr>

<tr ng-if="filteredEmployees.length == 0">
    <td colspan="3" class="text-center text-danger">
        No Result Found
    </td>
</tr>
            </tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
<div class="modal-footer">
	<button class="btn btn-success m-t-sm" ng-click="mailConform()" ng-disabled="mailSending">OK</button>
	<button class="btn btn-danger m-t-sm" ng-click="closeThisDialog()">Cancel</button>
</div>
	</div>

 </script>