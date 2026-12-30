<style>
.table {
	width: 110%;
	max-width: 110%;
	margin-bottom: 20px;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 0px 0px !important;
	font-size: 14px;
	text-align: center;
}

.table>thead>tr>th {
	padding: 0px 12px 0px 12px;
	font-size: 15px;
}

.input-sm, .form-group-sm .form-control {
	height: 30px;
	padding: 0px 0px;
	font-size: 14px;
	line-height: 1.5;
	border-radius: 3px;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	 <div class="panel panel-default panel-default-list" ng-controller="chStmtTabCtrl" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<div class="table-responsive">
					<table class="table table-striped table-hover dataTable no-footer">
				  <!--     <thead class="dataTables-Main-Head">
				          <tr>
				          
			       	<th class="sorting width_5" st-sort="lcNo">Sl.No</th> 
					<th class="sorting width_8" st-sort="agent">CharterNo</th>
						<th class="sorting width_5" st-sort="agent">CharterNo</th>
							<th class="sorting width_5" st-sort="agent">CharterHire(FromDate)</th>
							<th class="sorting width_8" st-sort="port">CharterHire(ToDate)</th>
							<th class="sorting width_8" st-sort="fromDate">Charter Amount</th>
							<th class="sorting width_8" st-sort="toDate">Address-Communication</th>
							<th class="sorting width_8" st-sort="toDate">Entertainment</th>
							<th class="sorting width_8" st-sort="toDate">Communication</th>
									<th class="sorting width_8" st-sort="toDate">Lashing</th>
										<th class="sorting width_8" st-sort="toDate">Net Amount</th>
								
								<th class="sorting width_30" st-sort="port">Type</th>
							<th class="sorting width_10 text-center table-heading">Action</th>     </tr>
				      </thead> -->
				      <thead>
				<tr>
					<th rowspan="2"
						class="sorting width_4 padding-both-side-5 text-center" st-sort="srno">CH
						No</th>
					<th class="width_18 padding-both-side-5  text-center"
						colspan="2">Charter Period</th>
					<th class="sorting width_5 padding-both-side-5 text-center" st-sort="charter_Amount"
						rowspan="2">Amount</th>
					<th class="width_10 padding-both-side-5 text-center"
						colspan="6">Charter Expenses</th>
					<th class="width_5 padding-both-side-5 text-center"
						colspan="2">Owner Expenses</th>
			<!-- 		<th class="sorting width_20 padding-both-side-10 text-center"
						rowspan="4">Bunker</th> -->
					<th class="sorting width_5 padding-both-side-5 text-center"  st-sort="net_amount"
						rowspan="2">Net Amount</th>
					<th class="sorting width_5 padding-both-side-5 text-center"  st-sort="remitted_amount"
						rowspan="2">Remitted Amount</th>
					<th class="width_5 padding-both-side-5 text-center"
						rowspan="2">Remitted Date</th>
					<th class="width_1 padding-both-side-5 text-center"
						rowspan="2">Action</th>
				</tr>
				<tr>
					<th class="width_5">From</th>
					<th class="width_5">To</th>
					<th class="width_3">Comm<!-- unication --></th>
					<th class="width_3">Lash<!-- ing --></th>
				<!-- 	<th class="width_1">Victualing</th> -->
					<th class="width_3">E/V/R<!-- ment --></th>
					<th class="width_3">Comm/EVR<!-- ment --></th>
					<th class="width_3">Comm/EVR/Lash<!-- ment --></th>
					<!--<th class="width_1">FO Amt</th>
			<th class="width_1">GO Amt</th> -->
				<th class="width_3">Other</th> 
					<th class="width_3">Add Comm</th>
					<th class="width_3">Other</th> 
		<!-- 			<th class="width_1">Survey</th>
					<th class="width_1">Off hires/ Bunkers</th>
					<th class="width_1">Misc / Agency</th> -->
				</tr>
			</thead>
				     <tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection" >
	<!-- 	       	<td class="" data-toggle="tooltip" title="{{item.agent}}">{{item.slno}}</td>  -->
						<td class="sorting" data-toggle="tooltip" title="{{item.srno}}">{{item.srno}}</td>
					<!-- 		<td class="sorting" data-toggle="tooltip" title="{{item.srno}}">{{item.charterHireStmtCode}}</td> -->
						
							<!--     <td class="sorting" data-toggle="tooltip"
												title="{{item.surcharge}}">{{item.surcharge}}</td> -->
							<td class="" data-toggle="tooltip" title="{{item.charter_From_Period}}">{{item.charter_From_Period}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.charter_To_Period}}">{{item.charter_To_Period}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.charter_Amount}}">{{item.charter_Amount}}</td>
						
						<td class="sorting" data-toggle="tooltip" title="{{item.communicationS}}">{{item.communicationS}}</td>
						
							<td class="sorting" data-toggle="tooltip" title="{{item.lashingS}}">{{item.lashingS}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.entertainmentS}">{{item.entertainmentS}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.csComEvr}}">{{item.csComEvr}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.csComEvrLash}}">{{item.csComEvrLash}}</td>
								<td class="sorting" data-toggle="tooltip" title="{{item.other}}">{{item.other}}</td>
						<td class="sorting" data-toggle="tooltip" title="{{item.add_comm}}">{{item.add_comm}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.otherUsed}}">{{item.otherUsed}}</td>
								<td class="sorting" data-toggle="tooltip" title="{{item.net_amount}}">{{item.net_amount}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.net_amount}}">{{item.remitted_amount}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.net_amount}}">{{item.remitted_date}}</td>
							
							<!-- <td class="sorting" data-toggle="tooltip"
												title="{{item.port}}">{{item.type}}</td>
							<td class="sorting" data-toggle="tooltip"
												title="{{item.agent}}">{{item.agent}}</td> -->
									<td class="width_7 padding-both-side-2 inputGroupContainer">
						<span style="display: inline-block; margin: 2px;"> <i
							class="fa  fa-pencil text-success text input-sm"
								ng-if="item.approvedstatus=='Not Approved' "
							data-ng-click="editedRow(item)" title="Edit"
							ng-hide="(item.approvedstatus)=='Approved'"
							></i>
					</span><span style="display: inline-block; margin: 2px;"> <i
							class="fa  fa-save text-success text input-sm"
							data-ng-click="saveStmtRow(objCharterHire,trIndex)" title="save"
							ng-hide="(objCharterHire.charterHireStmtCode)!=''"></i>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="fa fa-download text-success text input-sm"
							ng-if="(item.charterHireCode)!=''"
							data-ng-click="exportData(item)" title="Download Stmt"></i>
							<a id="tbExcelExport" style="display: none"
							href={{CharterHire.filePath}} download={{CharterHire.fileName}}></a>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="glyphicon glyphicon-print"
							ng-if="(item.charterHireCode)!=''"
							data-ng-click="printData(item)" title="Print Stmt" style="cursor: pointer; color: gray;"></i>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="icon-envelope text-success input-sm"
							ng-if="(item.charterHireStmtCode)!=''"
							data-ng-click="sendMail(item)" title="Send Mail"></i>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="fa fa-check  input-sm  text-success"
							ng-if="item.approvedstatus=='Not Approved' "
							ng-click="approveStmt(item)" title="Approve"
						ng-hide="(item.approvedstatus)=='Approved'"	> </i>
					</span>
					<span style="display: inline-block; margin: 2px;"> <i
							class="fa fa-trash  input-sm  text-danger" 
							ng-if="item.approvedstatus=='Not Approved' "
							ng-click="deleteStmtRow(item,trIndex)" title="Delete"
							ng-hide="(item.approvedstatus)=='Approved'"> </i>
					</span>
					</td>
						</tr>
						
					</tbody>
					
				     </table>
				     
				  
				</div> <!-- /table-responsive -->
		<footer class="panel-footer">
			<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
		</footer>
     </div> 
    </div>  
    
      	<button ng-click="AddRow()" class="btn btn-primary" type="button">
			<i class="fa fa-plus"></i> Add Row
		</button>
   </div> 
   
   	<footer class="panel-footer panel-footer-list">
	
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12" id="draft">
					<button class="btn btn-danger"
						ng-click="redirectToState('app.operations.charterhirestatement.list')"
						type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
	</footer>
</div>