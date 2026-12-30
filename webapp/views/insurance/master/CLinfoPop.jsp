<!-- <style> 
/* .ngdialog.ngdialog-theme-plain .ngdialog-content { */
/* 	max-width: 100%; */
/* 	width: 950px; */
/* 	position: center; */
/* 	top: 10%; */
/* 	left: 0px; */
/* 	margin-top: -50px; */
/* } */
  </style> -->
<style>
.ngdialog-content {
	width: 90% !important
}
</style>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!-- #MAIN CONTENT -->
<div class="modal-header">Info</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer"
					style="border: 0px solid Red">
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- 								<th class="width_20 text-center" rowspan="2">Insurance type ID</th> -->
							<th class="width_20 text-center" rowspan="2">Club</th>
							<th class="width_20 text-center" rowspan="2">Vessel Name</th>
							<th class="width_20 text-center" rowspan="2">GRT</th>
							<th class="width_10 text-center" rowspan="2">No of Days</th>
							<th class="width_10 text-center" rowspan="2">Value for FD&D</th>
							<th class="width_10 text-center" rowspan="2">Value for
								Bunker</th>
							<th class="width_10 text-center" rowspan="2">Rate for P&I</th>
							<th class="width_10 text-center" rowspan="2">Rate for
								DTH/H&M</th>
							<th class="width_10 text-center" rowspan="2">Rate for Bunker</th>
							<th class="width_10 text-center" rowspan="2">Premium for P&I</th>
							<th class="width_10 text-center" rowspan="2">Premium for
								DTH/H&M</th>
							<th class="width_10 text-center" rowspan="2">Premium for
								FD&D</th>
							<th class="width_10 text-center" rowspan="2">Premium for
								Bunker</th>
							<th class="width_10 text-center" rowspan="2">Sum</th>
							<th class="width_10 text-center" rowspan="2">Premium</th>
							<th class="width_40 text-center" colspan="4">Due Period</th>

						</tr>
						<tr>
							<th class="width_16 text-center">Quarter-1</th>
							<th class="width_16 text-center">Quarter-2</th>
							<th class="width_16 text-center">Quarter-3</th>
							<th class="width_16 text-center">Quarter-4</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<td class="text-center" data-ng-bind="objItem.clubCode">Club</td>
							<td class="" data-ng-bind="objItem.vesselName"></td>
							<td class="text-center" data-ng-bind="objItem.grt">GRT</td>
							<td class="" data-ng-bind="objItem.noOfDays"></td>
							<td class="text-center" data-ng-bind="objItem.valueFdnd">Value
								for FD&D</td>
							<td class="text-center" data-ng-bind="objItem.valueBunker">Value
								for Bunker</td>
							<td class="text-center" data-ng-bind="objItem.ratePni">Rate
								for P&I</td>
							<td class="text-center" data-ng-bind="objItem.rateDthhnm">Rate
								for DTH/H&M</td>
							<td class="text-center" data-ng-bind="objItem.rateBunker">Rate
								for Bunker</td>
							<td class="text-center" data-ng-bind="objItem.premiumPni">Premium
								for P&I</td>
							<td class="text-center" data-ng-bind="objItem.premiumDthhnm">Premium
								for DTH/H&M</td>
							<td class="text-center" data-ng-bind="objItem.premiumFdnd">Premium
								for FD&D</td>
							<td class="text-center" data-ng-bind="objItem.premiumBunker">Premium
								for Bunker</td>
							<td class="" data-ng-bind="objItem.sum"></td>
							<td class="text-right" data-ng-bind="objItem.totalPremium"></td>
							<td class="text-right" data-ng-bind="objItem.quarter1"></td>
							<td class="text-right" data-ng-bind="objItem.quarter2"></td>
							<td class="text-right" data-ng-bind="objItem.quarter3"></td>
							<td class="text-right" data-ng-bind="objItem.quarter4"></td>
						</tr>
					</tbody>
				</table>
			</div>

			<div style="width: 100%; margin-left: 5%; margin-top: 3%">
				<div style="width: 90%" align="center">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Vessel Name</th>
								<th class="width_10 text-center">Date</th>
								<th class="width_5 text-center">Type</th>
								<th class="width_3 text-center">Instalment</th>
								<th class="width_9 text-center">Invoice No</th>
								<th class="width_9 text-center">Amount</th>
								<!-- 								<th class="text-center width_8">Remarks</th> -->
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.vesselName}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.quarter}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.instalment}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.amount}}</td>
								<!-- 								<td bgcolor="#90ee90" class="">{{tmpAppr.remarks}}</td> -->
							</tr>
						</tbody>
					</table>
				</div>
			</div>

			<!-- 			<div style="width: 100%; margin-left: 5%; margin-top: 3%"> -->
			<!-- 				<div style="width: 90%" align="center"> -->
			<!-- 					<table -->
			<!-- 						class="table table-striped b-t b-light table-hover dataTable no-footer" -->
			<!-- 						style="border: 0px solid Red"> -->
			<!-- 						<thead class="dataTables-Main-Head"> -->
			<!-- 							<tr> -->
			<!-- 								<th class="width_10 text-center">Vessel Name</th> -->
			<!-- 								<th class="width_10 text-center">Date</th> -->
			<!-- 								<th class="width_5 text-center">Type</th> -->
			<!-- 								<th class="width_3 text-center">Instalment</th> -->
			<!-- 								<th class="width_9 text-center">Invoice No</th> -->
			<!-- 								<th class="width_9 text-center">Amount</th> -->
			<!-- 								<th class="text-center width_8">Remarks</th> -->
			<!-- 							</tr> -->
			<!-- 						</thead> -->
			<!-- 						<tbody class="dataTables-Main-Body"> -->
			<!-- 							<tr ng-repeat="objItem in lohApprovedDetailList"> -->
			<!-- 								<td class="">{{objItem.vesselName}}</td> -->
			<!-- 								<td class="">{{objItem.lohDate}}</td> -->
			<!-- 								<td class="">{{objItem.quarter}}</td> -->
			<!-- 								<td class="">{{objItem.instalment}}</td> -->
			<!-- 								<td class="">{{objItem.invoiceNo}}</td> -->
			<!-- 								<td class="">{{objItem.amount}}</td> -->
			<!-- 								<td class="">{{objItem.remarks}}</td> -->
			<!-- 							</tr> -->
			<!-- 						</tbody> -->
			<!-- 					</table> -->
			<!-- 				</div> -->
			<!-- 			</div> -->


			<div style="width: 100%; margin-left: 5%; margin-top: 3%">
				<div style="width: 90%" align="center">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_9">Purchase Invoice No</th>
								<th class="width_10 text-center">Vessel Name</th>
								<th class="width_10 text-center">Date</th>
								<th class="width_5 text-center">Type</th>
								<th class="width_3 text-center">Instalment</th>
								<th class="width_9 text-center">Invoice No</th>
								<th class="width_9 text-center">Amount</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in approvedListVslList">
								<td bgcolor="#90ee90" class="width_9">{{objItem.purchaseInvNO}}</td>
								<td bgcolor="#90ee90" class="width_10">{{objItem.vesselName}}</td>
								<td bgcolor="#90ee90" class="width_10">{{objItem.lohDate}}</td>
								<td bgcolor="#90ee90" class="">{{objItem.quarter}}</td>
								<td bgcolor="#90ee90" class="">{{objItem.instalment}}</td>
								<td bgcolor="#90ee90" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#90ee90" class="">{{objItem.amount}}</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
	<div class="col-sm-12">
		<fieldset>
			<div class="form-group col-md-5 col-lg-3">
				<label class="col-md-5 control-label"> Total Premium </label> <label
					class="col-md-7 control-label text-left">{{displayedCollection[0].totalPremium}}</label>
			</div>
			<div class="form-group col-md-5 col-lg-3">
				<label class="col-md-5 control-label"> Pending Premium </label> <label
					class="col-md-7 control-label text-left">{{tmpAppr.toBePaid}}</label>
			</div>
			<div class="form-group col-md-5 col-lg-3">
				<label class="col-md-5 control-label"> Total Appr. Premium </label> <label
					class="col-md-7 control-label text-left">{{apprTotal}}</label>
			</div>
		</fieldset>
	</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" type="button" ng-click="cancelpop()">Cancel</button>
</div>