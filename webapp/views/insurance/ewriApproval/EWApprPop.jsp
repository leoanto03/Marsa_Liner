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
<div class="modal-header">Approval Info</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed">
			</div>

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
<!-- 	<div class="col-sm-12"> -->
<!-- 		<fieldset> -->
<!-- 			<div class="form-group col-md-5 col-lg-3"> -->
<!-- 				<label class="col-md-5 control-label"> Total Premium </label> <label -->
<!-- 					class="col-md-7 control-label text-left">{{displayedCollection[0].totalPremium}}</label> -->
<!-- 			</div> -->
<!-- 			<div class="form-group col-md-5 col-lg-3"> -->
<!-- 				<label class="col-md-5 control-label"> Pending Premium </label> <label -->
<!-- 					class="col-md-7 control-label text-left">{{tmpAppr.toBePaid}}</label> -->
<!-- 			</div> -->
<!-- 			<div class="form-group col-md-5 col-lg-3"> -->
<!-- 				<label class="col-md-5 control-label"> Total Appr. Premium </label> <label -->
<!-- 					class="col-md-7 control-label text-left">{{apprTotal}}</label> -->
<!-- 			</div> -->
<!-- 		</fieldset> -->
<!-- 	</div> -->
</div>
<div class="modal-footer">
	<button class="btn btn-danger" type="button" ng-click="cancelpop()">Cancel</button>
</div>