<style>
.brk {
	width: 120px;
	display: block;
	word-break: break-all;
}

.active {
	color: green !important;
}

.inactive {
	color: red !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.voyage">Voyage</a></li>
				<li><a x-ui-sref="app.operations.voyage.reStowCostbudgetapprove">Re-Stow Cost Budget Approve Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<div class="form-horizontal" name="OffHireForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="reStowCostbudgetApprove_scr.vesselCode"
										id="vessel_code" ng-model="reStowCostbudgetApprove_scr.vesselCode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="reStowCostbudgetApprove_scr.voyageCode"
										id="voyage_code" ng-model="reStowCostbudgetApprove_scr.voyageCode"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="from_date" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">	
										<ng-bs3-datepicker data-ng-model="reStowCostbudgetApprove_scr.fromDate"
    date-format="DD/MM/YYYY" id="from_date" />
										
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<selectivity list="sectorList" property="reStowCostbudgetApprove_scr.sectorCode"
										id="sector_code" ng-model="reStowCostbudgetApprove_scr.sectorCode"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="to_date" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="reStowCostbudgetApprove_scr.toDate"
    date-format="DD/MM/YYYY" id="to_date" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
							<label class="col-md-4 control-label">Port</label>
							<div class="col-md-6">
								<!-- <selectivity list="portList" property="searchObj.port" id="port" name="port" data-ng-model="searchObj.port"></selectivity> -->
								<select ng-model="reStowCostbudgetApprove_scr.portCode"
									multiple="multiple" id="portListDropdown" name="portList"
									ng-options="option.id as option.text for option in portList">
								</select>
							</div>
						</div>
						</fieldset>
					</div>
				</div>
				
				<div align="center">
					<div class="row panel-body">
						<div class="col-md-12 ">
							<!-- <button class="btn btn-primary" type="button" data-ng-click="export();">
								<i class="fa fa-files-o"></i> Export
							</button> -->
							<security:authorize access="hasRole('${form_code}_${approve}')">
								<button type="button" class="btn btn-success btn-m"
									ng-disabled="reStowCostbudgetApprove.isCheckOpt"
									ng-click="export(reStowCostbudgetApprove_scr)"
									style="background-color: #00cdc9; border-color: #00cdc9;">
									<i class="fa fa fa-file-excel-o zoom"></i> Export Excel
								</button>
							</security:authorize>
							<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<a id="tbReStowCostbudgetApproveExcelExport"
								style="display: none" href={{reStowCostbudgetApprove.filePath}}
								download={{reStowCostbudgetApprove.fileName}}></a>
							
							<security:authorize access="hasRole('${form_code}_${unlock}')">
							<button class="btn btn-success" ng-click="openReStowCostSt()">
										<i class="fa fa-line-chart"></i> Re-Stow Cost Statistics
							</button>
							</security:authorize>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list  font-bold">
			<%@include file="/views/layout/panel-header.jsp"%>
		</div>
		
		
		<!-- Header -->
		
		<!-- <div class="panel panel-default">
			<div class="panel-body form-horizontal">
				<div class="row book-widget-row">
					<div class="col-md-4">
						
					</div>

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Port</label>
							<div class="col-md-6">
								<selectivity list="portList" property="searchObj.port" id="port" name="port" data-ng-model="searchObj.port"></selectivity>
								<select ng-model="reStowCostbudgetApprove.portCode"
									multiple="multiple" id="portListDropdown" name="portList"
									ng-options="option.id as option.text for option in portList">
								</select>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						
					</div>

				</div>
			</div>
		</div> -->
		
		<!-- End of Header-->
		
		<div class="panel-body float-left padding-0">
			<br> <span style="color: red;"> &nbsp;&nbsp;&nbsp; => <b>GREEN</b> - HOD
				Is Approved, <b>RED</b> - HOD Is Rejected, <b>BLACK</b> -
				Not yet Approved / Rejected
			</span><br><br>
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- <th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th> -->
							<th class="sorting width_8" st-sort="reStrowCost">Re-StrowCost No</th>
							<th class="sorting width_8" st-sort="vesselCode">Vessel</th>
							<th class="sorting width_8" st-sort="voyageCode">Voyage</th>
							<th class="sorting width_8" st-sort="portCode">Port Code</th>
							<th class="sorting width_8" st-sort="expenseCode">Expense
								Type</th>
							<th class="sorting width_10" st-sort="bcAmount">Expense
								Amount </th>
							<th class="sorting width_10" st-sort="sailingDate">Sailing Date</th>
							<th class="sorting width_10" st-sort="lastStatus">Last Status</th>
							<th class="sorting width_10" st-sort="lastUpdatedDate">Last Status Updated Time</th>
							<!-- <th class="sorting width_8" st-sort="firstLevelStatus">First
								Level Status</th>
							<th class="sorting width_10" st-sort="firstLevelApprover">First
								Level Approver / Rejector</th>
							<th class="sorting width_8" st-sort="secondLevelStatus">Second
								Level Status</th>
							<th class="sorting width_10" st-sort="secondLevelApprover">Second
								Level Approver / Rejector</th> -->
							<th class="sorting  width_15" st-sort="fileList">Attachments</th>
							<th class="sorting width_5" st-sort="action">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">

						<!-- 	<td class=""
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected'"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="post[]"> <i></i>
							</label></td> -->
							<!-- <td class=""
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="post[]"> <i></i>
							</label></td> -->
						<!-- 	<td class=""
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="post[]"> <i></i>
							</label></td> -->

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'"><a
								ng-click="view(objTranslationItem.reStowCostNo)"> <span
									tooltip="{{objTranslationItem.reStowCostNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.reStowCostNo}}</span>
							</a></td>
							 <td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'"><a
								ng-click="view(objTranslationItem.reStowCostNo)"> <span
									tooltip="{{objTranslationItem.reStowCostNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.reStowCostNo}}</span>
							</a></td> 
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected'"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'"><a
								ng-click="view(objTranslationItem.reStowCostNo)"> <span
									tooltip="{{objTranslationItem.reStowCostNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.reStowCostNo}}</span>
							</a></td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.vesselCode}}</td>
							 <td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.vesselCode}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.vesselCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.voyageCode}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.voyageCode}}</td> 
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.voyageCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.portCode}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.portCode}}</td> 
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.portCode}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.expenseCode}} - {{objTranslationItem.chargeType}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.expenseCode}} - {{objTranslationItem.chargeType}}</td> 
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.expenseCode}} - {{objTranslationItem.chargeType}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.bcAmount | number:3}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.bcAmount | number:3}}</td> 
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.bcAmount | number:3}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.sailingDate}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.sailingDate}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.sailingDate}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.lastStatus}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.lastStatus}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.lastStatus}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">{{objTranslationItem.lastUpdatedDate}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">{{objTranslationItem.lastUpdatedDate}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">{{objTranslationItem.lastUpdatedDate}}</td>

							<!-- <td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.firstLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.firstLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.firstLevelStatus}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.firstLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.firstLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.firstLevelApprover}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.secondLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.secondLevelStatus}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.secondLevelStatus}}</td>

							<td class="text-left"
								data-ng-if="objTranslationItem.secondLevelStatus!='Approved' && objTranslationItem.secondLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Rejected'">{{objTranslationItem.secondLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{active:objTranslationItem.secondLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.secondLevelStatus=='Approved'">{{objTranslationItem.secondLevelApprover}}</td>
							<td class="text-left"
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected' || objTranslationItem.secondLevelStatus=='Rejected'">{{objTranslationItem.secondLevelApprover}}</td> -->

							<td
								data-ng-if="objTranslationItem.firstLevelStatus!='Rejected' && objTranslationItem.firstLevelStatus!='Approved'">
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="rstcApprovePath/{{objTranslationItem.reStowCostNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="rstcApprovePath/{{objTranslationItem.reStowCostNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: black">{{filelist.filename}}</a>
								</div>
							</td>
							<td
								data-ng-class="{active:objTranslationItem.firstLevelStatus=='Approved'}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Approved'">
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="rstcApprovePath/{{objTranslationItem.reStowCostNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="rstcApprovePath/{{objTranslationItem.reStowCostNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
								</div>
							</td>
							<td
								data-ng-class="{inactive:(objTranslationItem.firstLevelStatus=='Rejected')}"
								data-ng-if="objTranslationItem.firstLevelStatus=='Rejected'">
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="rstcApprovePath/{{objTranslationItem.reStowCostNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="rstcApprovePath/{{objTranslationItem.reStowCostNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: red">{{filelist.filename}}</a>
								</div>
							</td>

							<td style="text-align: center;"><security:authorize
									access="hasRole('${form_code}_${approve}')">
									<span
										ng-if="objTranslationItem.firstLevelStatus=='Not Approved' && objTranslationItem.firstLevelRejectStatus!='Rejected'">
										<i class="fa fa-check text-info-dker text padding-left-10"
										id="approvebutton"
										ng-click="confirmFirstLevel(objTranslationItem)"
										tooltip="Approve"></i>
									</span>
								</security:authorize> 
								<%-- <security:authorize access="hasRole('${form_code}_${export}')">
									<span
										ng-if="objTranslationItem.firstLevelStatus=='Approved' && objTranslationItem.secondLevelStatus=='Not Approved' && objTranslationItem.firstLevelRejectStatus!='Rejected' && objTranslationItem.secondLevelRejectStatus!='Rejected'">
										<i class="fa fa-check text-info-dker text padding-left-10"
										id="approvebutton"
										ng-click="confirmSecondLevel(objTranslationItem)"
										tooltip="Approve"></i>
									</span>
								</security:authorize>  --%>
								
								<security:authorize access="hasRole('${form_code}_${delete}')">
									<!-- <span
										ng-if="objTranslationItem.delete == true && objTranslationItem.firstLevelStatus=='Not Approved' && objTranslationItem.firstLevelRejectStatus!='Rejected' && objTranslationItem.secondLevelStatus=='Not Approved' && objTranslationItem.secondLevelRejectStatus!='Rejected'">
										<i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.miscNo,$index)"></i>
									</span> -->
								</security:authorize> 
								
								<security:authorize
									access="hasRole('${form_code}_${approve}')"><span> <i class="fa fa-info-circle text-primary"
									style="cursor: pointer; color: red" id="infoButton"
									ng-click="infoDetails(objTranslationItem)"
									data-toggle="tooltip" data-original-title="Info" tooltip></i>
							</span></security:authorize></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<script type="text/ng-template" id="allocatedInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" > Details Info </legend>
</tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Vessel Code</td>
		<td align="center">{{charges.vesselCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Voyage Code</td>
		<td align="center">{{charges.voyageCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">portCode</td>
		<td align="center">{{charges.portCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Expense Code</td>
		<td align="center">{{charges.expenseCode}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">BC Amount</td>
		<td align="center">{{charges.bcAmount | number:3}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Created By </td>
		<td align="center">{{charges.createdBy}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Created Date </td>
		<td align="center">{{charges.createdDate}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">HOD Status</td>
		<td align="center">{{charges.firstLevelStatus}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">HOD Approver / Rejector </td>
		<td align="center">{{charges.firstLevelApprover}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">HOD Approved / Rejected Date </td>
		<td align="center">{{charges.firstLevelDate}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">HOD Approved / Rejected Remarks </td>
		<td align="center">{{charges.firstLevelReview}}</td>
       </tr>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in infoList">
        <td align="center">Sailing Date </td>
		<td align="center">{{charges.sailingDate}}</td>
       </tr>
</tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>