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
				<h4> <center><strong>Total Premium Summary</strong></center></h4>
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer"
					style="border: 0px solid Red">
					<thead class="dataTables-Main-Head">
						<tr>
							<!--<th class="width_20 text-center" rowspan="2">Insurance type ID</th> -->
							<th class="width_20 text-center" rowspan="2">Club</th>
							<th class="width_20 text-center" rowspan="2">Vessel Name</th>
							<th class="width_20 text-center" rowspan="2">GRT</th>
							<th class="width_10 text-center" rowspan="2">From Date</th>
							<th class="width_10 text-center" rowspan="2">To Date</th>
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
							<!-- <th class="width_40 text-center" colspan="4">Due Period</th> -->

						</tr>
						<!-- <tr>
							<th class="width_16 text-center">Quarter-1</th>
							<th class="width_16 text-center">Quarter-2</th>
							<th class="width_16 text-center">Quarter-3</th>
							<th class="width_16 text-center">Quarter-4</th>
						</tr> -->
					</thead>
					<tbody class="dataTables-Main-Body" style="border: 1px solid #0000005e;">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollectionNew">
							<td class="text-center" data-ng-bind="objItem.clubCode">Club</td>
							<td class="" data-ng-bind="objItem.vesselName"></td>
							<td class="text-center" data-ng-bind="objItem.grt">GRT</td>
							<td class="" data-ng-bind="objItem.fromDate"></td>
							<td class="" data-ng-bind="objItem.toDate"></td>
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
							<td ng-if="objItem.premiumPni == null || objItem.premiumPni==0 || objItem.premiumPni>0" 
								class="text-center" data-ng-bind="objItem.premiumPni">Premium
								for P&I</td>
							<td ng-if="objItem.premiumPni != null && objItem.premiumPni<0" 
								class="text-center" data-ng-bind="objItem.premiumPni" style="color: red;">Premium
								for P&I</td>
							<td ng-if="objItem.premiumDthhnm == null || objItem.premiumDthhnm==0 || objItem.premiumDthhnm>0" 
								class="text-center" data-ng-bind="objItem.premiumDthhnm">Premium
								for DTH/H&M</td>
							<td ng-if="objItem.premiumDthhnm != null && objItem.premiumDthhnm<0" 
								class="text-center" data-ng-bind="objItem.premiumDthhnm" style="color: red;">Premium
								for DTH/H&M</td>
							<td ng-if="objItem.premiumFdnd == null || objItem.premiumFdnd==0 || objItem.premiumFdnd>0" 
								class="text-center" data-ng-bind="objItem.premiumFdnd">Premium
								for FD&D</td>
							<td ng-if="objItem.premiumFdnd != null && objItem.premiumFdnd<0" 
								class="text-center" data-ng-bind="objItem.premiumFdnd" style="color: red;">Premium
								for FD&D</td>
							<td ng-if="objItem.premiumBunker == null || objItem.premiumBunker==0 || objItem.premiumBunker>0" 
								class="text-center" data-ng-bind="objItem.premiumBunker">Premium
								for Bunker</td>
							<td ng-if="objItem.premiumBunker != null && objItem.premiumBunker<0" 
								class="text-center" data-ng-bind="objItem.premiumBunker" style="color: red;">Premium
								for Bunker</td>
							<td ng-if="objItem.sum == null || objItem.sum==0 || objItem.sum>0" class="text-right" data-ng-bind="objItem.sum"></td>
							<td ng-if="objItem.sum != null && objItem.sum<0" class="text-right" data-ng-bind="objItem.sum" style="color: red;"></td>
							<td ng-if="objItem.totalPremium == null || objItem.totalPremium==0 || objItem.totalPremium>0" class="text-right" data-ng-bind="objItem.totalPremium"></td>
							<td ng-if="objItem.totalPremium != null && objItem.totalPremium<0" class="text-right" data-ng-bind="objItem.totalPremium" style="color: red;"></td>
							<!-- <td class="text-right" data-ng-bind="objItem.quarter1"></td>
							<td class="text-right" data-ng-bind="objItem.quarter2"></td>
							<td class="text-right" data-ng-bind="objItem.quarter3"></td>
							<td class="text-right" data-ng-bind="objItem.quarter4"></td> -->
						</tr>
					</tbody>
				</table>
			</div>

				<div class="row" style="border: 0px solid Red">
					<div class=" col-lg-12" style="border: 0px solid Red">
						<div class="col-lg-6" style="border: 0px solid Red">
			<div style="width: 100%; margin-top: 3%">
				<div style="width: 100%" align="center">
				<h4><center><strong>Pending Invoices / Credit Notes</strong></center></h4>
					<table ng-if="pendingDtlListPopUp.pendingDtlPIList != null && pendingDtlListPopUp.pendingDtlPIList.length>0" class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<h6 ng-if="pendingDtlListPopUp.pendingDtlPIList != null && pendingDtlListPopUp.pendingDtlPIList.length>0"><center><strong>P&I</strong></center></h6>
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Invoice No</th>
								<th class="width_15 text-center">Due Date</th>
								<th class="width_10 text-center">Instalm.</th>
								<th class="width_10 text-center">Amount</th>
								<th class="width_20 text-center">Remarks</th>
								<th class="width_15 text-center">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in pendingDtlListPopUp.pendingDtlPIList">
								<td bgcolor="#ffb6c1" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.instalment}}</td>
								<td bgcolor="#ffb6c1" class="text-right">{{objItem.amount}}</td>
								<td bgcolor="#ffb6c1" class="">
									<input type="text" class="text-right form-control input-sm"
										name="Remarks"
										ng-model="objItem.remarks" /></td>
											<td bgcolor="#ffb6c1"
												class="td-actions text-center width_2 text-nowrap"><span
												class="edit-button  padding-right-5 ng-scope"
												ng-repeat="(tIndex, filelist) in objItem.files"
												title="View File"> <a style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> <span
													ng-if="filelist.insDtlId!=''"><a
														ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)"><i
															style="color: #ff0023;" class="fa fa-file-pdf-o"></i></a> </span>
											</span> <span title="Approve"
												class="edit-button  padding-right-5 ng-scope"
												data-ng-click="AprrovePi(objItem)" style="margin-left: 7px;"><i
													style="color: #6c01ff;" class="fa fa-check-circle"></i> </span></td>
										</tr>
							<tr>
								<td class="width_10">Total</td>
								<td class="width_10"></td>
								<td class="width_3"></td>
								<td class="width_9 text-right"><strong>{{pendingDtlListPopUp.pendingDtlPIList[0].pamount}}</strong></td>
								<td class="width_3"></td>
								<td class="width_3"></td>
							</tr>
						</tbody>
					</table>
					<table ng-if="pendingDtlListPopUp.pendingDtlFDDList != null && pendingDtlListPopUp.pendingDtlFDDList.length>0" class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red; margin-top: 15px;">
						<h6 ng-if="pendingDtlListPopUp.pendingDtlFDDList != null && pendingDtlListPopUp.pendingDtlFDDList.length>0"><center><strong>FD&D</strong></center></h6>
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Invoice No</th>
								<th class="width_15 text-center">Due Date</th>
								<th class="width_10 text-center">Instalm.</th>
								<th class="width_10 text-center">Amount</th>
								<th class="width_20 text-center">Remarks</th>
								<th class="width_15 text-center">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in pendingDtlListPopUp.pendingDtlFDDList">
								<td bgcolor="#ffb6c1" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.instalment}}</td>
								<td bgcolor="#ffb6c1" class="text-right">{{objItem.amount}}</td>
								<td bgcolor="#ffb6c1" class="">
									<input type="text" class="text-right form-control input-sm"
										name="Remarks"
										ng-model="objItem.remarks" /></td>
											<td bgcolor="#ffb6c1"
												class="td-actions text-center width_2 text-nowrap"><span
												class="edit-button  padding-right-5 ng-scope"
												ng-repeat="(tIndex, filelist) in objItem.files"
												title="View File"> <a style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> <span
													ng-if="filelist.insDtlId!=''"><a
														ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)"><i
															style="color: #ff0023;" class="fa fa-file-pdf-o"></i></a> </span>
											</span> <span title="Approve"
												class="edit-button  padding-right-5 ng-scope"
												data-ng-click="AprrovePi(objItem)" style="margin-left: 7px;"><i
													style="color: #6c01ff;" class="fa fa-check-circle"></i> </span></td>
							</tr>
							<tr>
								<td class="width_10">Total</td>
								<td class="width_10"></td>
								<td class="width_3"></td>
								<td class="width_9 text-right"><strong>{{pendingDtlListPopUp.pendingDtlFDDList[0].pamount}}</strong></td>
								<td class="width_3"></td>
								<td class="width_3"></td>
							</tr>
						</tbody>
					</table>
					<table ng-if="pendingDtlListPopUp.pendingDtlDTHList != null && pendingDtlListPopUp.pendingDtlDTHList.length>0" class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red; margin-top: 15px;">
						<h6 ng-if="pendingDtlListPopUp.pendingDtlDTHList != null && pendingDtlListPopUp.pendingDtlDTHList.length>0"><center><strong>DTH</strong></center></h6>
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Invoice No</th>
								<th class="width_15 text-center">Due Date</th>
								<th class="width_10 text-center">Instalm.</th>
								<th class="width_10 text-center">Amount</th>
								<th class="width_20 text-center">Remarks</th>
								<th class="width_15 text-center">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in pendingDtlListPopUp.pendingDtlDTHList">
								<td bgcolor="#ffb6c1" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.instalment}}</td>
								<td bgcolor="#ffb6c1" class="text-right">{{objItem.amount}}</td>
								<td bgcolor="#ffb6c1" class="">
									<input type="text" class="text-right form-control input-sm"
										name="Remarks"
										ng-model="objItem.remarks" /></td>
											<td bgcolor="#ffb6c1"
												class="td-actions text-center width_2 text-nowrap"><span
												class="edit-button  padding-right-5 ng-scope"
												ng-repeat="(tIndex, filelist) in objItem.files"
												title="View File"> <a style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> <span
													ng-if="filelist.insDtlId!=''"><a
														ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)"><i
															style="color: #ff0023;" class="fa fa-file-pdf-o"></i></a> </span>
											</span> <span title="Approve"
												class="edit-button  padding-right-5 ng-scope"
												data-ng-click="AprrovePi(objItem)" style="margin-left: 7px;"><i
													style="color: #6c01ff;" class="fa fa-check-circle"></i> </span></td>
							</tr>
							<tr>
								<td class="width_10">Total</td>
								<td class="width_10"></td>
								<td class="width_3"></td>
								<td class="width_9 text-right"><strong>{{pendingDtlListPopUp.pendingDtlDTHList[0].pamount}}</strong></td>
								<td class="width_3"></td>
								<td class="width_3"></td>
							</tr>
						</tbody>
					</table>
					<table ng-if="pendingDtlListPopUp.pendingDtlBunkerList != null && pendingDtlListPopUp.pendingDtlBunkerList.length>0" class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red; margin-top: 15px;">
						<h6 ng-if="pendingDtlListPopUp.pendingDtlBunkerList != null && pendingDtlListPopUp.pendingDtlBunkerList.length>0"><center><strong>Bunker</strong></center></h6>
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Invoice No</th>
								<th class="width_15 text-center">Due Date</th>
								<th class="width_10 text-center">Instalm.</th>
								<th class="width_10 text-center">Amount</th>
								<th class="width_20 text-center">Remarks</th>
								<th class="width_15 text-center">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in pendingDtlListPopUp.pendingDtlBunkerList">
								<td bgcolor="#ffb6c1" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.instalment}}</td>
								<td bgcolor="#ffb6c1" class="text-right">{{objItem.amount}}</td>
								<td bgcolor="#ffb6c1" class="">
									<input type="text" class="text-right form-control input-sm"
										name="Remarks"
										ng-model="objItem.remarks" /></td>
											<td bgcolor="#ffb6c1"
												class="td-actions text-center width_2 text-nowrap"><span
												class="edit-button  padding-right-5 ng-scope"
												ng-repeat="(tIndex, filelist) in objItem.files"
												title="View File"> <a style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> <span
													ng-if="filelist.insDtlId!=''"><a
														ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)"><i
															style="color: #ff0023;" class="fa fa-file-pdf-o"></i></a> </span>
											</span> <span title="Approve"
												class="edit-button  padding-right-5 ng-scope"
												data-ng-click="AprrovePi(objItem)" style="margin-left: 7px;"><i
													style="color: #6c01ff;" class="fa fa-check-circle"></i> </span></td>
							</tr>
							<tr>
								<td class="width_10">Total</td>
								<td class="width_10"></td>
								<td class="width_3"></td>
								<td class="width_9 text-right"><strong>{{pendingDtlListPopUp.pendingDtlBunkerList[0].pamount}}</strong></td>
								<td class="width_3"></td>
								<td class="width_3"></td>
							</tr>
						</tbody>
					</table>
					<table ng-if="pendingDtlListPopUp.pendingDtlCNList != null && pendingDtlListPopUp.pendingDtlCNList.length>0" class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red; margin-top: 15px;">
						<h6 ng-if="pendingDtlListPopUp.pendingDtlCNList != null && pendingDtlListPopUp.pendingDtlCNList.length>0"><center><strong>Credit Note</strong></center></h6>
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Invoice No</th>
								<th class="width_15 text-center">Due Date</th>
								<th class="width_10 text-center">Instalm.</th>
								<th class="width_10 text-center">Amount</th>
								<th class="width_20 text-center">Remarks</th>
								<th class="width_15 text-center">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in pendingDtlListPopUp.pendingDtlCNList">
								<td bgcolor="#ffb6c1" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.instalment}}</td>
								<td bgcolor="#ffb6c1" class="text-right">{{objItem.amount}}</td>
								<td bgcolor="#ffb6c1" class="">
									<input type="text" class="text-right form-control input-sm"
										name="Remarks"
										ng-model="objItem.remarks" /></td>
											<td bgcolor="#ffb6c1"
												class="td-actions text-center width_2 text-nowrap"><span
												class="edit-button  padding-right-5 ng-scope"
												ng-repeat="(tIndex, filelist) in objItem.files"
												title="View File"> <a style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> <span
													ng-if="filelist.insDtlId!=''"><a
														ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)"><i
															style="color: #ff0023;" class="fa fa-file-pdf-o"></i></a> </span>
											</span> <span title="Approve"
												class="edit-button  padding-right-5 ng-scope"
												data-ng-click="AprrovePi(objItem)" style="margin-left: 7px;"><i
													style="color: #6c01ff;" class="fa fa-check-circle"></i> </span></td>
							</tr>
							<tr>
								<td class="width_10">Total</td>
								<td class="width_10"></td>
								<td class="width_3"></td>
								<td class="width_9 text-right"><strong>{{pendingDtlListPopUp.pendingDtlCNList[0].pamount}}</strong></td>
								<td class="width_3"></td>
								<td class="width_3"></td>
							</tr>
						</tbody>
					</table>
					<table ng-if="pendingDtlListPopUp.pendingDtlOtherList != null && pendingDtlListPopUp.pendingDtlOtherList.length>0" class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red; margin-top: 15px;">
						<h6 ng-if="pendingDtlListPopUp.pendingDtlOtherList != null && pendingDtlListPopUp.pendingDtlOtherList.length>0"><center><strong>Others</strong></center></h6>
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_10 text-center">Invoice No</th>
								<th class="width_15 text-center">Due Date</th>
								<th class="width_10 text-center">Instalm.</th>
								<th class="width_10 text-center">Amount</th>
								<th class="width_20 text-center">Remarks</th>
								<th class="width_15 text-center">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in pendingDtlListPopUp.pendingDtlOtherList">
								<td bgcolor="#ffb6c1" class="">{{objItem.invoiceNo}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.lohDate}}</td>
								<td bgcolor="#ffb6c1" class="">{{objItem.instalment}}</td>
								<td bgcolor="#ffb6c1" class="text-right">{{objItem.amount}}</td>
								<td bgcolor="#ffb6c1" class="">
									<input type="text" class="text-right form-control input-sm"
										name="Remarks"
										ng-model="objItem.remarks" /></td>
											<td bgcolor="#ffb6c1"
												class="td-actions text-center width_2 text-nowrap"><span
												class="edit-button  padding-right-5 ng-scope"
												ng-repeat="(tIndex, filelist) in objItem.files"
												title="View File"> <a style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a> <span
													ng-if="filelist.insDtlId!=''"><a
														ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)"><i
															style="color: #ff0023;" class="fa fa-file-pdf-o"></i></a> </span>
											</span> <span title="Approve"
												class="edit-button  padding-right-5 ng-scope"
												data-ng-click="AprrovePi(objItem)" style="margin-left: 7px;"><i
													style="color: #6c01ff;" class="fa fa-check-circle"></i> </span></td>
							</tr>
							<tr>
								<td class="width_10">Total</td>
								<td class="width_10"></td>
								<td class="width_3"></td>
								<td class="width_9 text-right"><strong>{{pendingDtlListPopUp.pendingDtlOtherList[0].pamount}}</strong></td>
								<td class="width_3"></td>
								<td class="width_3"></td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			</div>

		<div class="col-lg-6" style="border: 0px solid Red">
			<div style="width: 100%; margin-top: 3%">
				<div style="width: 100%" align="center">
				<h4><center><strong>Approved Invoices / Credit Notes</strong></center></h4>
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_9">Purchase Invoice No</th>
								<th class="width_9 text-center">Invoice No</th>
								<th class="width_10 text-center">Due Date</th>
								<th class="width_5 text-center">Type</th>
								<th class="width_3 text-center">Instalm.</th>
								<th class="width_9 text-center">Amount</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr bgcolor="#90ee90" ng-repeat="objItem in approvedListVslList">
								<td bgcolor="#90ee90" class="width_9 text-center">{{objItem.purchaseInvNO}}</td>
								<td bgcolor="#90ee90" class="width_9 text-center">{{objItem.invoiceNo}}</td>
								<td bgcolor="#90ee90" class="width_10 text-center">{{objItem.lohDate}}</td>
								<td bgcolor="#90ee90" class="width_5 text-center">{{objItem.quarter}}</td>
								<td bgcolor="#90ee90" class="width_9 text-center">{{objItem.instalment}}</td>
								<td bgcolor="#90ee90" class="width_9 text-right">{{objItem.amount}}</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			</div>
				</div>
			</div>
		</div>
	</div>
	<br>
	<br>
	<div class="col-sm-12" style="margin-top: 15px;">
		<fieldset>
			<div class="form-group col-md-1 col-lg-1">
			</div>
			<div class="form-group col-md-3 col-lg-3">
				<label class="col-md-5 control-label" style="margin-top: 8px;">Total Premium</label> <label
					class="col-md-7 control-label text-left"><h5><strong>{{pendingDtlListPopUp.totalPremium | number : 2}}</strong></h5></label>
			</div>
			<div class="form-group col-md-3 col-lg-3">
				<label class="col-md-5 control-label" style="margin-top: 8px;">Balance Premium</label> <label
					class="col-md-7 control-label text-left"><h5><strong>{{pendingDtlListPopUp.totalPremium - apprTotal | number : 2}}</strong></h5></label>
			</div>
			<div class="form-group col-md-3 col-lg-3">
				<label class="col-md-5 control-label" style="margin-top: 8px;">Total Approved Premium</label> <label
					class="col-md-7 control-label text-left"><h5><strong>{{apprTotal | number : 2}}</strong></h5></label>
			</div>
			<div class="form-group col-md-1 col-lg-1">
			</div>
		</fieldset>
	</div>
	<div class="col-sm-12" style="margin-top: 15px;" ng-if="pendingDtlListPopUp.totalCNPremium>0" >
		<fieldset>
			<div class="form-group col-md-1 col-lg-1">
			</div>
			<div class="form-group col-md-3 col-lg-3">
				<label class="col-md-5 control-label" style="margin-top: 8px;">Total CN Premium</label> <label
					class="col-md-7 control-label text-left" style="color: red;"><h5><strong>{{pendingDtlListPopUp.totalCNPremium | number : 2}}</strong></h5></label>
			</div>
			<div class="form-group col-md-3 col-lg-3">
				<label class="col-md-5 control-label" style="margin-top: 8px;">Balance CN Premium</label> <label
					class="col-md-7 control-label text-left" style="color: red;"><h5><strong>{{pendingDtlListPopUp.totalCNPremium - apprCNTotal | number : 2}}</strong></h5></label>
			</div>
			<div class="form-group col-md-3 col-lg-3">
				<label class="col-md-5 control-label" style="margin-top: 8px;">Total Approved CN Premium</label> <label
					class="col-md-7 control-label text-left" style="color: red;"><h5><strong>{{apprCNTotal | number : 2}}</strong></h5></label>
			</div>
			<div class="form-group col-md-1 col-lg-1">
			</div>
		</fieldset>
	</div>
</div>
<div class="modal-footer">
	<center><button class="btn btn-danger" type="button" ng-click="cancelpop()">Cancel</button></center>
</div>