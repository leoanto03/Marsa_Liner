
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="clApprovalForm" method="post" class="form-horizontal"
				novalidate>
				
				
				<div class="panel panel-default panel-default-form ">
		<div class="panel-body">
	
	<div style="width: 100%; margin-left: 5%; margin-top: 3%">
						<div style="width: 90%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
																			<th class="width_9">Purchase Invoice No</th>
									
										<th class="width_15 text-center">Vessel Name</th>
										<th class="width_10 text-center">Installment</th>
										<th class="width_12 text-center">Date</th>
										<th class="width_8 text-center">Invoice No</th>
										<th class="width_5 text-center">Actual Amount</th>
										<!-- <th class="text-center width_10">PIN NO</th> -->
										<th class="text-center width_10">Remarks</th>
										<th class="text-center width_10">Invoice Type</th>
										
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
						 		
									<tr ng-repeat="objItem in rowCollection">
							  <td class="width_9">{{objItem.purchaseInvNO}}</td>
									
								<td class="">{{objItem.vesselName}}</td>
								<td class="">{{objItem.quarter}}</td>
								<td class="">{{objItem.dueDate}}</td>
								<td class="">{{objItem.invoiceNo}}</td>
								<td class="">{{objItem.actualAmount}}</td>
								<td class="">{{objItem.remarks}}</td>
							    <td class="">{{objItem.type}}</td>
								 
							</tr>
								</tbody>
							</table>
						</div>
					</div>
	
	
	</div>
	</div>
	
	
	<div class="form-actions">
					<div class="row">
						<div class="row text-center">
						
							<button class="btn btn-danger" type="button"
								ng-click="backToPiApproval()">
								 Cancel
							</button>
						
						</div>
					</div>
				</div>
				
				
				
			</form>
		</div>
	</div>
</div>


