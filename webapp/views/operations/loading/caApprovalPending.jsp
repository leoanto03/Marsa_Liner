<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 12px;
	font-size: 14px;
	vertical-align: middle;
}

.table>thead>tr>th {
	padding: 0px 14px 0px 14px;
	font-size: 12px;
}
/*  .tempColor>th {
  background: #4caf50 !important;
}	 */
.tempColor>th {
	padding: 0px 14px 0px 14px !important;
	font-size: 12px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.caapprovalpending">CA
						Approval Pending</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-body">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="rowCollection">
							<div class="panel-body padding-0">
								<div class="table-responsive ">
									<br>
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th></th>
												<th class="width_1 text-center">S.No</th>
												<th class="width_7 text-center">Correction Id</th>
												<th class="width_7 text-center">Loading Id</th>
												<th class="width_7 text-center">Invoice No</th>
												<th class="width_7 text-center">Vessel</th>
												<th class="width_15 text-center">Voyage</th>
												<th class="width_7 text-center">MLO</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<th class="width_7 text-center">FPOD</th>
												<th class="width_7 text-center">Slot</th>
												<th class="width_7 text-center">Sub SLot</th>
												<th class="width_7 text-center">Stack</th>
												<th class="width_7 text-center">Sailing Date</th>
												<!-- <th class="width_1 text-center">M20</th>
											<th class="width_1 text-center">M40</th>
											<th class="width_1 text-center">M45</th>
											<th class="width_1 text-center">D20</th>
											<th class="width_1 text-center">D40</th>
											<th class="width_1 text-center">D45</th>
											<th class="width_1 text-center">R20</th>
											<th class="width_1 text-center">R40</th>
											<th class="width_1 text-center">OOG20</th>
											<th class="width_1 text-center">OOG40</th>
											<th class="width_1 text-center">RI20</th>
											<th class="width_1 text-center">RI40</th> -->
												<th class="width_1 text-center">TOT</th>
												<!-- <th class="width_1 text-center">MH40</th>
											<th class="width_1 text-center">DH40</th>
											<th class="width_1 text-center">RH40</th>
											<th class="width_1 text-center">DI20</th>
											<th class="width_1 text-center">DI40</th>
											<th class="width_1 text-center">DI45</th>
											<th class="width_1 text-center">MI20</th>
											<th class="width_1 text-center">MI40</th>
											<th class="width_1 text-center">ODO20</th>
											<th class="width_1 text-center">ODO40</th>
											<th class="width_1 text-center">OOGI20</th>
											<th class="width_1 text-center">OOGI40</th>
											<th class="width_1 text-center">FLEXI-20</th>
											<th class="width_1 text-center">FLEXI-40</th>
											<th class="width_1 text-center">IMCO-20</th>
											<th class="width_1 text-center">IMCO-40</th> -->
												<th class="width_1 text-center">OOG SL</th>
												<th class="width_7 text-center">Wo No</th>
												<th class="width_7 text-center">Special</th>
												<th class="width_7 text-center">Shipment</th>
												<th class="width_7 text-center">Billing Terms</th>
												<th class="width_7 text-center">Requested by</th>
												<th class="width_7 text-center">Requested Date</th>
												<th class="width_7 text-center">Status</th>
												<th class="width_7 text-center">Approved/Rejected by</th>
												<th class="width_7 text-center">Approved/Rejected Date</th>
												<th class="width_7 text-center">Department</th>
												<th class="width_7 text-center">Credit Note</th>
												<th class="width_7 text-center">Debit Note</th>
<!-- 												<th class="width_7 text-center">No Action</th> -->

											</tr>
										</thead>
										<tbody class="dataTables-Main-Body"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											data-ng-repeat="objPending in displayedCollection">
											<tr style="background: #B6C6CA;">
												<td></td>
												<td class="sorting">{{$index+1}}</td>
												<td class="sorting">{{objPending.correctionId}}</td>
												<td class="sorting">{{objPending.loadingId}}</td>
												<td class="sorting">{{objPending.correctionInv}}</td>
												<td class="sorting">{{objPending.vessel}}</td>
												<td class="w-s-no">{{objPending.voyage}}</td>
												<td class="w-s-no">{{objPending.mlo}}</td>
												<td class="w-s-no">{{objPending.pol}}</td>
												<td class="w-s-no">{{objPending.pod}}</td>
												<td class="sorting">{{objPending.fpod}}</td>
												<td class="sorting">{{objPending.slotName}}</td>
												<td class="sorting">{{objPending.subSlot}}</td>
												<td class="sorting">{{objPending.stack}}</td>
												<td class="sorting">{{objPending.sailingDate}}</td>
												<!-- <td class="sorting">{{objPending.m20}}</td>
												<td class="sorting">{{objPending.m40}}</td>
												<td class="sorting">{{objPending.m45}}</td>
												<td class="sorting">{{objPending.d20}}</td>
												<td class="sorting">{{objPending.d40}}</td>
												<td class="sorting">{{objPending.d45}}</td>
												<td class="sorting">{{objPending.r20}}</td>
												<td class="sorting">{{objPending.r40}}</td>
												<td class="sorting">{{objPending.oog20}}</td>
												<td class="sorting">{{objPending.oog40}}</td>
												<td class="sorting">{{objPending.rI20}}</td>
												<td class="sorting">{{objPending.rI40}}</td> -->
												<td class="sorting">{{objPending.totalTeus}}</td>
												<!-- <td class="sorting">{{objPending.mH40}}</td>
												<td class="sorting">{{objPending.dh40}}</td>
												<td class="sorting">{{objPending.rH40}}</td>
												<td class="sorting">{{objPending.dI20}}</td>
												<td class="sorting">{{objPending.dI40}}</td>
												<td class="sorting">{{objPending.dI45}}</td>
												<td class="sorting">{{objPending.mI20}}</td>
												<td class="sorting">{{objPending.mI40}}</td>
												<td class="sorting">{{objPending.odo20}}</td>
												<td class="sorting">{{objPending.odo40}}</td>
												<td class="sorting">{{objPending.oogi20}}</td>
												<td class="sorting">{{objPending.oogi40}}</td>
												<td class="sorting">{{objPending.flexi20}}</td>
												<td class="sorting">{{objPending.flexi40}}</td>
												<td class="sorting">{{objPending.im20}}</td>
												<td class="sorting">{{objPending.im40}}</td> -->
												<td class="sorting">{{objPending.oogslotLoss}}</td>
												<td class="sorting">{{objPending.woNumber}}</td>
												<td class="sorting">{{objPending.special}}</td>
												<td class="sorting">{{objPending.shipment}}</td>
												<td class="sorting">{{objPending.billingTerms}}</td>
												<td class="sorting">{{objPending.createdBy}}</td>
												<td class="sorting">{{objPending.createdDate}}</td>
												<td class="sorting">{{objPending.status}}</td>
												<td class="sorting">{{objPending.operatedBy}}</td>
												<td class="sorting">{{objPending.operatedDt}}</td>
												<td class="sorting">{{objPending.department}}</td>
												<td ng-show="true"><a href="#/transaction/creditnotehdr/add"><span tooltip="{{objPending.credit}}" class="tool-tip-span font-blue">{{objPending.credit}}</span></a></td>
	                                            <td ng-show="true"><a href="#/transaction/debitnote/add"><span tooltip="{{objPending.debit}}" class="tool-tip-span font-blue">{{objPending.debit}}</span></a></td>
												<!-- <td class="sorting">{{objPending.credit}}</td>
												<td class="sorting">{{objPending.debit}}</td> -->
<!-- 												<td><label class="i-checks m-b-none"> <input -->
<!-- 														type="checkbox" ng-model="objPending.select" -->
<!-- 														id="select{{trIndex}}"><i></i></label></td> -->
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
		</div>
	</div>
</div>