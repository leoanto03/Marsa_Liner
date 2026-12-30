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

	<div class="panel panel-default">

		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Vessel</label>
							<div class="col-md-6">
								<selectivity list="vesselphcList"
									property="invoiceViewHeader.vessel" id="vessel_id"
									object="vesselObj"></selectivity>
							</div>
						</div>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Pol</label>
							<div class="col-md-6">
								<selectivity list="poltList" property="invoiceViewHeader.pol"
									id="pol"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-6">
								<selectivity list="voyageList"
									property="invoiceViewHeader.voyageCode" id="voyage_id"></selectivity>
							</div>
						</div>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Pod</label>
							<div class="col-md-6">
								<selectivity list="podtList" property="invoiceViewHeader.pod"
									id="pod"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
			</div>

		</div>
		<div align="center">
			<div class="row panel-body">
				<div class="col-md-12 ">
					<button class="btn btn-success" type="button"
						data-ng-click="searchInvoiceDtl();">
						<i class="fa fa-search"></i> Search
					</button>
					<button class="btn btn-info" type="reset" class="btn btn-success"
						ng-click="reset()">
						<i class="fa fa-undo"> </i>Reset
					</button>
					<a id="exportXl" style="display: none"
						href="filePath/SafeenSinageporeInvoiceReport.xls"
						download="SafeenSinageporeInvoiceReport.xls"></a>
					<button class="btn btn-primary" ng-click="exportExcel()">
						<i class="fa fa-download"> </i>Export Excel
					</button>

				</div>
			</div>
		</div>
	</div>

	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection"
		style="overflow-x: auto;">

		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="selectAll"
									ng-model="invView.selAll" ng-click="viewSelectAll()"> <i></i>
							</label></th>
							<th class="sorting width_6" st-sort="sectorCode">Invoice No</th>
							<th class="sorting width_6" st-sort="sectorCode">Safeen
								Invoice Ref No</th>
							<th class="sorting width_6" st-sort="sectorName">BL No</th>
							<th class="sorting width_6" st-sort="sectorName">Invoice
								date</th>
							<th class="sorting width_6" st-sort="sectorName">Vessel</th>
							<th class="sorting width_6" st-sort="sectorName">Voyage</th>
							<th class="sorting width_6 " st-sort="sectorName">POL</th>
							<th class="sorting width_6 " st-sort="sectorName">POD</th>
							<!-- <th class="sorting" st-sort="sectorName">Customer</th> -->
							<th class="sorting width_6 " st-sort="sectorName">Payer</th>
							<!-- <th class="sorting" st-sort="sectorName">Currency</th>
							<th class="sorting" st-sort="sectorName">Exchange Rate</th> -->
							<th class="sorting width_6" st-sort="sectorName">BC Amount</th>
							<th class="sorting width_6" st-sort="sectorName">TC Amount</th>
							<th class="width_15">Action</th>
					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="($index,objInvoiceLsit) in displayedCollection">
							<td class="width_1 text-center"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="selectedTypes[]" ng-model="objTranslationItem.check">
									<i></i>
							</label></td>
							<td><a ng-click="view(objInvoiceLsit.invoiceno)"> <span
									tooltip="{{objInvoiceLsit.invoiceno}}"
									class="tool-tip-span font-blue">{{objInvoiceLsit.invoiceno}}</span>
							</a></td>
							<td>{{objInvoiceLsit.safeeninvoicereferenceno}}</td>
							<td>{{objInvoiceLsit.blno}}</td>
							<td>{{objInvoiceLsit.safeeninvoicedate}}</td>
							<td>{{objInvoiceLsit.vessel}}</td>
							<td>{{objInvoiceLsit.voyage}}</td>
							<td>{{objInvoiceLsit.pol}}</td>
							<td>{{objInvoiceLsit.pod}}</td>
							<!-- <td>{{objInvoiceLsit.customername}}</td> -->
							<td>{{objInvoiceLsit.agent}}</td>
							<!-- <td>{{objInvoiceLsit.currency}}</td> -->
							<!-- <td>{{objInvoiceLsit.exchangerate}}</td> -->
							<td>{{objInvoiceLsit.bcamount}}</td>
							<td>{{objInvoiceLsit.tcamount}}</td>
							<td class=" td-actions text-center"><span> <i
									class="fa fa-trash-o text-danger-dker text"
									ng-if="objInvoiceLsit.isLast=='Y'"
									data-ng-click="deleteRow(objInvoiceLsit.invoiceno,$index)"></i>
							</span> <select ng-model="objInvoiceLsit.printList"
								id="printSelect{{$index}}">
									<option value="both">Both</option>

							</select> &nbsp;&nbsp; &nbsp;&nbsp;<span
								data-ng-click="clickInvoiceFunction(objInvoiceLsit.invoiceno,objInvoiceLsit.printList)"
								id="{{objInvoiceLsit.invoiceno}}" title="Print"
								class=" glyphicon glyphicon-print "
								style="cursor: pointer; color: gray;"></span> &nbsp;&nbsp;</td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
			
			<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							

							<button class="btn btn-danger" ng-click="close()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
		</div>
	</div>



</div>