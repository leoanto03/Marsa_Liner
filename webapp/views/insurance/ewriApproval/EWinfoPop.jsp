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
					<thead>
									<tr role="row">
										<th rowspan=2 class="text-center">Period</th>
										<th rowspan=2 class="text-center">Vessel</th>
										<th rowspan=2 class="text-center">Value</th>
										<th rowspan=2 class="text-center">Increased Value</th>
										<!-- 										<th colspan=3 class="text-center">Rate</th> -->
										<th colspan=1 class="text-center">Premium</th>
										<!-- 										<th rowspan=2 class="text-center">0.5% Issuance Fee</th> -->
										<!-- 										<th rowspan=2 class="text-center">Total Premium (H&M + -->
										<!-- 											IV) + .5% Issuance Fee</th> -->
										<!-- 										<th colspan=3 class="text-center">Premium</th> -->
										<th rowspan=2 class="text-center">GRAND TOTAL</th>
										<!-- 										<th rowspan=2 class="text-center">Deductibles (CL 12)</th> -->
										<!-- 										<th rowspan=2 class="text-center">MDAD</th> -->
									</tr>

									<tr>
										<!-- 										<th class="text-center">Value</th> -->
										<!-- 										<th class="text-center">IV</th> -->
										<!-- 										<th class="text-center">W/Risk</th> -->
										<th class="text-center">Value</th>
										<!-- 										<th class="text-center">IV</th> -->
										<!-- 										<th class="text-center">War Risk</th> -->
										<!-- 										<th class="text-center">0.5% Issuance Fee</th> -->
										<!-- 										<th class="text-center">Total (War)</th> -->
									</tr>
								</thead>
								<tbody>
									<tr
										data-ng-repeat="hmApprovalObj in hmApprovalDtl.hmApprovalList">
										<td>{{hmApprovalObj.fromDate}} <span class="text-center">to</span>
											{{hmApprovalObj.toDate}}
										</td>
										<td>{{hmApprovalObj.vesselName}}</td>
										<td class="text-center">{{hmApprovalObj.values |
											number:2}}</td>
										<td class="text-center">{{hmApprovalObj.increasedValue |
											number:2}}</td>
										<!-- 										<td class="text-right">{{hmApprovalObj.rateValue | -->
										<!-- 											number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.rateIncreasedValue -->
										<!-- 											| number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.rateWarRisk | -->
										<!-- 											number:2}}</td> -->
										<td class="text-center">{{hmApprovalObj.premiumValue |
											number:2}}</td>
										<!-- 										<td class="text-right">{{hmApprovalObj.premiumIncreasedValue -->
										<!-- 											| number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.issuanceFee | -->
										<!-- 											number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.totalIssuance | -->
										<!-- 											number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.premiumWarRisk | -->
										<!-- 											number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.warIssuance | -->
										<!-- 											number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.totalWar | -->
										<!-- 											number:2}}</td> -->
										<td class="text-center">{{hmApprovalObj.totalIssuance +
											hmApprovalObj.totalWar | number:2}}</td>
										<!-- 										<td class="text-right">{{hmApprovalObj.deductibles | -->
										<!-- 											number:2}}</td> -->
										<!-- 										<td class="text-right">{{hmApprovalObj.mdad | number:2}}</td> -->
									</tr>
									<tr>
										<td colspan=2 align="right"><strong>Total</strong></td>
										<td class="text-right"><strong>{{totalValue |
												number:2}}</strong></td>
										<td class="text-center"><strong>{{totalIncValue
												| number:2}}</strong></td>
										<td class="text-center"><strong>{{totPremValue |
												number:2}}</strong></td>
										<!-- 										<td class="text-right"><strong>{{totPremIValue | -->
										<!-- 												number:2}}</strong></td> -->
										<!-- 										<td class="text-right"><strong>{{totIssuanceFee -->
										<!-- 												| number:2}}</strong></td> -->
										<!-- 										<td class="text-right"><strong>{{totPreIssuanceFee -->
										<!-- 												| number:2}}</strong></td> -->
										<!-- 										<td class="text-right"><strong>{{totPremWarRisk -->
										<!-- 												| number:2}}</strong></td> -->
										<!-- 										<td class="text-right"><strong>{{totPremIssuWarRisk -->
										<!-- 												| number:2}}</strong></td> -->
										<!-- 										<td class="text-right"><strong>{{totWar | -->
										<!-- 												number:2}}</strong></td> -->
										<td class="text-center"><strong>{{grandTot |
												number:2}}</strong></td>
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
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.dueDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.quarter}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.instalment}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{tmpAppr.actualAmount}}</td>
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
<!-- 								<th class="width_3 text-center">Instalment</th> -->
								<th class="width_9 text-center">Invoice No</th>
								<th class="width_9 text-center">Amount</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in approvedList">
								<td bgcolor="#90ee90" class="width_9">{{objItem.purchaseInvNO}}</td>
								<td bgcolor="#90ee90" class="width_10">{{objItem.vesselName}}</td>
								<td bgcolor="#90ee90" class="width_10">{{objItem.dueDate}}</td>
								<td bgcolor="#90ee90" class="">{{objItem.quarter}}</td>
<!-- 								<td bgcolor="#90ee90" class="">{{objItem.instalment}}</td> -->
								<td bgcolor="#90ee90" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#90ee90" class="">{{objItem.actualAmount}}</td>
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
					class="col-md-7 control-label text-left">{{grandTot | number:2}}</label>
			</div>
			<div class="form-group col-md-5 col-lg-3">
				<label class="col-md-5 control-label"> Pending Premium </label> <label
					class="col-md-7 control-label text-left">{{toBePaid | number:2}}</label>
			</div>
			<div class="form-group col-md-5 col-lg-3">
				<label class="col-md-5 control-label"> Total Appr. Premium </label> <label
					class="col-md-7 control-label text-left">{{apprTotal | number:2}}</label>
			</div>
		</fieldset>
	</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" type="button" ng-click="cancelpop()">Cancel</button>
</div>