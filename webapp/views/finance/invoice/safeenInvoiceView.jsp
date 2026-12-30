<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<div class="wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp"%>
			</div>

		</div>
	</div>

	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection"
		style="overflow-x: auto;">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<div class="col-md-12">
				<button class="btn btn-primary" type="button"
					data-ng-click="safeenSync()" style="margin-left: 65%;">
					<i class="fa fa-refresh"></i> Safeen Sync
				</button>
				<button class="btn btn-primary" type="button"
					data-ng-click="draftView()">
					<i class="fa fa-btn"></i> Draft List
				</button>
				<button class="btn btn-primary" type="button"
					data-ng-click="cnView()">
					<i class="fa fa-btn"></i> CN List
				</button>
				<div style="margin-left: 1200px; width: 20%;">
					<input type="text" st-search=""
						class="form-control input-sm p-tb-14 bg-white rounded padder"
						placeholder="Search">
				</div>
			</div>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting" st-sort="sectorCode">Invoice No</th>
							<th class="sorting" st-sort="sectorName">BL No</th>
							<th class="sorting" st-sort="sectorName">Invoice date</th>
							<th class="sorting" st-sort="sectorName">Vessel</th>
							<th class="sorting" st-sort="sectorName">Voyage</th>
							<th class="sorting" st-sort="sectorName">POL</th>
							<th class="sorting" st-sort="sectorName">POD</th>
							<!-- <th class="sorting" st-sort="sectorName">Customer</th> -->
							<th class="sorting" st-sort="sectorName">Payer</th>
							<!-- <th class="sorting" st-sort="sectorName">Currency</th>
							<th class="sorting" st-sort="sectorName">Exchange Rate</th> -->
							<th class="sorting" st-sort="sectorName">BC Amount</th>
							 <th class="sorting" st-sort="sectorName">TC Amount</th> 
							<th class="width_5">Action</th>
						</tr>
					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="($index,objInvoiceLsit) in displayedCollection">
							<td class="width_1 text-center"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="selectedTypes" ng-model="objTranslationItem.check">
									<i></i>
							</label></td>
							<td><a ng-click="view(objInvoiceLsit.invoiceNo)"> <span
									tooltip="{{objInvoiceLsit.invoiceNo}}"
									class="tool-tip-span font-blue">{{objInvoiceLsit.invoiceNo}}</span>
							</a></td>

							<td>{{objInvoiceLsit.blNo}}</td>
							<td>{{objInvoiceLsit.safeenInvoiceDate}}</td>
							<td>{{objInvoiceLsit.vessel}}</td>
							<td>{{objInvoiceLsit.voyage}}</td>
							<td>{{objInvoiceLsit.pol}}</td>
							<td>{{objInvoiceLsit.pod}}</td>
							<!-- <td>{{objInvoiceLsit.customername}}</td> -->
							<td>{{objInvoiceLsit.agent}}</td>
							<!-- <td>{{objInvoiceLsit.currency}}</td> -->
							<!-- <td>{{objInvoiceLsit.exchangerate}}</td> -->
							<td>{{objInvoiceLsit.bcAmount | number:2}}</td>
							<td>{{objInvoiceLsit.tcAmount | number:2}}</td>
							<td class=" td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${delete}')">

									 <span> <i class="fa fa-trash-o text-danger-dker text"
										ng-if="objInvoiceLsit.isLast=='Y'"
										data-ng-click="deleteRow(objInvoiceLsit.invoiceNo,$index)"></i>
									</span> 

								</security:authorize> <select ng-model="objInvoiceLsit.printList"
								id="printSelect{{$index}}">
									<option value="both">Both</option>

							</select> &nbsp;&nbsp; <security:authorize
									access="hasRole('${form_code}_${print}')"> 
							    &nbsp;&nbsp;<span
										data-ng-click="clickInvoiceFunction(objInvoiceLsit.invoiceNo,objInvoiceLsit.printList)"
										id="{{objInvoiceLsit.invoiceNo}}" title="Print"
										class=" glyphicon glyphicon-print "
										style="cursor: pointer; color: gray;"></span>
								&nbsp;&nbsp;
								</security:authorize></td>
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
<script type="text/ng-template" id="invoiceDeleteModal">
<div class="modal-header"> Are you sure to delete Invoice? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="deleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>